package com.shoyoomc.aflecklauncher.ui.screens.main

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.Brush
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shoyoomc.aflecklauncher.R
import com.shoyoomc.aflecklauncher.game.account.Account
import com.shoyoomc.aflecklauncher.game.account.AccountType
import com.shoyoomc.aflecklauncher.game.account.getAccountTypeName
import com.shoyoomc.aflecklauncher.game.account.isSkinChangeAllowed
import com.shoyoomc.aflecklauncher.ui.screens.content.elements.PlayerFace

/** Cartão de conta próprio do Afleck (substitui a linha de lista do ZL2). */
@Composable
internal fun AfAccountCard(
    modifier: Modifier = Modifier,
    account: Account,
    selected: Boolean,
    onSelect: () -> Unit,
    onWardrobe: () -> Unit,
    onRefresh: () -> Unit,
    onCopy: () -> Unit,
    onDelete: () -> Unit,
) {
    val shape = RoundedCornerShape(26.dp)
    Column(
        modifier = modifier
            .afHudCard(selected, rail = false)
            .clickable(enabled = !selected, onClick = onSelect)
            .padding(horizontal = 12.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(contentAlignment = Alignment.TopEnd, modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                PlayerFace(account = account, avatarSize = 60.dp)
            }
            if (selected) {
                Text(
                    "ATIVA", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(AfAccent.copy(alpha = 0.85f))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(
            account.username, color = AfText, fontSize = 15.sp, fontWeight = FontWeight.Bold,
            maxLines = 1, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(4.dp))
        Text(
            getAccountTypeName(account), color = AfAccent, fontSize = 10.sp,
            fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.12f))
                .padding(horizontal = 10.dp, vertical = 2.dp)
        )
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AfAccIcon(R.drawable.ic_checkroom, account.isSkinChangeAllowed(), onWardrobe)
            AfAccIcon(R.drawable.ic_refresh, account.accountType != AccountType.LOCAL.tag, onRefresh)
            AfAccIcon(R.drawable.ic_copy_all_outlined, true, onCopy)
            AfAccIcon(R.drawable.ic_delete_outlined, true, onDelete)
        }
    }
}

@Composable
private fun AfAccIcon(icon: Int, enabled: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(34.dp)
            .alpha(if (enabled) 1f else 0.35f)
            .clip(CircleShape)
            .background(Brush.verticalGradient(listOf(AfAccent2, AfAccent)))
            .border(1.dp, Color.White.copy(alpha = 0.5f), CircleShape)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(painterResource(icon), null, tint = Color(0xFF1A0E08), modifier = Modifier.size(18.dp))
    }
}
