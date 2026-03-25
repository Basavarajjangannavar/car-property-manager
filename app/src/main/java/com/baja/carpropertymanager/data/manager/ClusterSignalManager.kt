package com.baja.carpropertymanager.data.manager

import android.car.VehiclePropertyIds
import android.car.hardware.CarPropertyValue
import android.car.hardware.property.CarPropertyManager
import android.util.Log
import com.baja.carpropertymanager.data.car.CarPropertyManagerHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ClusterSignalManager @Inject constructor(
    private val carPropertyManagerHandler: CarPropertyManagerHandler
) {

    private val _currentGear = MutableStateFlow(0)
    val currentGear: StateFlow<Int> = _currentGear

    private val _vehicleSpeed = MutableStateFlow(0f)
    val vehicleSpeed:StateFlow<Float> = _vehicleSpeed

    val requestedPropertyIds = listOf(
        VehiclePropertyIds.IGNITION_STATE,
        VehiclePropertyIds.GEAR_SELECTION,
        VehiclePropertyIds.PERF_VEHICLE_SPEED
    )

    private val registeredPropertyIds = mutableSetOf<Int>()

    fun registerCallBack(){
        try{
            val manager = carPropertyManagerHandler.getCarPropertyManager() ?: return
            val supportedPropertyIds = manager.propertyList.map { it.propertyId }.toSet()
            requestedPropertyIds.forEach { id ->
                if (id !in supportedPropertyIds) {
                    Log.w("CarPropertyManagerHandler", "Skipping unsupported propertyId=$id")
                    return@forEach
                }

                val isRegistered = manager.registerCallback(
                    propertyCallBacks,
                    id,
                    CarPropertyManager.SENSOR_RATE_ONCHANGE
                )
                if (isRegistered) {
                    registeredPropertyIds += id
                } else {
                    Log.w("CarPropertyManagerHandler", "Failed to register callback for propertyId=$id")
                }
            }

        }catch (e: Exception) {
            Log.d("CarPropertyManagerHandler", "Failed to register callbacks: ${e.message}")
            e.printStackTrace()
        }
    }

    fun unregisterCallBack(){
        val manager = carPropertyManagerHandler.getCarPropertyManager() ?: return
        registeredPropertyIds.forEach { id ->
            manager.unregisterCallback(propertyCallBacks, id)
        }
        registeredPropertyIds.clear()
        carPropertyManagerHandler.disconnectCar()
    }

    val propertyCallBacks = object : CarPropertyManager.CarPropertyEventCallback{
        override fun onChangeEvent(propertyId: CarPropertyValue<*>?) {
            when(propertyId?.propertyId){
                VehiclePropertyIds.IGNITION_STATE -> {
                    val ignition = propertyId.value as? Int ?: 0
                    Log.d("CarPropertyManagerHandler", "Ignition state changed: $ignition")
                }
                VehiclePropertyIds.GEAR_SELECTION -> {
                    val gear = propertyId.value as? Int ?: 0
                    _currentGear.value = gear
                    Log.d("CarPropertyManagerHandler", "Current gear changed: $gear")
                }
                VehiclePropertyIds.PERF_VEHICLE_SPEED -> {
                    val speed = propertyId.value as? Float ?: 0f
                    _vehicleSpeed.value = speed
                    Log.d("CarPropertyManagerHandler", "Speed changed: $speed m/s")
                }
                else -> {
                    Log.d("CarPropertyManagerHandler", "Property changed: ${propertyId?.propertyId} value=${propertyId?.value}")
                }
            }
        }

        override fun onErrorEvent(p0: Int, p1: Int) {
            Log.d("CarPropertyManagerHandler", "Error event for propertyId=$p0 areaId=$p1")
        }
    }
}