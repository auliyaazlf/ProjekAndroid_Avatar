package com.example.project1androidui.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project1androidui.R

@Composable
fun AvatarScreen(onNavigateToProfile: () -> Unit) {
    // State untuk kontrol bagian wajah
    var showAlis by remember { mutableStateOf(true) }
    var showMata by remember { mutableStateOf(true) }
    var showHidung by remember { mutableStateOf(true) }
    var showMulut by remember { mutableStateOf(true) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            // ================== AVATAR ==================
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                // Avatar pakai BoxWithConstraints
                BoxWithConstraints(
                    modifier = Modifier.size(280.dp), // Avatar canvas
                    contentAlignment = Alignment.TopStart
                ) {
                    val canvasWidth = maxWidth
                    val canvasHeight = maxHeight

                    // Ukuran asli wajah (Figma)
                    val baseWidth = 911f
                    val baseHeight = 1293f

                    fun scaleWidth(w: Float) = canvasWidth * (w / baseWidth)
                    fun scaleHeight(h: Float) = canvasHeight * (h / baseHeight)
                    fun scaleX(x: Float) = canvasWidth * (x / baseWidth)
                    fun scaleY(y: Float) = canvasHeight * (y / baseHeight)

                    // ==== Wajah (basis) ====
                    Image(
                        painter = painterResource(id = R.drawable.wajah),
                        contentDescription = "Wajah",
                        modifier = Modifier
                            .width(canvasWidth)
                            .height(canvasHeight)
                    )

                    // ==== Alis ====
                    if (showAlis) {
                        Image(
                            painter = painterResource(id = R.drawable.alis),
                            contentDescription = "Alis",
                            modifier = Modifier
                                .width(scaleWidth(597f))
                                .height(scaleHeight(59f))
                                .offset(
                                    x = scaleX(170f),
                                    y = scaleY(550f)
                                )
                        )
                    }

                    // ==== Mata ====
                    if (showMata) {
                        Image(
                            painter = painterResource(id = R.drawable.mata),
                            contentDescription = "Mata",
                            modifier = Modifier
                                .width(scaleWidth(511f))
                                .height(scaleHeight(148f))
                                .offset(
                                    x = scaleX(210f),
                                    y = scaleY(620f)
                                )
                        )
                    }

                    // ==== Hidung ====
                    if (showHidung) {
                        Image(
                            painter = painterResource(id = R.drawable.hidung),
                            contentDescription = "Hidung",
                            modifier = Modifier
                                .width(scaleWidth(113f))
                                .height(scaleHeight(79f))
                                .offset(
                                    x = scaleX(410f),
                                    y = scaleY(780f)
                                )
                        )
                    }

                    // ==== Mulut ====
                    if (showMulut) {
                        Image(
                            painter = painterResource(id = R.drawable.mulut),
                            contentDescription = "Mulut",
                            modifier = Modifier
                                .width(scaleWidth(261f))
                                .height(scaleHeight(144f))
                                .offset(
                                    x = scaleX(330f),
                                    y = scaleY(860f)
                                )
                        )
                    }
                }
            }

            // ================== CHECKBOX ==================
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Komponen Wajah", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                CheckboxItem(label = "Alis", checked = showAlis, onCheckedChange = { showAlis = it })
                CheckboxItem(label = "Mata", checked = showMata, onCheckedChange = { showMata = it })
                CheckboxItem(label = "Hidung", checked = showHidung, onCheckedChange = { showHidung = it })
                CheckboxItem(label = "Mulut", checked = showMulut, onCheckedChange = { showMulut = it })

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onNavigateToProfile,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("Simpan & Kembali")
                }
            }
        }
    }
}

@Composable
private fun CheckboxItem(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Spacer(modifier = Modifier.width(8.dp))
        Text(label)
    }
}

@Preview(showBackground = true, widthDp = 700)
@Composable
fun AvatarScreenPreview() {
    AvatarScreen(onNavigateToProfile = {})
}
