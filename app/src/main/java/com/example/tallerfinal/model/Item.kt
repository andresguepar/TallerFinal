package com.example.tallerfinal.model

/**
 * Small typealias to expose a "model" symbol while keeping Room's entity
 * implementation in data.local.ItemEntity. This keeps project structure
 * aligned with the assignment (a model package) but avoids moving the
 * Room entity which is already configured.
 */
typealias Item = com.example.tallerfinal.data.local.ItemEntity
