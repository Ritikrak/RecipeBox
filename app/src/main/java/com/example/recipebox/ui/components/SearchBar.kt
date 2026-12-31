package com.example.recipebox.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recipebox.ui.theme.RecipeAccent
import com.example.recipebox.ui.theme.RecipeBoxTheme
import com.example.recipebox.ui.theme.RecipeInk
import com.example.recipebox.ui.theme.RecipeMutedInk

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search desserts",
    onSearch: ((String) -> Unit)? = null,
) {
    val focusManager = LocalFocusManager.current

    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier
            .widthIn(max = 488.dp)
            .fillMaxWidth(),
        singleLine = true,
        shape = MaterialTheme.shapes.large,
        textStyle = MaterialTheme.typography.bodyLarge.copy(color = RecipeInk),
        placeholder = {
            Text(
                text = placeholder,
                color = RecipeMutedInk,
                style = MaterialTheme.typography.bodyLarge,
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = null,
            )
        },
        trailingIcon = if (query.isNotEmpty()) {
            {
                IconButton(
                    onClick = { onQueryChange("") },
                    modifier = Modifier.padding(end = 2.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Clear search",
                    )
                }
            }
        } else {
            null
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(
            onSearch = {
                focusManager.clearFocus()
                onSearch?.invoke(query)
            },
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = RecipeAccent,
            unfocusedBorderColor = RecipeMutedInk,
            focusedLeadingIconColor = RecipeAccent,
            unfocusedLeadingIconColor = RecipeMutedInk,
            focusedTrailingIconColor = RecipeMutedInk,
            unfocusedTrailingIconColor = RecipeMutedInk,
            focusedTextColor = RecipeInk,
            unfocusedTextColor = RecipeInk,
            cursorColor = RecipeAccent,
            focusedPlaceholderColor = RecipeMutedInk,
            unfocusedPlaceholderColor = RecipeMutedInk,
        ),
    )
}

@Preview(name = "Search Bar States")
@Composable
private fun SearchBarPreview() {
    RecipeBoxTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SearchBar(query = "", onQueryChange = {})
            SearchBar(query = "Chocolate", onQueryChange = {})
        }
    }
}
