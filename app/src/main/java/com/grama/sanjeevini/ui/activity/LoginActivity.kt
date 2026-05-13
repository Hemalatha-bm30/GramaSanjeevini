package com.grama.sanjeevini.ui.activity

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.grama.sanjeevini.R
import java.util.concurrent.TimeUnit

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private val db = FirebaseFirestore.getInstance()
    
    private lateinit var phoneSection: LinearLayout
    private lateinit var otpSection: LinearLayout
    private lateinit var phoneInput: EditText
    private lateinit var sendOtpButton: Button
    private lateinit var verifyOtpButton: Button
    
    private lateinit var otp1: EditText
    private lateinit var otp2: EditText
    private lateinit var otp3: EditText
    private lateinit var otp4: EditText
    private lateinit var otp5: EditText
    private lateinit var otp6: EditText
    
    private var verificationId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        phoneSection = findViewById(R.id.phoneSection)
        otpSection = findViewById(R.id.otpSection)
        phoneInput = findViewById(R.id.phoneInput)
        sendOtpButton = findViewById(R.id.sendOtpButton)
        verifyOtpButton = findViewById(R.id.verifyOtpButton)
        
        otp1 = findViewById(R.id.otp1)
        otp2 = findViewById(R.id.otp2)
        otp3 = findViewById(R.id.otp3)
        otp4 = findViewById(R.id.otp4)
        otp5 = findViewById(R.id.otp5)
        otp6 = findViewById(R.id.otp6)
        
        setupPhoneInputAutoFormat()
        setupOtpInputs()

        sendOtpButton.setOnClickListener {
            val phone = phoneInput.text.toString().trim()
            if (phone.length >= 10) {
                val formattedNumber = if (!phone.startsWith("+")) "+91$phone" else phone
                startPhoneNumberVerification(formattedNumber)
            } else {
                Toast.makeText(this, "Enter valid number", Toast.LENGTH_SHORT).show()
            }
        }

        verifyOtpButton.setOnClickListener {
            val code = otp1.text.toString() + otp2.text.toString() + otp3.text.toString() +
                       otp4.text.toString() + otp5.text.toString() + otp6.text.toString()
            
            if (code.length == 6) {
                verificationId?.let { id ->
                    val credential = PhoneAuthProvider.getCredential(id, code)
                    signInWithPhoneAuthCredential(credential)
                }
            } else {
                Toast.makeText(this, "Enter 6-digit OTP", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupPhoneInputAutoFormat() {
        phoneInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val str = s.toString()
                if (str.length == 10 && !str.startsWith("+")) {
                    phoneInput.setText("+91$str")
                    phoneInput.setSelection(phoneInput.text.length)
                }
            }
        })
    }

    private fun setupOtpInputs() {
        val inputs = arrayOf(otp1, otp2, otp3, otp4, otp5, otp6)
        for (i in inputs.indices) {
            inputs[i].addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s?.length == 1 && i < inputs.size - 1) inputs[i + 1].requestFocus()
                }
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 0 && i > 0) inputs[i - 1].requestFocus()
                }
            })
        }
    }

    private fun startPhoneNumberVerification(phoneNumber: String) {
        sendOtpButton.isEnabled = false
        sendOtpButton.text = "Sending..."
        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(this)
            .setCallbacks(callbacks)
            .build()
        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    private val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
        override fun onVerificationCompleted(credential: PhoneAuthCredential) {
            signInWithPhoneAuthCredential(credential)
        }
        override fun onVerificationFailed(e: FirebaseException) {
            sendOtpButton.isEnabled = true
            sendOtpButton.text = "Send OTP"
            Toast.makeText(this@LoginActivity, e.message, Toast.LENGTH_LONG).show()
        }
        override fun onCodeSent(id: String, token: PhoneAuthProvider.ForceResendingToken) {
            verificationId = id
            phoneSection.visibility = View.GONE
            otpSection.visibility = View.VISIBLE
        }
    }

    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential) {
        auth.signInWithCredential(credential).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                fetchUserRoleAndNavigate(task.result.user?.uid ?: "")
            } else {
                Toast.makeText(this, "Invalid OTP", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchUserRoleAndNavigate(userId: String) {
        db.collection("users").document(userId).get().addOnSuccessListener { doc ->
            if (doc.exists() && doc.getString("role") == "Pharmacist") {
                startActivity(Intent(this, PharmacistDashboardActivity::class.java))
            } else {
                startActivity(Intent(this, MainActivity::class.java))
            }
            finish()
        }.addOnFailureListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
