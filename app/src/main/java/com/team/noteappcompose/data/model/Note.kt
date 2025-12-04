package com.team.noteappcompose.data.model

data class Note (
    val id: String? = null,
    val title: String = "",
    val desc: String = "",
    val color: String = ""
) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "title" to title,
            "desc" to desc,
            "color" to color
        )
    }
}