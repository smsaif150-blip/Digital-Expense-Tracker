package com.example.expensetrackerapp.repository

import com.example.expensetrackerapp.utils.Resource
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject

class ExpenseRepository @Inject constructor(private val db: FirebaseFirestore) {


    fun deleteExpense(expenseId: String,onResult:(Resource)-> Unit)
    {
        db.collection("Expenses")
            .document(expenseId)
            .delete()
            .addOnSuccessListener {
                onResult(Resource.Success)
            }
            .addOnFailureListener {
                onResult(Resource.Failure(it.message.toString()))
            }
    }
}