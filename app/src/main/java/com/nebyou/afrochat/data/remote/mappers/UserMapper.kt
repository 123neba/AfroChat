package com.nebyou.afrochat.data.remote.mappers

import com.nebyou.afrochat.data.local.entities.UserEntity
import com.nebyou.afrochat.data.remote.firebase.model.FirebaseUserDto
import com.nebyou.afrochat.domain.models.User

fun UserEntity.toDomain() = User(
    username = username,
    displayName = displayName ?: username,
    imageUrl = profileImageUrl,
    lastSeen = lastSeen ?: 0L,
    isOnline = isOnline
)

fun User.toEntity() = UserEntity(
    username = username,
    displayName = displayName,
    profileImageUrl = imageUrl,
    lastSeen = lastSeen,
    isOnline = isOnline
)

fun FirebaseUserDto.toEntity() = UserEntity(
    username = username,
    displayName = displayName,
    profileImageUrl = profileImageUrl,
    lastSeen = lastSeen,
    isOnline = isOnline
)
