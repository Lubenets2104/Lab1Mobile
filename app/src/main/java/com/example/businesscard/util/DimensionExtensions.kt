package com.example.businesscard.util

import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType

fun Float.toSp(): TextUnit = TextUnit(this, TextUnitType.Sp)
