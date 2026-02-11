package com.example.businesscard.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import com.example.businesscard.R
import com.example.businesscard.ui.theme.IconTint
import com.example.businesscard.ui.theme.TextPrimary
import com.example.businesscard.util.toSp

@Composable
fun ContactRow(
    icon: ImageVector,
    iconDescription: String,
    text: String
) {
    val iconSize = dimensionResource(R.dimen.contact_icon_size)
    val iconSpacing = dimensionResource(R.dimen.contact_icon_spacing)
    val contactTextSize = dimensionResource(R.dimen.text_contact).value.toSp()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = dimensionResource(R.dimen.spacing_medium)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = iconDescription,
            modifier = Modifier.size(iconSize),
            tint = IconTint
        )
        Spacer(modifier = Modifier.width(iconSpacing))
        Text(
            text = text,
            fontSize = contactTextSize,
            color = TextPrimary
        )
    }
}
