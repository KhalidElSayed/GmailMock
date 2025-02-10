package com.kelsayed.presentation.emaildetails.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelsayed.core.functional.fold
import com.kelsayed.domain.usecase.EmailDetailsUseCase
import com.kelsayed.presentation.emaildetails.mvi.EmailDetailsContract.EmailDetailsEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EmailDetailsViewModel @Inject constructor(
    private val emailDetailsUseCase: EmailDetailsUseCase
) : ViewModel(), EmailDetailsContract {

    private val mutableUIState: MutableStateFlow<EmailDetailsContract.UIState> =
        MutableStateFlow(EmailDetailsContract.UIState())

    private val mutableSharedFlow: MutableSharedFlow<EmailDetailsContract.EmailDetailsEffect> =
        MutableSharedFlow()

    override val state: StateFlow<EmailDetailsContract.UIState>
        get() = mutableUIState.asStateFlow()
    override val effect: SharedFlow<EmailDetailsContract.EmailDetailsEffect>
        get() = mutableSharedFlow.asSharedFlow()

    override fun event(event: EmailDetailsContract.EmailDetailsEvent) {
        when (event) {
            EmailDetailsEvent.LoadEmailDetails -> loadEmailDetails()
            EmailDetailsEvent.DeleteEmail -> TODO()
            EmailDetailsEvent.ArchiveEmail -> TODO()
            EmailDetailsEvent.NewEmail -> TODO()
            EmailDetailsEvent.OnTopAppBarEmailMenu -> TODO()
            EmailDetailsEvent.OnMarkAsImportant -> TODO()
            EmailDetailsEvent.OnSendEmojiReply -> TODO()
            EmailDetailsEvent.OnSendReply -> TODO()
            EmailDetailsEvent.OnEmailMenu -> TODO()
            EmailDetailsEvent.OnAttachFile -> TODO()
            EmailDetailsEvent.OnReplyDropDown -> TODO()
            EmailDetailsEvent.OnBottomBarEmojiReply -> TODO()
            EmailDetailsEvent.OnBottomBarReply -> TODO()
        }
    }

    private fun loadEmailDetails() {
        Result
        viewModelScope.launch {
            emailDetailsUseCase().fold(
                {
                    mutableUIState.update { state ->
                        state.copy(isLoading = false, details = null, isError = true)
                    }
                },
                {
                    mutableUIState.update { state ->
                        state.copy(isLoading = false, details = it, isError = false)
                    }
                }
            )
        }
    }
}