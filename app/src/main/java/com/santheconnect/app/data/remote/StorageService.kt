package com.santheconnect.app.data.remote

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StorageService @Inject constructor(
    private val storage: FirebaseStorage
) {
    suspend fun uploadImage(uri: Uri, folder: String = "images"): String {
        val fileName = UUID.randomUUID().toString()
        val ref = storage.reference.child("$folder/$fileName")
        ref.putFile(uri).await()
        return ref.downloadUrl.await().toString()
    }
}
