package com.example.businesscard.ui.screen

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.businesscard.R
import com.example.businesscard.ui.components.ContactSection
import com.example.businesscard.ui.components.LogoAndNameSection
import com.example.businesscard.ui.theme.BackgroundGreen
import com.example.businesscard.ui.theme.BusinessCardTheme

@Composable
fun BusinessCardScreen() {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundGreen
    ) {
        if (isLandscape) {
            LandscapeLayout()
        } else {
            PortraitLayout()
        }
    }
}

@Composable
private fun PortraitLayout() {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(
                horizontal = dimensionResource(R.dimen.spacing_large),
                vertical = dimensionResource(R.dimen.spacing_xlarge)
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))
        LogoAndNameSection()
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_section)))
        ContactSection()
        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun LandscapeLayout() {
    val scrollState = rememberScrollState()

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                horizontal = dimensionResource(R.dimen.spacing_xlarge),
                vertical = dimensionResource(R.dimen.spacing_medium)
            ),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            LogoAndNameSection()
        }
        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacing_xlarge)))
        Column(
            modifier = Modifier
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ContactSection()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun BusinessCardPreview() {
    BusinessCardTheme {
        BusinessCardScreen()
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=891dp,height=411dp,orientation=landscape"
)
@Composable
private fun BusinessCardLandscapePreview() {
    BusinessCardTheme {
        BusinessCardScreen()
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=800dp,height=1280dp"
)
@Composable
private fun BusinessCardTabletPreview() {
    BusinessCardTheme {
        BusinessCardScreen()
    }
}
