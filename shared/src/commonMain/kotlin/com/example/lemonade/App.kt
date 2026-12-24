package com.example.lemonade

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import lemonade.shared.generated.resources.Res
import lemonade.shared.generated.resources.app_name
import lemonade.shared.generated.resources.empty_glass_content_description
import lemonade.shared.generated.resources.glass_of_lemonade_content_description
import lemonade.shared.generated.resources.lemon_content_description
import lemonade.shared.generated.resources.lemon_drink
import lemonade.shared.generated.resources.lemon_empty_glass
import lemonade.shared.generated.resources.lemon_restart
import lemonade.shared.generated.resources.lemon_select
import lemonade.shared.generated.resources.lemon_squeeze
import lemonade.shared.generated.resources.lemon_tree
import lemonade.shared.generated.resources.lemon_tree_content_description
import org.jetbrains.compose.resources.stringResource
import kotlin.random.Random

@Composable
@Preview
fun LemonadeApp() {
    var currentStep by remember {mutableStateOf(1)}
    var squeezeCount by remember {mutableStateOf(0)}

    MaterialTheme {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = stringResource(Res.string.app_name),
                            fontWeight = FontWeight.Bold,
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFF9E44C)
                    )
                )
            }
        ) { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                color = MaterialTheme.colorScheme.background
            ) {
                when (currentStep) {
                    1 -> LemonStageScreen(
                        textLabelRes = Res.string.lemon_select,
                        drawableRes = Res.drawable.lemon_tree,
                        contentDescriptionRes = Res.string.lemon_tree_content_description,
                        onImageClick = {
                            currentStep = 2
                            squeezeCount = Random.nextInt(2, 5)
                        }
                    )

                    2 -> LemonStageScreen(
                        textLabelRes = Res.string.lemon_squeeze,
                        drawableRes = Res.drawable.lemon_squeeze,
                        contentDescriptionRes = Res.string.lemon_content_description,
                        onImageClick = {
                            squeezeCount--
                            if (squeezeCount <= 0) {
                                currentStep = 3
                            }
                        }
                    )

                    3 -> LemonStageScreen(
                        textLabelRes = Res.string.lemon_drink,
                        drawableRes = Res.drawable.lemon_drink,
                        contentDescriptionRes = Res.string.glass_of_lemonade_content_description,
                        onImageClick = {
                            currentStep = 4
                        }
                    )
                    else -> LemonStageScreen(
                        textLabelRes = Res.string.lemon_empty_glass,
                        drawableRes = Res.drawable.lemon_restart,
                        contentDescriptionRes = Res.string.empty_glass_content_description,
                        onImageClick = {
                            currentStep = 1
                        }
                    )
                }
            }
        }
    }
}
