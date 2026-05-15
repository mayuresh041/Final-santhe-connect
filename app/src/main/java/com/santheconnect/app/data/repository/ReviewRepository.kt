package com.santheconnect.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.santheconnect.app.data.model.Review
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReviewRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun getReviewsForLocation(locationId: String): List<Review> {
        return try {
            val snapshot = firestore.collection("locations")
                .document(locationId)
                .collection("reviews")
                .orderBy("createdAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get()
                .await()
            snapshot.toObjects(Review::class.java)
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun addReview(locationId: String, review: Review) {
        val ref = firestore.collection("locations")
            .document(locationId)
            .collection("reviews")
            .document()
        val newReview = review.copy(id = ref.id)
        ref.set(newReview).await()
        
        // Also update the reviewCount and rating on the location doc
        // In a real app, you'd use a transaction or Cloud Function for this.
    }
}
