package com.team.noteappcompose.di

import com.team.noteappcompose.data.repo.NoteRepo
import com.team.noteappcompose.data.repo.NoteRepoRealImpl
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
    fun provideNoteRepo(): NoteRepo = NoteRepoRealImpl()
}
