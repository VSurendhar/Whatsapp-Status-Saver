package com.voiddevelopers.wastatussaver.di.module

import android.content.Context
import com.voiddevelopers.wastatussaver.core.analytics.FirebaseAnalyticsClient
import com.voiddevelopers.wastatussaver.data.prefdatastoremanager.DataStorePreferenceManager
import com.voiddevelopers.wastatussaver.data.prefdatastoremanager.DataStorePreferenceManagerImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppModule {

    @Provides
    @Singleton
    fun provideDataStoreManager(@ApplicationContext context: Context): DataStorePreferenceManager =
        DataStorePreferenceManagerImpl(context)

    @Provides
    @Singleton
    fun provideFirebaseAnalyticsClient(
        @ApplicationContext context: Context
    ): FirebaseAnalyticsClient = FirebaseAnalyticsClient(context)
}
