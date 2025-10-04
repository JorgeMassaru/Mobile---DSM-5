package com.fatec.ktor.ui.screens


import com.fatec.ktor.data.model.Ddd

sealed class DddScreenState{
    object Idle:DddScreenState()
    object Loading:DddScreenState()
    data class Success(val ddds:List<Ddd>): DddScreenState()
    data class Error(val message:String): DddScreenState()
}