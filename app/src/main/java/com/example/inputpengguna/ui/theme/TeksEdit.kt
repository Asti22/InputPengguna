package com.example.inputpengguna.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@Composable
fun FormDataDiri(modifier: Modifier
){
    //variable-varible untuk mengingat nilai masukan dari keybord
    var textNama by remember { mutableMapOf( value =" ") }
    var textAlamat by remember { mutableMapOf(value = " ") }
    var textJK by remember { mutableMapOf(values = " ") }
}