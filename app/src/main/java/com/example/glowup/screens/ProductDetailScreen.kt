package com.example.glowup.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.example.glowup.model.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    product: Product,
    onBack: () -> Unit
) {
    Scaffold(
        containerColor = Color(0xFFFFF5F8),
        topBar = {
            TopAppBar(
                title = { Text("Detalhes do produto") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF7A284E),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            SubcomposeAsyncImage(
                model = product.image,
                contentDescription = product.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .background(
                        Color(0xFFFCE4EC),
                        RoundedCornerShape(20.dp)
                    ),
                contentScale = ContentScale.Fit,
                error = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📦", fontSize = 50.sp)
                    }
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = product.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF7A284E)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    DetailInfo("Categoria", product.category)

                    DetailInfo("Marca", product.brand)

                    DetailInfo(
                        "Preço",
                        product.price?.let { "US$ $it" }
                            ?: "Não informado"
                    )

                    DetailInfo(
                        "Avaliação",
                        product.rating?.let { "$it / 5" }
                            ?: "Não informado"
                    )

                    DetailInfo(
                        "Descrição",
                        product.description
                    )
                }
            }
        }
    }
}

@Composable
fun DetailInfo(label: String, value: String) {
    Text(
        text = label,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        color = Color(0xFF7A284E)
    )

    Spacer(modifier = Modifier.height(4.dp))

    Text(
        text = value,
        fontSize = 15.sp,
        color = Color.DarkGray
    )

    Spacer(modifier = Modifier.height(16.dp))
}