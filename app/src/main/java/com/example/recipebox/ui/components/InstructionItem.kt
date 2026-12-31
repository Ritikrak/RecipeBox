package com.example.recipebox.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recipebox.model.Instruction
import com.example.recipebox.ui.theme.RecipeBoxTheme
import com.example.recipebox.ui.theme.RecipeInk
import com.example.recipebox.ui.theme.RecipePeach

@Composable
fun InstructionItem(
    instruction: Instruction,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .background(RecipePeach),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = instruction.number.toString(),
                color = RecipeInk,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.semantics {
                    contentDescription = "Step ${instruction.number}"
                },
            )
        }
        Text(
            text = instruction.text,
            color = RecipeInk,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier
                .padding(start = 13.dp)
                .weight(1f),
        )
    }
}

@Preview(name = "Instruction Items")
@Composable
private fun InstructionItemPreview() {
    RecipeBoxTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            InstructionItem(
                Instruction(1, "Bake the tart shell until golden; cool completely."),
            )
            InstructionItem(
                Instruction(
                    2,
                    "Whisk yolks, lemon juice and half the sugar over gentle heat until thick. Pour into the shell.",
                ),
            )
        }
    }
}
