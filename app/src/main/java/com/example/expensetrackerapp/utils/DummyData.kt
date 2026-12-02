package com.example.expensetrackerapp.utils

import com.example.expensetrackerapp.model.Expenses


fun dummyData(): List<Expenses>
{
    return listOf(
        Expenses("","Lunch","300","FOOD","13/11/2026","",""),
        Expenses("","Lunch","300","FOOD","13/11/2026","",""),
        Expenses("","Lunch","300","FOOD","9/11/2026","",""),
        Expenses("","Lunch","300","FOOD","13/11/2026","",""),
        Expenses("","Lunch","300","FOOD","14/11/2026","",""),
        Expenses("","Lunch","300","FOOD","13/11/2026","",""),
        Expenses("","Lunch","300","FOOD","16/10/2026","",""),
    )
}