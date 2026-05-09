package com.practicum.playlistmaker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlistmaker.ui.theme.PlaylistMakerTheme

class SettingsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var darkThemeEnabled by remember { mutableStateOf(false) }

            PlaylistMakerTheme(darkTheme = darkThemeEnabled) {
                SettingsScreen(
                    darkThemeEnabled = darkThemeEnabled,
                    onToggleTheme = { darkThemeEnabled = it },
                    onBackClick = { finish() }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    darkThemeEnabled: Boolean,
    onToggleTheme: (Boolean) -> Unit,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    val backgroundColor = if (darkThemeEnabled) Color(0xFF1A1B22) else Color.White
    val textColor = if (darkThemeEnabled) Color.White else Color(0xFF1C1B1F)
    val iconTint = if (darkThemeEnabled) Color.White else Color(0xFF1C1B1F)
    val dividerColor = if (darkThemeEnabled) Color(0xFF404040) else Color(0xFFE6E6E6)

    val shareText = stringResource(R.string.share_text)
    val email = stringResource(R.string.email)
    val emailSubject = stringResource(R.string.email_subject)
    val emailBody = stringResource(R.string.email_body)
    val offerUrl = stringResource(R.string.offer_url)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        // Верхняя панель
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.settings_title),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium,
                    color = textColor
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Назад",
                        tint = textColor
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = backgroundColor
            )
        )

        // Тёмная тема
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.dark_theme),
                fontSize = 16.sp,
                color = textColor,
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = darkThemeEnabled,
                onCheckedChange = { onToggleTheme(it) },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Color(0xFF3772E7),
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color(0xFFAEAFB4)
                )
            )
        }

        HorizontalDivider(color = dividerColor, thickness = 0.5.dp)

        // Поделиться приложением
        SettingsItem(
            text = stringResource(R.string.share_app),
            textColor = textColor,
            iconTint = iconTint,
            onClick = {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }
                context.startActivity(Intent.createChooser(intent, null))
            }
        )

        HorizontalDivider(color = dividerColor, thickness = 0.5.dp)

        // Написать разработчикам
        SettingsItem(
            text = stringResource(R.string.support),
            textColor = textColor,
            iconTint = iconTint,
            onClick = {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:")
                    putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
                    putExtra(Intent.EXTRA_SUBJECT, emailSubject)
                    putExtra(Intent.EXTRA_TEXT, emailBody)
                }
                context.startActivity(intent)
            }
        )

        HorizontalDivider(color = dividerColor, thickness = 0.5.dp)

        // Пользовательское соглашение
        SettingsItem(
            text = stringResource(R.string.agreement),
            textColor = textColor,
            iconTint = iconTint,
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(offerUrl))
                context.startActivity(intent)
            }
        )

        HorizontalDivider(color = dividerColor, thickness = 0.5.dp)
    }
}

@Composable
fun SettingsItem(
    text: String,
    textColor: Color,
    iconTint: Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            color = textColor,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = ImageVector.vectorResource(id = R.drawable.ic_arrow_forward),
            contentDescription = null,
            tint = iconTint
        )
    }
}