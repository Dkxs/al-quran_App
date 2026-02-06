package com.example.testingg.ui.components

fun iconItems(
    label: String,
    iconUrl: String,
    textColor: String = "#64748B"
): String {
    val id = label.lowercase().replace(" ", "_")
    return """
    {
      "type": "COLUMN",
      "horizontalAlignment": "CENTER",
      "props": { "weight": 1.0 },
      "listItems": [
        {
          "type": "BOX",
          "props": {
            "width": 50.0, "height": 50.0,
            "clip": { "type": "ROUND", "topStart": 15.0, "topEnd": 15.0, "bottomStart": 15.0, "bottomEnd": 15.0 }
          },
          "listItems": [
            {
              "type": "BOX",
              "props": {
                "background": "#4D2563EB",
                "fillMaxWidth": true, "fillMaxHeight": true,
                "padding": { "start": 1.0, "end": 1.0, "top": 1.0, "bottom": 1.0 }
              },
              "listItems": [
                {
                  "type": "BOX",
                  "props": {
                    "clip": { "type": "ROUND", "topStart": 14.0, "topEnd": 14.0, "bottomStart": 14.0, "bottomEnd": 14.0 },
                    "fillMaxWidth": true, "fillMaxHeight": true
                  },
                  "listItems": [
                    {
                      "type": "BOX",
                      "contentAlignment": "CENTER",
                      "props": { "background": "#EFF6FF", "fillMaxWidth": true, "fillMaxHeight": true },
                      "listItems": [
                        {
                          "type": "GLIDE_IMAGE",
                          "name": "img_$id",
                          "props": { "url": "$iconUrl", "width": 24.0, "contentScale": "Fit" }
                        }
                      ]
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "type": "TEXT",
          "message": "$label",
          "textAlign": "CENTER", "textFont": "10", "fontWeight": "NORMAL",
          "fontFamily": "inter_bold", "color": "$textColor",
          "props": { "padding": { "top": 8.0 } }
        }
      ]
    }
    """.trimIndent()
}