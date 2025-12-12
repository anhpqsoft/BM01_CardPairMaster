package com.bimo.cardpairmaster.screens.category

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.bimo.cardpairmaster.MainViewModel
import com.bimo.cardpairmaster.R
import com.bimo.cardpairmaster.ui.theme.AppTypography
import com.bimo.cardpairmaster.widgets.ShadowText
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent

@Composable
fun CategoryScreen(
    firebaseAnalytics: FirebaseAnalytics,
    onNavListener: () -> Unit,
    mainViewModel: MainViewModel,
) {
    Box(
        modifier = Modifier
            .fillMaxSize(),
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_vertical),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .blur(radius = 10.dp),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(150.dp))
            ShadowText(
                title = "Select\na Category",
                color = Color.White,
                shadowColor = Color.Black,
                style = AppTypography.bodyLarge.copy(fontSize = 40.sp),
            )
            Spacer(modifier = Modifier.height(30.dp))
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                items(mainViewModel.categories.size) { index ->
                    val item = mainViewModel.categories[index]
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .height(60.dp),
                    ) {
                        if (item.bgUrl.isNullOrEmpty())
                            Image(
                                painter = painterResource(id = R.drawable.card_default),
                                contentDescription = "Card Back",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.blur(radius = 3.dp),
                            )
                        else
                            AsyncImage(
                                model = item.bgUrl,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.blur(radius = 3.dp)
                            )

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT) {
                                        param(FirebaseAnalytics.Param.ITEM_ID, "category_${item.label}")
                                        param(FirebaseAnalytics.Param.ITEM_NAME, item.titles[0])
                                        param(FirebaseAnalytics.Param.CONTENT_TYPE, "category")
                                    }
                                    mainViewModel.category = item.label
                                    onNavListener.invoke()
                                },
                            colors = CardDefaults.cardColors(
                                containerColor = Color.Transparent
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .background(color = Color.Transparent)
                                    .padding(horizontal = 16.dp, vertical = 5.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(
                                    model = item.imageUrl,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .border(
                                            width = 1.dp,
                                            color = Color.LightGray,
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                )
                                Spacer(Modifier.width(20.dp))
                                ShadowText(
                                    offset = 1.5,
                                    title = item.titles[0],
                                    style = AppTypography.bodyLarge.copy(fontSize = 24.sp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}