package com.example.inputpengguna.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@Composable
fun FormDataDiri(modifier: Modifier
){
    //variable-varible untuk mengingat nilai masukan dari keybord
    var textNama by remember { mutableStateOf( value =" ") }
    var textAlamat by remember { mutableStateOf(value = " ") }
    var textJK by remember {mutableStateOf(value = "")}

    //variable-variable untuk menyimpan dta yang diperoleh
    var nama by remember { mutableStateOf(value = "") }
    var alamat by remember { mutableStateOf(value = "") }
    var jenis by remember {mutableStateOf(value = "")}

    val gender: List<String> = listOf("Laki-Laki", "Perempuan")

}