package com.baja.carpropertymanager.utils

import android.car.VehicleGear.GEAR_NEUTRAL
import android.car.VehicleGear.GEAR_PARK
import android.car.VehicleGear.GEAR_REVERSE
import android.car.VehicleGear.GEAR_DRIVE

object VehicleUtils {
    fun gearToIndex(rawGear: Int): Int = when (rawGear) {
        GEAR_PARK                           -> 0
        GEAR_REVERSE                        -> 1
        GEAR_NEUTRAL                        -> 2
        in GEAR_DRIVE..Int.MAX_VALUE  -> 3
        else                                -> 0
    }
}