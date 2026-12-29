package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.IdentityRepository
import com.example.data.IdentityTab
import com.example.ui.IdentityViewModel
import com.example.ui.components.BrandMonogramMark
import com.example.ui.components.copyToClipboard
import com.example.ui.components.openExternalUrl
import com.example.ui.components.shareIdentityCard
import com.example.ui.screens.ConnectScreen
import com.example.ui.screens.FocusScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ResearchScreen
import com.example.ui.screens.SeoKitScreen
import com.example.ui.theme.AccentViolet
import com.example.ui.theme.DeepPurpleContainer
import com.example.ui.theme.DeepVoidSurface
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.HarshSanamTheme
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SecondaryText
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HarshSanamTheme {
                HarshSanamApp()
            }
        }
    }
}

private data class NavDestination(
    val tab: IdentityTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

private val destinations = listOf(
    NavDestination(IdentityTab.HOME, R.string.nav_home, Icons.Filled.Person, Icons.Outlined.Person),
    NavDestination(IdentityTab.FOCUS, R.string.nav_focus, Icons.Filled.GridView, Icons.Outlined.GridView),
    NavDestination(IdentityTab.RESEARCH, R.string.nav_work, Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    NavDestination(IdentityTab.SEO, R.string.nav_seo, Icons.Filled.Code, Icons.Outlined.Code),
    NavDestination(IdentityTab.CONNECT, R.string.nav_contact, Icons.Filled.Public, Icons.Outlined.Public),
)

@Composable
private fun HarshSanamApp(
    viewModel: IdentityViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val onOpenUrl: (String) -> Unit = { url ->
        openExternalUrl(context, url)
    }
    val onCopyText: (String, String) -> Unit = { label, text ->
        copyToClipboard(context, label, text)
        scope.launch {
            snackbarHostState.showSnackbar("Copied $label")
        }
    }
    val onShareIdentity: () -> Unit = {
        shareIdentityCard(context)
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBackground),
    ) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = ObsidianBackground,
            contentColor = PureWhite,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = DeepPurpleContainer,
                        contentColor = PureWhite,
                    )
                }
            },
            topBar = {
                EditorialTopBar(
                    onBrandClick = { viewModel.selectTab(IdentityTab.HOME) },
                    onShareClick = onShareIdentity,
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    EditorialBottomBar(
                        selectedTab = uiState.selectedTab,
                        onSelectTab = viewModel::selectTab,
                    )
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useNavigationRail) {
                    EditorialNavigationRail(
                        selectedTab = uiState.selectedTab,
                        onSelectTab = viewModel::selectTab,
                    )
                    VerticalDivider(color = HairlineBorder, thickness = 1.dp)
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    when (uiState.selectedTab) {
                        IdentityTab.HOME -> HomeScreen(
                            onExploreWork = { viewModel.selectTab(IdentityTab.RESEARCH) },
                            onExploreFocus = { viewModel.selectTab(IdentityTab.FOCUS) },
                            onOpenSeoKit = { viewModel.selectTab(IdentityTab.SEO) },
                            onOpenArticle = { article ->
                                viewModel.selectTab(IdentityTab.RESEARCH)
                                viewModel.openArticle(article)
                            },
                            onOpenUrl = onOpenUrl,
                        )

                        IdentityTab.FOCUS -> FocusScreen(
                            expandedDomainIndex = uiState.expandedDomainIndex,
                            onToggleDomain = viewModel::toggleDomain,
                            onOpenUrl = onOpenUrl,
                        )

                        IdentityTab.RESEARCH -> ResearchScreen(
                            selectedFormat = uiState.selectedFormatFilter,
                            selectedArticle = uiState.selectedArticle,
                            onSelectFormat = viewModel::selectFormatFilter,
                            onOpenArticle = viewModel::openArticle,
                            onCloseArticle = viewModel::closeArticle,
                            onOpenUrl = onOpenUrl,
                        )

                        IdentityTab.SEO -> SeoKitScreen(
                            selectedArtifactId = uiState.selectedSeoArtifactId,
                            onSelectArtifact = viewModel::selectSeoArtifact,
                            onCopyCode = onCopyText,
                            onOpenUrl = onOpenUrl,
                        )

                        IdentityTab.CONNECT -> ConnectScreen(
                            onOpenUrl = onOpenUrl,
                            onCopyText = onCopyText,
                            onShareIdentity = onShareIdentity,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EditorialTopBar(
    onBrandClick: () -> Unit,
    onShareClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ObsidianBackground)
            .windowInsetsPadding(WindowInsets(0, 0, 0, 0)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.testTag("top_brand_header"),
            ) {
                IconButton(
                    onClick = onBrandClick,
                    modifier = Modifier.testTag("brand_logo_button"),
                ) {
                    BrandMonogramMark(size = 30.dp)
                }
                Spacer(modifier = Modifier.width(2.dp))
                Column {
                    Text(
                        text = IdentityRepository.WORDMARK,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.0.sp,
                        ),
                        color = PureWhite,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = "CYBERSECURITY & INTELLIGENCE",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 9.sp,
                            letterSpacing = 1.4.sp,
                        ),
                        color = AccentViolet,
                        maxLines = 1,
                    )
                }
            }

            IconButton(
                onClick = onShareClick,
                modifier = Modifier.testTag("top_share_button"),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Share,
                    contentDescription = stringResource(R.string.action_share_identity),
                    tint = PureWhite,
                    modifier = Modifier.size(21.dp),
                )
            }
        }
        HorizontalDivider(color = HairlineBorder, thickness = 1.dp)
    }
}

@Composable
private fun EditorialBottomBar(
    selectedTab: IdentityTab,
    onSelectTab: (IdentityTab) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        HorizontalDivider(color = HairlineBorder, thickness = 1.dp)
        NavigationBar(
            containerColor = DeepVoidSurface,
            contentColor = PureWhite,
            tonalElevation = 0.dp,
        ) {
            destinations.forEach { destination ->
                val isSelected = destination.tab == selectedTab
                NavigationBarItem(
                    selected = isSelected,
                    onClick = { onSelectTab(destination.tab) },
                    icon = {
                        Icon(
                            imageVector = if (isSelected) destination.selectedIcon else destination.unselectedIcon,
                            contentDescription = stringResource(destination.labelRes),
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(destination.labelRes),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                letterSpacing = 0.4.sp,
                            ),
                            maxLines = 1,
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = AccentViolet,
                        selectedTextColor = PureWhite,
                        unselectedIconColor = SecondaryText,
                        unselectedTextColor = SecondaryText,
                        indicatorColor = DeepPurpleContainer,
                    ),
                    modifier = Modifier.testTag("nav_${destination.tab.route}"),
                )
            }
        }
    }
}

@Composable
private fun EditorialNavigationRail(
    selectedTab: IdentityTab,
    onSelectTab: (IdentityTab) -> Unit,
) {
    NavigationRail(
        containerColor = DeepVoidSurface,
        contentColor = PureWhite,
    ) {
        Spacer(modifier = Modifier.padding(top = 8.dp))
        destinations.forEach { destination ->
            val isSelected = destination.tab == selectedTab
            NavigationRailItem(
                selected = isSelected,
                onClick = { onSelectTab(destination.tab) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) destination.selectedIcon else destination.unselectedIcon,
                        contentDescription = stringResource(destination.labelRes),
                    )
                },
                label = {
                    Text(
                        text = stringResource(destination.labelRes),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        maxLines = 1,
                    )
                },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = AccentViolet,
                    selectedTextColor = PureWhite,
                    unselectedIconColor = SecondaryText,
                    unselectedTextColor = SecondaryText,
                    indicatorColor = DeepPurpleContainer,
                ),
                modifier = Modifier.testTag("rail_${destination.tab.route}"),
            )
        }
    }
}
