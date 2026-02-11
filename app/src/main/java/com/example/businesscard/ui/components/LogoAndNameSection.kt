package com.example.businesscard.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.businesscard.R
import com.example.businesscard.ui.theme.LogoBackground
import com.example.businesscard.ui.theme.TextPrimary
import com.example.businesscard.ui.theme.TextSecondary
import com.example.businesscard.util.toSp

@Composable
fun LogoAndNameSection() {
    val logoSize = dimensionResource(R.dimen.logo_size)
    val logoPadding = dimensionResource(R.dimen.logo_padding)
    val nameTextSize = dimensionResource(R.dimen.text_name).value.toSp()
    val titleTextSize = dimensionResource(R.dimen.text_title).value.toSp()
    val groupTextSize = dimensionResource(R.dimen.text_group).value.toSp()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(logoSize)
                .background(LogoBackground),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.android_logo),
                contentDescription = stringResource(R.string.logo_description),
                modifier = Modifier
                    .size(logoSize - logoPadding * 2)
                    .padding(logoPadding),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_medium)))

        Text(
            text = stringResource(R.string.full_name),
            fontSize = nameTextSize,
            fontWeight = FontWeight.Light,
            color = TextPrimary,
            textAlign = TextAlign.Center,
            lineHeight = nameTextSize * 1.2f
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

        Text(
            text = stringResource(R.string.title),
            fontSize = titleTextSize,
            fontWeight = FontWeight.Bold,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

        Text(
            text = stringResource(R.string.group_info),
            fontSize = groupTextSize,
            fontWeight = FontWeight.Medium,
            color = TextSecondary
        )
    }
}
