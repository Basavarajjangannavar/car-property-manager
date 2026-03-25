package com.baja.carpropertymanager.data.repository

import com.baja.carpropertymanager.data.manager.ClusterSignalManager
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ClusterRepositoryImpl @Inject constructor(
    private val clusterSignalManager: ClusterSignalManager
) {
    /** Exposed as StateFlow so ViewModel / Compose can observe gear changes. */
    val currentGear: StateFlow<Int> = clusterSignalManager.currentGear

    /** Exposed as StateFlow for vehicle speed (m/s). */
    val vehicleSpeed: StateFlow<Float> = clusterSignalManager.vehicleSpeed

    fun registerVehicleProperty() {
        clusterSignalManager.registerCallBack()
    }

    fun unregisterVehicleProperty() {
        clusterSignalManager.unregisterCallBack()
    }

}