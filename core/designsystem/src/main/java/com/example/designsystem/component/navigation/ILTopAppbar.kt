package com.example.designsystem.component.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.R
import com.example.designsystem.theme.ImageLibraryTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ILTopAppbar(
    titleRes: Int = R.string.header_title,
) {
    TopAppBar(
        // title = { Text(stringResource(R.string.header_title)) },
        title = { Text(stringResource(titleRes)) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface
        ),
        actions = {
            // 검색 버튼 예시 (아이콘 리소스 필요)
            // IconButton(onClick = onSearchClick) { Icon(...) }
        }
    )
}

@Preview
@Composable
fun ILTopAppbarPreview() {
    ImageLibraryTheme {
        ILTopAppbar()
    }
}