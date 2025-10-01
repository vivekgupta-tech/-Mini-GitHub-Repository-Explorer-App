package com.example.comzentgithubrepo.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "repository")
data class Repository(
    @PrimaryKey val id: Long,
    val name: String,
    val owner: String,
    val avatarUrl: String,
    val stars: Int,
    val description: String?,
    val htmlUrl: String,
    val query: String
) : Parcelable
