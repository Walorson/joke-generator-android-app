package com.example.generatorzartow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.generatorzartow.ui.theme.GeneratorZartowTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.text.font.FontStyle
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

val name = "Szymon"
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeneratorZartowTheme {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(top = 50.dp)
                ) {
                    Title()
                    LanguageRow()
                    Joke()
                }
            }
        }
    }
}
@Composable
fun Title() {
    Text(
        text = stringResource(R.string.title),
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth(),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )
}


@Composable
fun LanguageButton(
    languageCode: String,
    label: String,
    selectedLanguage: String,
    onSelect: (String) -> Unit
) {
    val selected = selectedLanguage == languageCode

    Button(
        onClick = { onSelect(languageCode) },
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.surfaceVariant,
            contentColor = if (selected)
                MaterialTheme.colorScheme.onPrimary
            else
                MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Text(label)
    }
}


@Composable
fun LanguageRow() {
    var selectedLanguage by rememberSaveable {
        mutableStateOf(
            AppCompatDelegate.getApplicationLocales()
                .toLanguageTags()
                .ifEmpty { "" }
        )
    }

    fun changeLanguage(languageCode: String) {
        selectedLanguage = languageCode

        val locales = if (languageCode.isEmpty()) {
            LocaleListCompat.getEmptyLocaleList()
        } else {
            LocaleListCompat.forLanguageTags(languageCode)
        }

        AppCompatDelegate.setApplicationLocales(locales)
    }

    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        LanguageButton(
            languageCode = "",
            label = stringResource(R.string.lang_default),
            selectedLanguage = selectedLanguage,
            onSelect = { changeLanguage(it) }
        )

        LanguageButton(
            languageCode = "en",
            label = stringResource(R.string.lang_english),
            selectedLanguage = selectedLanguage,
            onSelect = { changeLanguage(it) }
        )

        LanguageButton(
            languageCode = "pl",
            label = stringResource(R.string.lang_polish),
            selectedLanguage = selectedLanguage,
            onSelect = { changeLanguage(it) }
        )
    }
}

@Composable
fun Joke()
{
    val jokes = stringArrayResource(R.array.jokes);

    var currentJoke by rememberSaveable {
        mutableStateOf(jokes.random())
    }

    var jokeNumber by rememberSaveable {
        mutableIntStateOf(1)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(
                color = Color(0xFFF5EFF7),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = currentJoke,
            textAlign = TextAlign.Center,
            color = Color(0xFF29252B)
        )
    }

    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            onClick = {
                currentJoke = jokes.random();
                jokeNumber++;
            },
            modifier = Modifier.size(112.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF007477),
                contentColor = Color.White
            ),
            contentPadding = PaddingValues(8.dp)
        ) {
            Text(
                text = stringResource(R.string.button_label),
                textAlign = TextAlign.Center,
                fontSize = 10.sp
            )
        }
    }

    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = pluralStringResource(
                id = R.plurals.stats,
                count = jokeNumber,
                jokeNumber
            ),
            color = Color(0xFF007477),
            fontStyle = FontStyle.Italic
        )
    }

    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.greeting, name, jokeNumber),
            fontSize = 14.sp
        )
    }
}