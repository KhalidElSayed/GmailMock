package com.kelsayed.presentation.emaildetails.mvi

import com.kelsayed.coreui.mvi.MVIContract
import com.kelsayed.domain.model.emaildetails.EmailDetailsModel


interface EmailDetailsContract :
    MVIContract<
            EmailDetailsContract.UIState,
            EmailDetailsContract.EmailDetailsEffect,
            EmailDetailsContract.EmailDetailsEvent>
{

    data class UIState(
        val isLoading: Boolean = true,
        val details: EmailDetailsModel? = null,
        val isError: Boolean = false,

    )

    sealed class EmailDetailsEvent {
        data object LoadEmailDetails : EmailDetailsEvent()
        data object DeleteEmail : EmailDetailsEvent()
        data object ArchiveEmail : EmailDetailsEvent()
        data object NewEmail : EmailDetailsEvent()
        data object OnTopAppBarEmailMenu : EmailDetailsEvent()
        data object OnMarkAsImportant : EmailDetailsEvent()
        data object OnSendEmojiReply : EmailDetailsEvent()
        data object OnSendReply : EmailDetailsEvent()
        data object OnEmailMenu : EmailDetailsEvent()
        data object OnAttachFile : EmailDetailsEvent()
        data object OnReplyDropDown : EmailDetailsEvent()
        data object OnBottomBarEmojiReply : EmailDetailsEvent()
        data object OnBottomBarReply : EmailDetailsEvent()
    }

    sealed class EmailDetailsEffect {
        data object NavigateToDraftEmail : EmailDetailsEffect()
    }
}
