package org.delcom.pam_p4_ifs23032.module

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.delcom.pam_p4_ifs23032.network.rumahadat.service.IRumahAdatAppContainer
import org.delcom.pam_p4_ifs23032.network.rumahadat.service.IRumahAdatRepository
import org.delcom.pam_p4_ifs23032.network.rumahadat.service.RumahAdatAppContainer

@Module
@InstallIn(SingletonComponent::class)
object RumahAdatModule {
    @Provides
    fun provideContainer(): IRumahAdatAppContainer = RumahAdatAppContainer()

    @Provides
    fun provideRepository(container: IRumahAdatAppContainer): IRumahAdatRepository {
        return container.rumahAdatRepository
    }
}
