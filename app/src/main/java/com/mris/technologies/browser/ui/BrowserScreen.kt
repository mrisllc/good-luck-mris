package com.mris.technologies.browser.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.mris.technologies.browser.engine.GeckoRuntimeProvider
import org.mozilla.geckoview.GeckoSession
import org.mozilla.geckoview.GeckoView

@Composable
fun BrowserScreen(
    initialUrl: String = "https://www.mozilla.org",
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val runtime = remember { GeckoRuntimeProvider.getOrCreate(context) }
    val session = remember { GeckoSession() }

    var inputUrl by remember { mutableStateOf(initialUrl) }
    var activeUrl by remember { mutableStateOf(initialUrl) }

    DisposableEffect(session) {
        session.open(runtime)
        session.loadUri(activeUrl)
        onDispose {
            session.close()
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputUrl,
                onValueChange = { inputUrl = it },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    val formattedUrl = formatUrl(inputUrl.trim())
                    inputUrl = formattedUrl
                    activeUrl = formattedUrl
                    session.loadUri(formattedUrl)
                }
            ) {
                Text("Go")
            }
        }

        AndroidView(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            factory = { ctx ->
                GeckoView(ctx).apply {
                    setSession(session)
                }
            }
        )
    }
}

private fun formatUrl(raw: String): String {
    if (raw.isEmpty()) return "https://www.mozilla.org"
    if (raw.startsWith("http://") || raw.startsWith("https://")) return raw
    return "https://$raw"
}
