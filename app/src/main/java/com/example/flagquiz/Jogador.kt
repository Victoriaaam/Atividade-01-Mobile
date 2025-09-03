package com.example.flagquiz

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Jogador(
    val nome: String
) : Parcelable
