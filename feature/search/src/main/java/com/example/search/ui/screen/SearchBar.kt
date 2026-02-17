package com.example.search.ui.screen

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.icons.ILIcons
import com.example.designsystem.theme.ColorTransparent
import com.example.designsystem.theme.ILTheme
import com.example.search.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        placeholder = { Text(stringResource(R.string.feature_search_placeholder_message)) },
        leadingIcon = { Icon(ILIcons.SearchMenu, contentDescription = null) },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(ILIcons.Close, contentDescription = "Clear")
                }
            }
        },
        singleLine = true,
        shape = MaterialTheme.shapes.extraLarge,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = ColorTransparent,
            unfocusedIndicatorColor = ColorTransparent,
        ),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearch() })
    )
}

@Preview
@Composable
fun SearchBarPreviewEmpty() {
    val query = ""

    ILTheme {
        SearchBar(
            query = query,
            onQueryChange = {},
            onSearch = {},
        )
    }
}

@Preview
@Composable
fun SearchBarPreview() {
    val query = "dd"

    ILTheme {
        SearchBar(
            query = query,
            onQueryChange = {},
            onSearch = {},
        )
    }
}