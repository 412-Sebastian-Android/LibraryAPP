package com.pjasoft.libraryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.pjasoft.libraryapp.models.books
import com.pjasoft.libraryapp.ui.theme.LibraryAppTheme

@Composable
fun BookDetailScreen(
    innerPadding: PaddingValues,
    bookId : Int
){
    val book = books.firstOrNull { b -> b.id == bookId }
    val greenColor = Color(0xFF6B7D6A) // Color verde de la imagen

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White) // Fondo de la parte de abajo en blanco
    ) {
        if (book != null) {
            // PARTE SUPERIOR (Área verde con imagen y textos)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp) // Ajustamos la altura de la sección verde
                    .clip(RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp))
                    .background(greenColor)
                    .padding(top = innerPadding.calculateTopPadding() + 20.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Imagen del Libro (dentro de lo rojo)
                    AsyncImage(
                        model = book.image,
                        contentDescription = book.title,
                        modifier = Modifier
                            .size(180.dp, 280.dp)
                            .shadow(20.dp, RoundedCornerShape(15.dp))
                            .clip(RoundedCornerShape(15.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Título (dentro de lo rojo)
                    Text(
                        text = book.title,
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Autor (dentro de lo rojo)
                    Text(
                        text = book.author,
                        color = Color.LightGray,
                        fontSize = 16.sp
                    )
                }
            }

            // PARTE INFERIOR (En blanco por ahora)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color.White)
            )
        } else {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Libro no encontrado")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BookDetailScreenPreview(){
    LibraryAppTheme {
        BookDetailScreen(
            innerPadding = PaddingValues(0.dp),
            bookId = 1
        )
    }
}