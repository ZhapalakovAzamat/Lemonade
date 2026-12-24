package com.example.lemonade

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import lemonade.shared.generated.resources.Res
import lemonade.shared.generated.resources.lemon_select
import lemonade.shared.generated.resources.lemon_tree
import lemonade.shared.generated.resources.lemon_tree_content_description
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable

fun LemonStageScreen(
    textLabelRes: StringResource,
    drawableRes: DrawableResource,
    contentDescriptionRes: StringResource,
    onImageClick: () -> Unit,
    modifier: Modifier = Modifier
 ) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xFFC3ECD2))
                .clickable(onClick = onImageClick)
                .padding(24.dp)
        ) {
            Image(
                painter = painterResource(drawableRes),
                contentDescription = stringResource(contentDescriptionRes),
                modifier = Modifier.size(160.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(textLabelRes),
            fontSize = 18.sp
        )
    }
}

@Preview
@Composable
fun LSSPreview() {
    LemonStageScreen(
        textLabelRes = Res.string.lemon_select,
        drawableRes = Res.drawable.lemon_tree,
        contentDescriptionRes = Res.string.lemon_tree_content_description,
        onImageClick = {},
    )
}