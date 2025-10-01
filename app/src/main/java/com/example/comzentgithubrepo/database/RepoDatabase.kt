package com.example.comzentgithubrepo.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.comzentgithubrepo.dao.RepoDao
import com.example.comzentgithubrepo.model.Repository

@Database(entities = [Repository::class], version = 1, exportSchema = false)
abstract class RepoDatabase : RoomDatabase() {
    abstract fun repoDao(): RepoDao
}
