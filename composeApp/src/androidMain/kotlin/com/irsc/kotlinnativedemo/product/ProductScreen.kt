package com.irsc.kotlinnativedemo.product

import android.media.Image
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.irsc.kotlinnativedemo.R
import com.irsc.kotlinnativedemo.products.domain.models.ProductModel
import com.irsc.kotlinnativedemo.products.ui.ProductAction
import com.irsc.kotlinnativedemo.products.ui.ProductViewModel
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun ProductScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

//    LaunchedEffect(Unit) {
//        viewModel.onAction(ProductAction.GetProductsList())
//    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
    ) {
        items(state.productsList.size) { index ->
            val product = state.productsList[index]
            ProductItem(product = product)
        }
    }
}

@Composable
fun ProductItem(product: ProductModel, modifier: Modifier = Modifier) {

    val imageUrl = product.thumbnail ?: product.images?.firstOrNull { it.isNotBlank() }

    Row(
        modifier = modifier
            .padding(vertical = 5.dp, horizontal = 5.dp)
    ) {
        Image(
            modifier = Modifier.padding(end = 5.dp).width(80.dp),
            painter = painterResource(id = R.drawable.ic_launcher_background),
            contentDescription = product.title,
        )

        Column {
            Text(text = product.title ?: "")
            Text(text = product.description ?: "")
        }
    }

}
