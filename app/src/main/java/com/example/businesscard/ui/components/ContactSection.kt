package com.example.businesscard.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.businesscard.R
import com.example.businesscard.ui.theme.Divider

@Composable
fun ContactSection() {
    val contactWidth = dimensionResource(R.dimen.contact_section_width)

    Column(
        modifier = Modifier.width(contactWidth),
        horizontalAlignment = Alignment.Start
    ) {
        HorizontalDivider(
            color = Divider,
            thickness = dimensionResource(R.dimen.divider_thickness)
        )
        ContactRow(
            icon = Icons.Default.Phone,
            iconDescription = stringResource(R.string.phone_icon_description),
            text = stringResource(R.string.phone_number)
        )
        HorizontalDivider(
            color = Divider,
            thickness = dimensionResource(R.dimen.divider_thickness)
        )
        ContactRow(
            icon = Icons.Default.Share,
            iconDescription = stringResource(R.string.share_icon_description),
            text = stringResource(R.string.social_handle)
        )
        HorizontalDivider(
            color = Divider,
            thickness = dimensionResource(R.dimen.divider_thickness)
        )
        ContactRow(
            icon = Icons.Default.Email,
            iconDescription = stringResource(R.string.email_icon_description),
            text = stringResource(R.string.email_address)
        )
        HorizontalDivider(
            color = Divider,
            thickness = dimensionResource(R.dimen.divider_thickness)
        )
        ContactRow(
            icon = Icons.Default.School,
            iconDescription = stringResource(R.string.group_icon_description),
            text = stringResource(R.string.group_info)
        )
    }
}
