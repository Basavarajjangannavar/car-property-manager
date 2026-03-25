package com.baja.carpropertymanager.di

import com.baja.carpropertymanager.data.car.CarPropertyManagerHandler
import com.baja.carpropertymanager.data.manager.ClusterSignalManager
import com.baja.carpropertymanager.data.repository.ClusterRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideClusterSignalManager(carPropertyManagerHandler: CarPropertyManagerHandler): ClusterSignalManager{
        return ClusterSignalManager(carPropertyManagerHandler)
    }
    @Provides
    @Singleton
    fun provideClusterRepository(clusterSignalManager: ClusterSignalManager): ClusterRepositoryImpl {
        return ClusterRepositoryImpl(clusterSignalManager)
    }


}