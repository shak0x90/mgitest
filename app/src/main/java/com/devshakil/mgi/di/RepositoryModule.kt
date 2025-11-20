package com.devshakil.mgi.di


import com.devshakil.mgi.prefmanager.AppPreference
import com.devshakil.mgi.prefmanager.AppPreferenceImpl

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds
    fun bindAppPreferenceRepository(repo: AppPreferenceImpl): AppPreference

//    @Binds
//    fun bindSupHomeRepo(repo:HomeRepoImpl):SupHomeRepo
//    @Binds
//    fun bindAdminresponse(repo: AdminrepoImpl):AdminRepo
}