package com.santheconnect.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.santheconnect.app.data.local.LocationDao
import com.santheconnect.app.data.local.toEntity
import com.santheconnect.app.data.local.toLocation
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.utils.DummyData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val locationDao: LocationDao
) {
    fun getLocations(): Flow<List<Location>> {
        return locationDao.getAllLocations().map { entities ->
            entities.map { it.toLocation() }
        }
    }

    fun getLocationById(id: String): Flow<Location?> {
        return locationDao.getLocationById(id).map { it?.toLocation() }
    }

    suspend fun refreshLocations() {
        try {
            val snapshot = firestore.collection("locations").get().await()
            if (!snapshot.isEmpty) {
                val locations = snapshot.toObjects(Location::class.java)
                locationDao.insertLocations(locations.map { it.toEntity() })
            } else {
                // Fallback to dummy data if Firestore is empty
                locationDao.insertLocations(DummyData.locations.map { it.toEntity() })
            }
        } catch (e: Exception) {
            e.printStackTrace()
            // Fallback to dummy data on failure
            locationDao.insertLocations(DummyData.locations.map { it.toEntity() })
        }
    }

    suspend fun addLocation(location: Location) {
        val ref = firestore.collection("locations").document()
        val newLocation = location.copy(id = ref.id)
        ref.set(newLocation).await()
        locationDao.insertLocations(listOf(newLocation.toEntity()))
    }
}
