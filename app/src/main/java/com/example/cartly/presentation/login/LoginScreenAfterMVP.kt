package com.example.cartly.presentation.login

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cartly.R

//class LoginScreenAfterMVP {
//
//    @Composable
//    fun Synchronization() {
//        // Live Sync Card
//        Surface(
//            modifier = Modifier.fillMaxWidth(),
//            shape = RoundedCornerShape(20.dp),
//            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
//            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
//        ) {
//            Column(
//                modifier = Modifier.padding(14.dp),
//                verticalArrangement = Arrangement.spacedBy(12.dp)
//            ) {
//                Row(
//                    modifier = Modifier.fillMaxWidth(),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.Refresh,
//                        contentDescription = null,
//                        tint = MaterialTheme.colorScheme.primary,
//                        modifier = Modifier.size(18.dp)
//                    )
//                    Spacer(modifier = Modifier.width(6.dp))
//                    Text(
//                        text = "SYNCHRONIZACJA NA ŻYWO",
//                        style = MaterialTheme.typography.labelLarge,
//                        fontWeight = FontWeight.Bold,
//                        color = MaterialTheme.colorScheme.primary,
//                        fontSize = 13.sp
//                    )
//                    Spacer(modifier = Modifier.weight(1f))
//                    Surface(
//                        shape = CircleShape,
//                        color = MaterialTheme.colorScheme.surfaceVariant
//                    ) {
//                        Text(
//                            text = "Przed chwilą",
//                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
//                            style = MaterialTheme.typography.labelSmall,
//                            color = MaterialTheme.colorScheme.onSurfaceVariant,
//                            fontWeight = FontWeight.Medium
//                        )
//                    }
//                }
//
//                Surface(
//                    modifier = Modifier.fillMaxWidth(),
//                    shape = RoundedCornerShape(12.dp),
//                    color = MaterialTheme.colorScheme.surface
//                ) {
//                    Row(
//                        modifier = Modifier.padding(12.dp),
//                        verticalAlignment = Alignment.CenterVertically
//                    ) {
//                        Box(
//                            modifier = Modifier
//                                .size(36.dp)
//                                .clip(CircleShape)
//                                .background(MaterialTheme.colorScheme.primary),
//                            contentAlignment = Alignment.Center
//                        ) {
//                            Text(
//                                text = "M",
//                                color = MaterialTheme.colorScheme.onPrimary,
//                                fontWeight = FontWeight.Bold,
//                                style = MaterialTheme.typography.titleMedium
//                            )
//                        }
//                        Spacer(modifier = Modifier.width(12.dp))
//                        Column(modifier = Modifier.weight(1f)) {
//                            Text(
//                                text = "Mleko Owsiane Barista",
//                                style = MaterialTheme.typography.bodyMedium,
//                                fontWeight = FontWeight.Bold,
//                                color = MaterialTheme.colorScheme.onSurface
//                            )
//                            Text(
//                                text = "Dodano do Nabiał",
//                                style = MaterialTheme.typography.bodySmall,
//                                color = MaterialTheme.colorScheme.onSurfaceVariant
//                            )
//                        }
//                        Surface(
//                            shape = CircleShape,
//                            color = MaterialTheme.colorScheme.primaryContainer
//                        ) {
//                            Text(
//                                text = "2 szt.",
//                                modifier = Modifier.padding(
//                                    horizontal = 10.dp,
//                                    vertical = 4.dp
//                                ),
//                                style = MaterialTheme.typography.labelMedium,
//                                color = MaterialTheme.colorScheme.onPrimaryContainer,
//                                fontWeight = FontWeight.SemiBold
//                            )
//                        }
//                    }
//                }
//            }
//        }
//    }
//
//    @Composable
//    fun OneTapGoogle(
//        onGoogleContinueClick: () -> Unit = {},
//        onChangeGoogleAccountClick: () -> Unit = {},
//    ) {
//        // Google 1-Tap Login Card
//        Surface(
//            modifier = Modifier.fillMaxWidth(),
//            shape = RoundedCornerShape(20.dp),
//            color = MaterialTheme.colorScheme.surface,
//            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
//        ) {
//            Column(
//                modifier = Modifier.padding(16.dp),
//                verticalArrangement = Arrangement.spacedBy(14.dp)
//            ) {
//                Row(
//                    modifier = Modifier.fillMaxWidth(),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Icon(
//                        painter = painterResource(id = R.drawable.google_icon),
//                        contentDescription = "Google Logo",
//                        tint = Color.Unspecified,
//                        modifier = Modifier.size(22.dp)
//                    )
//                    Spacer(modifier = Modifier.width(10.dp))
//                    Text(
//                        text = "Logowanie 1–Tap Google",
//                        style = MaterialTheme.typography.titleMedium,
//                        fontWeight = FontWeight.Bold,
//                        color = MaterialTheme.colorScheme.onSurface
//                    )
//                    Spacer(modifier = Modifier.weight(1f))
//                    Surface(
//                        shape = CircleShape,
//                        color = MaterialTheme.colorScheme.primaryContainer
//                    ) {
//                        Text(
//                            text = "Gotowe",
//                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
//                            style = MaterialTheme.typography.labelSmall,
//                            color = MaterialTheme.colorScheme.onPrimaryContainer,
//                            fontWeight = FontWeight.Bold
//                        )
//                    }
//                }
//
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .clip(RoundedCornerShape(12.dp))
//                        .background(MaterialTheme.colorScheme.surfaceVariant)
//                        .padding(horizontal = 14.dp, vertical = 10.dp)
//                ) {
//                    Row(
//                        modifier = Modifier.fillMaxWidth(),
//                        verticalAlignment = Alignment.CenterVertically
//                    ) {
//                        Column(modifier = Modifier.weight(1f)) {
//                            Text(
//                                text = "Maya Lin",
//                                style = MaterialTheme.typography.bodyMedium,
//                                fontWeight = FontWeight.Bold,
//                                color = MaterialTheme.colorScheme.onSurface
//                            )
//                            Text(
//                                text = "maya.lin@",
//                                style = MaterialTheme.typography.bodySmall,
//                                color = MaterialTheme.colorScheme.onSurfaceVariant
//                            )
//                        }
//                        Text(
//                            text = "Zmień",
//                            style = MaterialTheme.typography.bodyMedium,
//                            color = MaterialTheme.colorScheme.primary,
//                            fontWeight = FontWeight.SemiBold,
//                            modifier = Modifier.clickable { onChangeGoogleAccountClick() }
//                        )
//                    }
//                }
//
//                Button(
//                    onClick = onGoogleContinueClick,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .height(48.dp),
//                    shape = CircleShape,
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = MaterialTheme.colorScheme.primary,
//                        contentColor = MaterialTheme.colorScheme.onPrimary
//                    )
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.Bolt,
//                        contentDescription = null,
//                        tint = MaterialTheme.colorScheme.onPrimary
//                    )
//                    Spacer(modifier = Modifier.width(8.dp))
//                    Text(
//                        text = "Kontynuuj jako Maya",
//                        fontWeight = FontWeight.SemiBold,
//                        color = MaterialTheme.colorScheme.onPrimary,
//                        style = MaterialTheme.typography.bodyLarge
//                    )
//                }
//            }
//        }
//    }
//
//    @Composable
//    fun MagicLink(
//        onMagicLinkClick: () -> Unit
//    ) {
//        Button(
//            onClick = onMagicLinkClick,
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(48.dp),
//            shape = CircleShape,
//            colors = ButtonDefaults.buttonColors(
//                containerColor = MaterialTheme.colorScheme.primaryContainer,
//                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
//            )
//        ) {
//            Icon(
//                imageVector = Icons.Default.AutoAwesome,
//                contentDescription = null,
//                tint = MaterialTheme.colorScheme.onPrimaryContainer,
//                modifier = Modifier.size(18.dp)
//            )
//            Spacer(modifier = Modifier.width(8.dp))
//            Text(
//                text = "Wyślij Magic Link (logowanie bez hasła)",
//                fontWeight = FontWeight.SemiBold,
//                style = MaterialTheme.typography.bodyMedium
//            )
//        }
//    }
//}
