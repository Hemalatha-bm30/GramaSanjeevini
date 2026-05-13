package com.grama.sanjeevini.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.grama.sanjeevini.data.model.Medicine
import kotlinx.coroutines.tasks.await

class GramaSanjeeviniRepository {
    private val db = FirebaseFirestore.getInstance()
    private val medicinesCollection = db.collection("medicines")

    suspend fun getAllMedicines(): List<Medicine> {
        return try {
            medicinesCollection.get().await().toObjects(Medicine::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun searchMedicines(query: String): List<Medicine> {
        return try {
            medicinesCollection
                .whereGreaterThanOrEqualTo("name", query)
                .whereLessThanOrEqualTo("name", query + "\uf8ff")
                .get()
                .await()
                .toObjects(Medicine::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun updateStock(medicineId: String, newQuantity: Int) {
        medicinesCollection.document(medicineId).update("quantity", newQuantity).await()
    }
}
