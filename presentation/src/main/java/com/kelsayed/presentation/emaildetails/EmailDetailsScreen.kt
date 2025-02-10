import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import com.kelsayed.coreui.component.EmailDetailsBottomSection
import com.kelsayed.coreui.component.EmailDetailsSenderInfo
import com.kelsayed.coreui.component.EmailDetailsSubject
import com.kelsayed.coreui.component.FullScreenError
import com.kelsayed.domain.model.emaildetails.EmailDetailsModel
import com.kelsayed.presentation.emaildetails.mvi.EmailDetailsContract
import com.kelsayed.presentation.emaildetails.mvi.EmailDetailsViewModel

@Composable
fun EmailDetailsScreen(
    viewModel: EmailDetailsViewModel = hiltViewModel(),
    from: String,
    profileImage: String?,
    subject: String,
    isPromotional: Boolean
) {
    val states = viewModel.state.collectAsState().value

    LaunchedEffect(states) {
        if (states.isLoading) {
            viewModel.event(EmailDetailsContract.EmailDetailsEvent.LoadEmailDetails)
        }
    }

    if (states.isLoading) {
//        LinearFullScreenProgress()
        FullScreenError(errorMessage = "Something went wrong")
    }

    states.details?.let {
        EmailDetailsUI(from, profileImage, subject, isPromotional, it)
    }
}

@Composable
fun EmailDetailsUI(
    from: String,
    profileImage: String?,
    subject: String,
    isPromotional: Boolean,
    model: EmailDetailsModel
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    EmailDetailsSubject(
                        subjectText = subject,
                        tag = "Inbox",
                        modifier = Modifier.weight(1f)
                    )

                    Icon(
                        imageVector = Icons.Outlined.Star,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(Modifier.height(16.dp))
                EmailDetailsSenderInfo(from = from, profileImageUrl = profileImage!!, isPromotional = isPromotional)
                Spacer(Modifier.height(16.dp))

                AndroidView(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .weight(1f),
                    factory = { context ->
                        WebView(context).apply {
                            webViewClient = WebViewClient()
                            settings.javaScriptEnabled = true
                            loadData(model.htmlBody ?: model.plainBody, "text/html", "UTF-8")
                            isVerticalScrollBarEnabled = true
                        }
                    }
                )
            }
        }
        EmailDetailsBottomSection()
    }
}
