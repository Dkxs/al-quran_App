package com.example.testingg.ui.components

import com.example.testingg.ui.components.iconItems

object HomeComponentJson {

    fun getHeaderJson(tanggalTeks: String, nama: String, inisial: String) = """
    {
        "type": "COLUMN",
        "props": {
        "fillMaxWidth": true
    },
        "listItems": [
        {
            "type": "ROW",
            "props": {
            "fillMaxWidth": true,
            "padding": { "top": 24.0, "bottom": 10.0, "start": 20.0, "end": 20.0 }
        },
            "listItems": [
            {
                "type": "COLUMN",
                "weight": 1.0,
                "horizontalAlignment": "START",
                "listItems": [
                {
                    "type": "TEXT",
                    "message": "$tanggalTeks",
                    "textFont": "DEFAULT",
                    "color": "#FFFFFF",
                    "alignment": "START",
                    "fontFamily": "inter_regular"
                },
                {
                    "type": "TEXT",
                    "message": "Selamat Sore, ${nama.substringBefore(" ")}",
                    "fontWeight": "BOLD",
                    "textFont": "BIG",
                    "color": "#FFFFFF",
                    "props": { "padding": { "top": 2.0 } },
                    "alignment": "START",
                    "fontFamily": "inter_bold"
                }
                ]
            },
            {
                "type": "BOX",
                "contentAlignment": "CENTER",
                "props": {
                "width": 30.0,
                "height": 30.0,
                "clip": {
                "type": "ROUND",
                "topStart": 15.0, "topEnd": 15.0, "bottomStart": 15.0, "bottomEnd": 15.0
            }
            },
                "listItems": [
                {
                    "type": "BOX",
                    "props": {
                    "width": 30.0,
                    "height": 30.0,
                    "background": "#3B82F6"
                },
                    "listItems": []
                },
                {
                    "type": "TEXT",
                    "message": "$inisial",
                    "color": "#FFFFFF",
                    "textFont": "TINY"
                }
                ]
            }
            ]
        },
        {
            "type": "BOX",
            "props": {
            "fillMaxWidth": true,
            "height": 45.0,
            "padding": { "start": 20.0, "end": 20.0, "top": 5.0, "bottom": 5.0 },
            "clip": {
            "type": "ROUND",
            "topStart": 8.0, "topEnd": 8.0, "bottomStart":8.0, "bottomEnd": 8.0
        }
        },
            "listItems": [
            {
                "type": "BOX",
                "props": {
                "fillMaxWidth": true,
                "fillMaxHeight": true,
                "background": "#94A3B8"
            },
                "listItems": [
                {
                    "type": "BOX",
                    "props": {
                    "fillMaxWidth": true,
                    "fillMaxHeight": true,
                    "padding": { "start": 1.0, "end": 1.0, "top": 1.0, "bottom": 1.0 },
                    "clip": {
                    "type": "ROUND",
                    "topStart": 7.0, "topEnd": 7.0, "bottomStart": 7.0, "bottomEnd": 7.0
                }
                },
                    "listItems": [
                    {
                        "type": "BOX",
                        "props": {
                        "fillMaxWidth": true,
                        "fillMaxHeight": true,
                        "background": "#FFFFFF"
                    },
                        "contentAlignment": "CENTER_START",
                        "listItems": [
                        {
                            "type": "TEXT",
                            "message": "Cari Surah...",
                            "color": "#94A3B8",
                            "textFont": "SMALL",
                            "props": {
                            "align": "CENTER_START",
                            "padding": { "start": 12.0 }
                        }
                        }
                        ]
                    }
                    ]
                }
                ]
            }
            ]
        }
        ]
    }
    """.trimIndent()

    val bannerJson = """
{
  "type": "BOX",
  "props": {
    "padding": {
      "start": 16.0,
      "end": 16.0,
      "top": 10.0,
      "bottom": 10.0
    }
  },
  "listItems": [
    {
      "type": "BOX",
      "props": {
        "fillMaxWidth": true,
        "clip": {
          "type": "ROUND",
          "topStart": 32.0,
          "topEnd": 32.0,
          "bottomStart": 32.0,
          "bottomEnd": 32.0
        }
      },
      "listItems": [
        {
          "type": "BOX",
          "props": {
            "fillMaxWidth": true,
            "background": "#4D3B82F6"
          },
          "listItems": [
            {
              "type": "BOX",
              "props": {
                "fillMaxWidth": true,
                "padding": {
                  "start": 1.5,
                  "end": 1.5,
                  "top": 1.5,
                  "bottom": 1.5
                },
                "clip": {
                  "type": "ROUND",
                  "topStart": 30.5,
                  "topEnd": 30.5,
                  "bottomStart": 30.5,
                  "bottomEnd": 30.5
                }
              },
              "listItems": [
                {
                  "type": "BOX",
                  "props": {
                    "fillMaxWidth": true,
                    "background": "#FFFFFF",
                    "padding": {
                      "start": 20.0,
                      "end": 20.0,
                      "top": 20.0,
                      "bottom": 20.0
                    }
                  },
                  "listItems": [
                    {
                      "type": "COLUMN",
                      "props": {
                        "fillMaxWidth": true
                      },
                      "listItems": [
                        {
                          "type": "ROW",
                          "props": {
                            "fillMaxWidth": true
                          },
                          "listItems": [
                            {
                              "type": "BOX",
                              "props": {
                                "clip": {
                                  "type": "ROUND",
                                  "topStart": 13.0,
                                  "topEnd": 13.0,
                                  "bottomStart": 13.0,
                                  "bottomEnd": 13.0
                                }
                              },
                              "listItems": [
                                {
                                  "type": "BOX",
                                  "props": {
                                    "background": "#DBEAFE"
                                  },
                                  "listItems": [
                                    {
                                      "type": "BOX",
                                      "props": {
                                        "padding": {
                                          "start": 1.0,
                                          "end": 1.0,
                                          "top": 1.0,
                                          "bottom": 1.0
                                        },
                                        "clip": {
                                          "type": "ROUND",
                                          "topStart": 12.0,
                                          "topEnd": 12.0,
                                          "bottomStart": 12.0,
                                          "bottomEnd": 12.0
                                        }
                                      },
                                      "listItems": [
                                        {
                                          "type": "BOX",
                                          "props": {
                                            "background": "#EFF6FF",
                                            "padding": {
                                              "top": 5.0,
                                              "bottom": 5.0,
                                              "start": 11.0,
                                              "end": 11.0
                                            }
                                          },
                                          "listItems": [
                                            {
                                              "type": "TEXT",
                                              "message": "AYAT HARI INI",
                                              "color": "#2563EB",
                                              "textFont": "12",
                                              "fontWeight": "BOLD",
                                              "fontFamily": "inter_ekstrabold"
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
                              "type": "BOX",
                              "props": {
                                "weight": 1.0
                              }
                            }
                          ]
                        },
                        {
                          "type": "COLUMN",
                          "horizontalAlignment": "CENTER",
                          "props": {
                            "fillMaxWidth": true
                          },
                          "listItems": [
                            {
                              "type": "BOX",
                              "props": {
                                "height": 24.0,
                                "fillMaxWidth": true
                              }
                            },
                            {
                              "type": "TEXT",
                              "message": "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا",
                              "color": "#0F172A",
                              "textFont": "32",
                              "textAlign": "CENTER",
                              "fontFamily": "amiri_bold"
                            },
                            {
                              "type": "BOX",
                              "props": {
                                "height": 24.0,
                                "fillMaxWidth": true
                              }
                            },
                            {
                              "type": "TEXT",
                              "message": "\"Maka sesungguhnya bersama kesulitan\nada kemudahan.\"",
                              "color": "#808da0",
                              "textFont": "DEFAULT",
                              "textAlign": "CENTER",
                              "fontFamily": "inter_italic"
                            },
                            {
                              "type": "BOX",
                              "props": {
                                "height": 12.0,
                                "fillMaxWidth": true
                              }
                            },
                            {
                              "type": "TEXT",
                              "message": "QS. AL-INSYIRAH: 5",
                              "color": "#2563EB",
                              "textFont": "12",
                              "textAlign": "CENTER",
                              "fontFamily": "inter_bold"
                            }
                          ]
                        }
                      ]
                    }
                  ]
                }
              ]
            }
          ]
        }
      ]
    }
  ]
}
""".trimIndent()

    fun createFourIconsRowJson(): String {
        val icon1 = iconItems("KIBLAT", "https://cdn-icons-png.flaticon.com/512/4245/4245464.png")
        val icon2 = iconItems("INSPIRASI", "https://cdn-icons-png.flaticon.com/512/2918/2918200.png")
        val icon3 = iconItems("DOA", "https://cdn-icons-png.flaticon.com/512/5221/5221248.png")
        val icon4 = iconItems("MASJID", "https://cdn-icons-png.flaticon.com/512/14048/14048655.png")

        return """
    {
      "type": "ROW",
      "horizontalArrangement": "SPACE_EVENLY",
      "props": {
        "fillMaxWidth": true,
        "padding": { "top": 12.0, "bottom": 12.0, "start": 8.0, "end": 8.0 }
      },
      "listItems": [
        $icon1,
        $icon2,
        $icon3,
        $icon4
      ]
    }
    """.trimIndent()
    }

    val cardJSON = """
{
  "type": "ROW",
  "props": {
    "fillMaxWidth": true,
    "padding": { "start": 16.0, "end": 16.0, "top": 16.0, "bottom": 16.0 }
  },
  "listItems": [
    {
      "type": "BOX",
      "props": {
        "weight": 1.0,
        "height": 140.0,
        "clip": {
          "type": "ROUND",
          "topStart": 32.0, "topEnd": 32.0, "bottomStart": 32.0, "bottomEnd": 32.0
        }
      },
      "listItems": [
        {
          "type": "BOX",
          "props": {
            "background": "#EBF5FF",
            "fillMaxWidth": true,
            "fillMaxHeight": true,
            "padding": { "start": 24.0, "top": 20.0, "end": 16.0, "bottom": 16.0 }
          },
          "listItems": [
            {
              "type": "COLUMN",
              "horizontalAlignment": "START",
              "props": { "fillMaxWidth": true },
              "listItems": [
                { 
                  "type": "TEXT", "message": "Jadwal Sholat", "textFont": "11", "color": "#3763eb", 
                  "fontWeight": "BOLD", "fontFamily": "poppins_bold", "textAlign": "START",
                  "alignment": "START", "props": { "fillMaxWidth": true }
                },
                { 
                  "type": "TEXT", "message": "Maghrib", "textFont": "16", "color": "#000000", 
                  "fontWeight": "BOLD", "fontFamily": "poppins_bold", "textAlign": "START",
                  "alignment": "START", "props": { 
                    "fillMaxWidth": true, 
                    "padding": { "top": 1.0 } 
                  }
                },
                { 
                  "type": "TEXT", "message": "18:02", "textFont": "24", "color": "#000000", 
                  "fontWeight": "BOLD", "fontFamily": "poppins_bold", "textAlign": "START",
                  "alignment": "START", "props": { 
                    "fillMaxWidth": true,
                    "padding": { "top": 15.0 }
                  }
                },
                { 
                  "type": "TEXT", "message": "1j 22m lagi", "textFont": "10", "color": "#94A3B8", 
                  "fontWeight": "NORMAL", "textAlign": "START", "alignment": "START",
                  "props": { 
                    "fillMaxWidth": true, 
                    "padding": { "top": 7.0 } 
                  } 
                }
              ]
            }
          ]
        }
      ]
    },
    { "type": "BOX", "props": { "width": 16.0 } }, 
    {
      "type": "BOX",
      "props": {
        "weight": 1.0,
        "height": 140.0,
        "clip": {
          "type": "ROUND",
          "topStart": 32.0, "topEnd": 32.0, "bottomStart": 32.0, "bottomEnd": 32.0
        }
      },
      "listItems": [
        {
          "type": "BOX",
          "props": {
            "background": "#EBF5FF",
            "fillMaxWidth": true,
            "fillMaxHeight": true,
            "padding": { "start": 24.0, "top": 20.0, "end": 16.0, "bottom": 16.0 }
          },
          "listItems": [
            {
              "type": "COLUMN",
              "horizontalAlignment": "START",
              "props": { "fillMaxWidth": true },
              "listItems": [
                { "type": "TEXT", "message": "TERAKHIR BACA", "textFont": "10", "color": "#3763eb", "fontWeight": "NORMAL", "textAlign": "START", "alignment": "START","fontFamily": "poppins_bold", "props": { "fillMaxWidth": true } },
                { "type": "TEXT", "message": "Al-Kahf", "textFont": "16", "color": "#1E293B", "fontWeight": "BOLD", "textAlign": "START", "alignment": "START","fontFamily": "poppins_bold", "props": { "fillMaxWidth": true, "padding": { "top": 1.0 } } },
                { "type": "TEXT", "message": "Ayat 24 / 110", "textFont": "12", "color": "#64748B", "fontWeight": "NORMAL", "textAlign": "START", "alignment": "START", "props": { "fillMaxWidth": true,"padding": { "top": 40.0, "bottom":8.0 }  } },
                 {
                  "type": "COLUMN",
                  "horizontalAlignment": "START",
                  "props": { 
                    "fillMaxWidth": true,
                    "padding": { "top": 15.0 } 
                  },
                  "listItems": [
                    {
                      "type": "BOX",
                      "contentAlignment": "CENTER_START",
                      "props": {
                        "fillMaxWidth": true,
                        "height": 9.0,
                        "clip": { 
                          "type": "ROUND", 
                          "topStart": 10.0, "topEnd": 10.0, "bottomStart": 10.0, "bottomEnd": 10.0 
                        }
                      },
                      "listItems": [
                        {
                          "type": "BOX",
                          "props": {
                            "fillMaxWidth": true,
                            "fillMaxHeight": true,
                            "background": "#593B82F6"
                          }
                        },
                        {
                          "type": "ROW",
                          "props": { "fillMaxWidth": true, "fillMaxHeight": true },
                          "listItems": [
                            {
                              "type": "BOX",
                              "props": {
                                "weight": 0.22, 
                                "fillMaxHeight": true,
                                "background": "#3B82F6",
                                "clip": { 
                                  "type": "ROUND", 
                                  "topStart": 10.0, "topEnd": 10.0, "bottomStart": 10.0, "bottomEnd": 10.0 
                                }
                              }
                            },
                            {
                              "type": "BOX",
                              "props": { "weight": 0.78 }
                            }
                          ]
                        }
                      ]
                    }
                  ]
                }
              ]
            }
          ]
        }
      ]
    }
  ]
}
""".trimIndent()


    val beritaJson = """
{
  "type": "COLUMN",
  "props": {
    "fillMaxWidth": true
  },
  "listItems": [
    {
      "type": "ROW",
      "props": {
        "fillMaxWidth": true,
        "padding": { "start": 16.0, "end": 16.0, "top": 16.0, "bottom": 8.0 },
        "verticalAlignment": "CENTER"
      },
      "listItems": [
        {
          "type": "TEXT",
          "message": "JELAJAHI LEBIH LUAS",
          "color": "#1E293B",
          "textFont": "16",
          "fontWeight": "BOLD",
          "fontFamily": "poppins_bold"
        }
      ]
    },
    {
      "type": "ROW",
      "props": {
        "fillMaxWidth": true,
        "padding": { "start": 16.0, "end": 16.0, "top": 8.0, "bottom": 16.0 }
      },
      "listItems": [
        {
          "type": "BOX",
          "props": {
            "weight": 1.0,
            "height": 100.0,
            "background": "#663B82F6",
            "clip": { "type": "ROUND", "topStart": 16.0, "topEnd": 16.0, "bottomStart": 16.0, "bottomEnd": 16.0 }
          }
        },
        { "type": "SPACER", "props": { "width": 12.0 } },
        {
          "type": "BOX",
          "props": {
            "weight": 1.0,
            "height": 100.0,
            "background": "#6610B981",
            "clip": { "type": "ROUND", "topStart": 16.0, "topEnd": 16.0, "bottomStart": 16.0, "bottomEnd": 16.0 }
          }
        },
        { "type": "SPACER", "props": { "width": 12.0 } },
        {
          "type": "BOX",
          "props": {
            "weight": 1.0,
            "height": 100.0,
            "background": "#668B5CF6",
            "clip": { "type": "ROUND", "topStart": 16.0, "topEnd": 16.0, "bottomStart": 16.0, "bottomEnd": 16.0 }
          }
        }
      ]
    }
  ]
}
    """.trimIndent()


    val navBarJson = """
{
  "type": "BOX",
  "props": {
    "fillMaxWidth": true,
    "padding": { "start": 0.0, "end": 0.0, "bottom": 0.0, "top": 0.0 }
  },
  "listItems": [
    {
      "type": "BOX",
      "props": {
        "fillMaxWidth": true,
        "background": "#FFFFFF",
        "clip": { 
          "type": "ROUND", 
          "topStart": 24.0, "topEnd": 24.0, "bottomStart": 0.0, "bottomEnd": 0.0 
        }
      },
      "listItems": [
        {
          "type": "BOX",
          "props": {
            "fillMaxWidth": true,
            "height": 1.0,
            "background": "#F1F5F9"
          }
        },
        {
          "type": "BOX",
          "props": {
            "fillMaxWidth": true,
            "padding": { "top": 20.0, "bottom": 32.0 }
          },
          "listItems": [
            {
              "type": "ROW",
              "props": { "fillMaxWidth": true, "verticalAlignment": "CENTER" },
              "listItems": [
                {
                  "type": "COLUMN",
                  "props": { "horizontalAlignment": "CENTER", "weight": 1.0, "action": "NAV_HOME" },
                  "listItems": [
                    { 
                      "type": "GLIDE_IMAGE", 
                      "name": "img_home",
                      "props": { 
                        "url": "https://cdn-icons-png.flaticon.com/512/1946/1946436.png",
                        "width": 24.0, "height": 24.0 
                      } 
                    },
                    { "type": "TEXT", "message": "Beranda", "textFont": "10", "color": "#2563EB", "fontWeight": "BOLD", "props": { "padding": { "top": 6.0 } } }
                  ]
                },
                {
                  "type": "COLUMN",
                  "props": { "horizontalAlignment": "CENTER", "weight": 1.0, "action": "NAV_QURAN" },
                  "listItems": [
                    { 
                      "type": "GLIDE_IMAGE", 
                      "name": "img_quran",
                      "props": { 
                        "url": "https://cdn-icons-png.flaticon.com/512/8717/8717729.png",
                        "width": 24.0, "height": 24.0 
                      } 
                    },
                    { "type": "TEXT", "message": "Al-Quran", "textFont": "10", "color": "#94A3B8", "props": { "padding": { "top": 6.0 } } }
                  ]
                },
                {
                  "type": "COLUMN",
                  "props": { "horizontalAlignment": "CENTER", "weight": 1.0, "action": "NAV_PRAYER" },
                  "listItems": [
                    { 
                      "type": "GLIDE_IMAGE", 
                      "name": "img_prayer",
                      "props": { 
                        "url": "https://cdn-icons-png.flaticon.com/512/9953/9953652.png",
                        "width": 24.0, "height": 24.0 
                      } 
                    },
                    { "type": "TEXT", "message": "Shalat", "textFont": "10", "color": "#94A3B8", "props": { "padding": { "top": 6.0 } } }
                  ]
                },
                {
                  "type": "COLUMN",
                  "props": { "horizontalAlignment": "CENTER", "weight": 1.0, "action": "NAV_PROFILE" },
                  "listItems": [
                    { 
                      "type": "GLIDE_IMAGE", 
                      "name": "img_profile",
                      "props": { 
                        "url": "https://cdn-icons-png.flaticon.com/512/2319/2319383.png",
                        "width": 24.0, "height": 24.0 
                      } 
                    },
                    { "type": "TEXT", "message": "Profil", "textFont": "10", "color": "#94A3B8", "props": { "padding": { "top": 6.0 } } }
                  ]
                }
              ]
            }
          ]
        }
      ]
    }
  ]
}
""".trimIndent()

}