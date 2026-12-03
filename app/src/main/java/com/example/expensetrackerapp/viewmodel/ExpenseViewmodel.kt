package com.example.expensetrackerapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.expensetrackerapp.repository.ExpenseRepository
import com.example.expensetrackerapp.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ExpenseViewmodel @Inject constructor(private val repository: ExpenseRepository): ViewModel() {

    private val _expenseState = MutableStateFlow<Resource>(Resource.Test)
    val expenseState: StateFlow<Resource> = _expenseState
    var SelectedExpenseid by mutableStateOf<String?>(null)
    var showDialog by mutableStateOf(false)
    fun deleteExpense(expenseId: String)
    {
        repository.deleteExpense(expenseId) {result->
            _expenseState.value = result
        }
    }


    fun resetExpenseState()
    {
        _expenseState.value = Resource.Test
    }
}