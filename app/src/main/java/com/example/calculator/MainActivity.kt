package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow
import kotlin.math.sqrt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorScreen()
        }
    }
}

@Composable
fun CalculatorScreen() {
    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf("") }
    var operation by remember { mutableStateOf("") }
    var clearDisplay by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Дисплей
        Text(
            text = display,
            fontSize = 40.sp,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 16.dp)
        )

        // Клавиатура
        Column(
            modifier = Modifier.weight(4f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Первая строка: C, /, ^, √
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Кнопка C
                Button(
                    onClick = {
                        display = "0"
                        firstNumber = ""
                        operation = ""
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("C", fontSize = 20.sp)
                }

                // Кнопка /
                Button(
                    onClick = {
                        if (firstNumber.isEmpty()) {
                            firstNumber = display
                            operation = "/"
                            clearDisplay = true
                        }
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("/", fontSize = 20.sp)
                }

                // Кнопка ^ (степень)
                Button(
                    onClick = {
                        if (firstNumber.isEmpty()) {
                            firstNumber = display
                            operation = "^"
                            clearDisplay = true
                        }
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("^", fontSize = 20.sp)
                }

                // Кнопка √ (корень)
                Button(
                    onClick = {
                        val number = display.toDoubleOrNull() ?: 0.0
                        display = if (number >= 0) sqrt(number).toString() else "Ошибка"
                        clearDisplay = true
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("√", fontSize = 20.sp)
                }
            }

            // Вторая строка: 7 8 9 ×
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Кнопка 7
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "7" else display + "7"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("7", fontSize = 20.sp)
                }

                // Кнопка 8
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "8" else display + "8"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("8", fontSize = 20.sp)
                }

                // Кнопка 9
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "9" else display + "9"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("9", fontSize = 20.sp)
                }

                // Кнопка × (умножение)
                Button(
                    onClick = {
                        if (firstNumber.isEmpty()) {
                            firstNumber = display
                            operation = "*"
                            clearDisplay = true
                        }
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("×", fontSize = 20.sp)
                }
            }

            // Третья строка: 4 5 6 -
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Кнопка 4
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "4" else display + "4"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("4", fontSize = 20.sp)
                }

                // Кнопка 5
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "5" else display + "5"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("5", fontSize = 20.sp)
                }

                // Кнопка 6
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "6" else display + "6"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("6", fontSize = 20.sp)
                }

                // Кнопка - (вычитание)
                Button(
                    onClick = {
                        if (firstNumber.isEmpty()) {
                            firstNumber = display
                            operation = "-"
                            clearDisplay = true
                        }
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("-", fontSize = 20.sp)
                }
            }

            // Четвертая строка: 1 2 3 +
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Кнопка 1
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "1" else display + "1"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("1", fontSize = 20.sp)
                }

                // Кнопка 2
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "2" else display + "2"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("2", fontSize = 20.sp)
                }

                // Кнопка 3
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "3" else display + "3"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("3", fontSize = 20.sp)
                }

                // Кнопка + (сложение)
                Button(
                    onClick = {
                        if (firstNumber.isEmpty()) {
                            firstNumber = display
                            operation = "+"
                            clearDisplay = true
                        }
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("+", fontSize = 20.sp)
                }
            }

            // Пятая строка: 0 . =
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Кнопка 0
                Button(
                    onClick = {
                        display = if (display == "0" || clearDisplay) "0" else display + "0"
                        clearDisplay = false
                    },
                    modifier = Modifier.weight(2f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("0", fontSize = 20.sp)
                }

                // Кнопка .
                Button(
                    onClick = {
                        if (!display.contains(".")) {
                            display += "."
                        }
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(".", fontSize = 20.sp)
                }

                // Кнопка =
                Button(
                    onClick = {
                        if (firstNumber.isNotEmpty() && operation.isNotEmpty()) {
                            val first = firstNumber.toDoubleOrNull() ?: 0.0
                            val second = display.toDoubleOrNull() ?: 0.0

                            display = when (operation) {
                                "+" -> (first + second).toString()
                                "-" -> (first - second).toString()
                                "*" -> (first * second).toString()
                                "/" -> if (second != 0.0) (first / second).toString() else "Ошибка"
                                "^" -> first.pow(second).toString()
                                else -> display
                            }

                            firstNumber = ""
                            operation = ""
                            clearDisplay = true
                        }
                    },
                    modifier = Modifier.weight(1f).height(70.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("=", fontSize = 20.sp)
                }
            }
        }
    }
}

