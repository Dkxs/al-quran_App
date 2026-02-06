package com.example.testingg.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.testingg.ui.components.HomeComponentJson
import com.example.testingg.ui.theme.fontKonfiguration
import id.dreamfighter.android.compose.tojson.loadPayload
import id.dreamfighter.android.compose.tojson.ui.model.ConstructPart
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.*

@Composable
fun HomeScreen() {
    val sekarang = LocalDateTime.now()
    val formatter = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", Locale("id", "ID"))
    val tanggalTeks = sekarang.format(formatter)
    val nama = "Ahmad Fajarudin"
    val inisial = nama.split(" ").filter { it.isNotBlank() }.map { it.take(1) }.joinToString("").take(2).uppercase()

    val fonts = fontKonfiguration()
    val customData = remember {
        mutableMapOf<String, Any?>(
            "fonts" to fonts
        )
    }

    val fullJson = remember {
        """
        {
          "listItems": [
            {
              "type": "BOX",
              "props": { "fillMaxSize": true, "background": "#FFFFFF" },
              "listItems": [
                {
                   "type": "BOX",
                   "props": { "fillMaxWidth": true, "height": 240.0, "clip": { "type": "ROUND", "bottomStart": 32.0, "bottomEnd": 32.0 } },
                   "listItems": [ { "type": "BOX", "props": { "background": "#2563EB", "fillMaxWidth": true, "fillMaxHeight": true } } ]
                },
                {
                  "type": "COLUMN",
                  "props": { "fillMaxSize": true },
                  "listItems": [
                    ${HomeComponentJson.getHeaderJson(tanggalTeks, nama, inisial)},
                    {
                      "type": "COLUMN",
                      "props": { "weight": 1.0, "fillMaxWidth": true },
                      "listItems": [
                        ${HomeComponentJson.bannerJson},
                        ${HomeComponentJson.createFourIconsRowJson()},
                        ${HomeComponentJson.cardJSON},
                        ${HomeComponentJson.beritaJson}
                      ]
                    }
                  ]
                },
                {
                   "type": "COLUMN",
                   "props": { "fillMaxSize": true },
                   "listItems": [
                      { "type": "SPACER", "props": { "weight": 1.0 } },
                      { "type": "BOX", "props": { "fillMaxWidth": true, "padding": { "bottom": 12.0, "start": 16.0, "end": 16.0 } }, 
                        "listItems": [ ${HomeComponentJson.navBarJson} ] 
                      }
                   ]
                }
              ]
            }
          ]
        }
        """.trimIndent()
    }

    val payload = remember(fullJson) { loadPayload(fullJson) }

    Scaffold { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            payload?.listItems?.forEach { item ->
                ConstructPart(
                    listItems = item,
                    data = customData
                )
            }
        }
    }
}