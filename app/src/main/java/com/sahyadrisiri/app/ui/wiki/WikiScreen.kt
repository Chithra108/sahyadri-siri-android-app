package com.sahyadrisiri.app.ui.wiki

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sahyadrisiri.app.data.model.WikiArticle
import com.sahyadrisiri.app.data.model.WikiIcon
import com.sahyadrisiri.app.ui.theme.*

private val WIKI_ARTICLES = listOf(
    WikiArticle(
        title = "The Silent Giants",
        description = "The Sahyadri range acts as the water tower of South India, feeding major rivers like Krishna and Godavari. Its dense forests capture monsoon moisture and release it slowly, sustaining perennial streams.",
        category = "Ecology",
        iconType = WikiIcon.MOUNTAIN
    ),
    WikiArticle(
        title = "Sacred Springs",
        description = "Ancient cultures protected 'Devrai' (Sacred Groves) which serve as natural catchments for perennial springs. These groves maintain soil moisture and prevent rapid runoff that leads to erosion.",
        category = "Culture",
        iconType = WikiIcon.DROPLET
    ),
    WikiArticle(
        title = "Biological Shield",
        description = "Native vegetation filters silt and pollutants before they reach downstream drinking water taps. Removing even a small riparian buffer can dramatically increase turbidity and contamination.",
        category = "Science",
        iconType = WikiIcon.SHIELD
    ),
    WikiArticle(
        title = "Community Stewardship",
        description = "Local communities have traditionally managed water sources through 'gram panchayat' rules. Reviving this governance model combined with real-time data can protect millions of people.",
        category = "Governance",
        iconType = WikiIcon.LEAF
    ),
    WikiArticle(
        title = "Water-Borne Disease Prevention",
        description = "Polluted water is the leading cause of preventable disease in rural Maharashtra and Karnataka. Early detection of turbidity spikes — even 24 hours ahead — can prevent 80% of outbreak cases.",
        category = "Health",
        iconType = WikiIcon.SHIELD
    ),
    WikiArticle(
        title = "Monsoon Moisture Capture",
        description = "A single patch of pristine Sahyadri forest can capture enough moisture from monsoon clouds to keep a local spring running for 8 months of the dry season — a remarkable natural water storage.",
        category = "Climate",
        iconType = WikiIcon.MOUNTAIN
    )
)

@Composable
fun WikiScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SiriBlue50),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            WikiHeader()
        }

        // Did you know? feature card
        item {
            DidYouKnowCard()
        }

        // Article cards
        items(WIKI_ARTICLES) { article ->
            WikiArticleCard(article = article)
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun WikiHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Emerald100),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Eco, contentDescription = null, tint = Emerald600, modifier = Modifier.size(26.dp))
        }
        Column {
            Text(
                "Sahyadri Wiki",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 26.sp,
                color = SiriBlue900,
                fontStyle = FontStyle.Italic
            )
            Text(
                "ECOSYSTEM KNOWLEDGE",
                fontSize = 10.sp,
                color = Emerald600,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.5.sp
            )
        }
    }
}

@Composable
private fun DidYouKnowCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(SiriBlue700, SiriBlue900)
                )
            )
            .padding(24.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Default.Lightbulb, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(20.dp))
                Text("Did you know?", fontWeight = FontWeight.ExtraBold, color = Color.White, fontSize = 18.sp, fontStyle = FontStyle.Italic)
            }
            Text(
                "A single patch of pristine Sahyadri forest can capture enough moisture from monsoon clouds to keep a local spring running for 8 months of the dry season.",
                color = SiriBlue200,
                fontSize = 14.sp,
                lineHeight = 21.sp
            )
            Box(
                modifier = Modifier
                    .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Text("💧  Citizen science saves rivers", fontSize = 13.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun WikiArticleCard(article: WikiArticle) {
    val (iconBg, iconTint, categoryColor) = when (article.iconType) {
        WikiIcon.MOUNTAIN -> Triple(SiriBlue50, SiriBlue600, SiriBlue500)
        WikiIcon.DROPLET  -> Triple(Emerald50, Emerald600, Emerald600)
        WikiIcon.SHIELD   -> Triple(Amber50, Amber600, Amber600)
        WikiIcon.LEAF     -> Triple(Emerald50, Emerald600, Emerald600)
    }
    val icon: ImageVector = when (article.iconType) {
        WikiIcon.MOUNTAIN -> Icons.Default.Landscape
        WikiIcon.DROPLET  -> Icons.Default.WaterDrop
        WikiIcon.SHIELD   -> Icons.Default.Shield
        WikiIcon.LEAF     -> Icons.Default.Eco
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(iconBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(24.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text(article.title, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = SiriBlue900)
                    Box(
                        modifier = Modifier
                            .background(categoryColor.copy(alpha = 0.12f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(article.category, fontSize = 10.sp, color = categoryColor, fontWeight = FontWeight.ExtraBold, letterSpacing = 0.5.sp)
                    }
                }
            }
            Text(
                article.description,
                fontSize = 14.sp,
                color = SiriBlue700,
                lineHeight = 21.sp
            )
        }
    }
}
