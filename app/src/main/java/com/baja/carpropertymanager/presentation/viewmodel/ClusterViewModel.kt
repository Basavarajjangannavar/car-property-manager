package com.baja.carpropertymanager.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.baja.carpropertymanager.data.repository.ClusterRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ClusterViewModel @Inject constructor(
    private val clusterRepositoryImpl: ClusterRepositoryImpl
) : ViewModel() {

    /** Current gear selection – values match VehicleGear constants.
     *  1 = P, 2 = R, 4 = N, 8 = D  (GEAR_SELECTION bit-flags)
     */
    val currentGear: StateFlow<Int> = clusterRepositoryImpl.currentGear

    /** Vehicle speed in m/s */
    val vehicleSpeed: StateFlow<Float> = clusterRepositoryImpl.vehicleSpeed

    fun registerVehicleProperty() {
        clusterRepositoryImpl.registerVehicleProperty()
    }

    fun unregisterVehicleProperty() {
        clusterRepositoryImpl.unregisterVehicleProperty()
    }

}