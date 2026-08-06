package com.example.conversor_monedas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.conversor_monedas.ui.theme.Conversor_monedasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            ConversorMonedas()

        }
    }
}

@Composable
fun ConversorMonedas() {

    val listaMonedas = listOf("Dolar", "Euro", "Yuan", "Bolivar")

    val mapaCambioDolar = mapOf("Dolar" to 1.0, "Euro" to 1.2, "Yuan" to 20.21, "Bolivar" to 764.61)

    var monto by remember { mutableStateOf(0.0) }
    var monedaMonto by remember { mutableStateOf(0) }
    var monedaResultado by remember { mutableStateOf(0) }

    val resultado =
        monto *
                mapaCambioDolar[listaMonedas[monedaResultado]]!! /
                mapaCambioDolar[listaMonedas[monedaMonto]]!!

    val anchoPantalla = LocalConfiguration.current.screenWidthDp

    Column(modifier = Modifier.padding(30.dp).fillMaxSize(), verticalArrangement = Arrangement.Center){


            Row() {

                TextField(modifier = Modifier.size(height = 60.dp, width = (anchoPantalla/2-30).dp), value = "${if(monto==0.0) "" else monto}", onValueChange = { monto = it.toDouble() })

                Text(
                    listaMonedas[monedaMonto],
                    fontSize = 50.sp,
                    modifier = Modifier.clickable(onClick = {

                        monedaMonto++
                        if (monedaMonto >= listaMonedas.size) monedaMonto = 0

                    })
                )

            }


            Row() {

                Text("${if(resultado==0.0) "" else String.format("%.2f", resultado)}", fontSize = 40.sp, modifier = Modifier.size(height = 60.dp, width = (anchoPantalla/2-30).dp))

                Text(
                    listaMonedas[monedaResultado],
                    fontSize = 50.sp,
                    modifier = Modifier.clickable(onClick = {

                        monedaResultado++
                        if (monedaResultado >= listaMonedas.size) monedaResultado = 0

                    })
                )

            }




    }


}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun ConversorMonedasPreview() {

    ConversorMonedas()

}
