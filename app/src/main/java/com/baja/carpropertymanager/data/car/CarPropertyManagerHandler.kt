package com.baja.carpropertymanager.data.car

import android.car.Car
import android.car.VehicleAreaType
import android.car.hardware.property.CarPropertyManager
import android.content.Context
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CarPropertyManagerHandler @Inject constructor(
    @ApplicationContext private val context: Context
) {

    private var carInstance : Car? = null
    private var carPropertyManager: CarPropertyManager? = null

    fun connectCar(): Boolean {
        if (carPropertyManager != null) return true
        return try {
            carInstance = Car.createCar(context, null, Car.CAR_WAIT_TIMEOUT_DO_NOT_WAIT){
                car, ready ->
                if(ready){
                    carInstance = car
                    carPropertyManager = carInstance?.getCarManager(Car.PROPERTY_SERVICE) as CarPropertyManager
                }
            }
            Log.d("CarPropertyManagerHandler", "Successfully connected to Car service")
            carPropertyManager != null
        } catch (e: Exception) {
            Log.d("CarPropertyManagerHandler", "Failed to connect to Car service: ${e.message}")
            e.printStackTrace()
            false
        }
    }

    fun disconnectCar() {
        carPropertyManager = null
        carInstance?.disconnect()
        carInstance = null
        Log.d("CarPropertyManagerHandler", "Disconnected from Car service")
    }

    fun getCarPropertyManager(): CarPropertyManager? {
        if (carPropertyManager == null) {
            connectCar()
        }
        return carPropertyManager?: throw IllegalStateException("CarPropertyManager is not available. Ensure connectCar() is called successfully.")
    }

    fun <T> setProperty(propertyId: Int, value: T, areaId: Int = VehicleAreaType.VEHICLE_AREA_TYPE_GLOBAL) {
        try {
            when (value) {
                is Boolean -> getCarPropertyManager()?.setBooleanProperty(propertyId, areaId, value)
                is Int -> getCarPropertyManager()?.setIntProperty(propertyId, areaId, value)
                is Float -> getCarPropertyManager()?.setFloatProperty(propertyId, areaId, value)
                else -> throw IllegalArgumentException("Unsupported property type: $value")
            }
        } catch (e: Exception) {
            Log.e("CarPropertyManagerHandler", "Failed to set property $propertyId: ${e.message}")
        }
    }

    fun getBooleanProperty(propertyId : Int, areaId: Int = VehicleAreaType.VEHICLE_AREA_TYPE_GLOBAL): Boolean {
        return try{
            getCarPropertyManager()?.getBooleanProperty(propertyId, areaId) ?: false
        } catch (e: Exception) {
            Log.d("CarPropertyManagerHandler", "Failed to get property $propertyId: ${e.message}")
            false
        }
    }

    fun getIntProperty(propertyId : Int, areaId: Int = VehicleAreaType.VEHICLE_AREA_TYPE_GLOBAL): Int {
        return try{
            getCarPropertyManager()?.getIntProperty(propertyId, areaId) ?: 0
        } catch (e: Exception) {
            Log.d("CarPropertyManagerHandler", "Failed to get property $propertyId: ${e.message}")
            0
        }
    }

    fun getFloatProperty(propertyId : Int, areaId: Int = VehicleAreaType.VEHICLE_AREA_TYPE_GLOBAL): Float {
        return try{
            getCarPropertyManager()?.getFloatProperty(propertyId, areaId) ?: 0f
        } catch (e: Exception) {
            Log.d("CarPropertyManagerHandler", "Failed to get property $propertyId: ${e.message}")
            0f
        }
    }
}