package com.example.comzentgithubrepo.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.comzentgithubrepo.model.Repository

@Dao
interface RepoDao {

    @Query("SELECT * FROM repository WHERE `query` = :q")
    fun repoQuery(q: String): LiveData<List<Repository>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(repos: List<Repository>)

    @Query("DELETE FROM repository WHERE `query` = :q")
    suspend fun delete(q: String)
}
