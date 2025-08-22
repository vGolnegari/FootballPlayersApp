package com.golnegari.footballplayer.core


sealed class UiEvent  {
//    object Empty : UiEvent()
//    data class ShowErrorSnackbar(
//        val title: UiText,
//        val message: UiText,
//        val type: ToastType = ToastType.ERROR
//    ) : UiEvent()
//
//    data class InformUI(
//        val value: Any?,
//    ) : UiEvent()
//
//    data class ShowSuccessSnackbar(
//        val title: UiText,
//        val message: UiText,
//        val type: ToastType = ToastType.SUCCESS
//    ) : UiEvent()
//
//    data class ShowInfoSnackbar(
//        val title: UiText,
//        val message: UiText,
//        val type: ToastType = ToastType.INFO
//    ) : UiEvent()
//
//    data class ShowModalBottomSheet(
//        val title: UiText,
//        val message: UiText,
//        val buttonTitle: UiText? = null,
//        val action: (() -> Unit)? = null,
//    ) : UiEvent()
//
//    data class ShowModalWithType(
//        val type: ModalType,
//        val data: Any?,
//    ) : UiEvent()
//
//
//    data class ShowConnectionFailureError(
//        val title: UiText,
//        val message: UiText,
//        val buttonTitle: UiText? = null,
//        val action: (() -> Unit)? = null,
//    ) : UiEvent()
//
//    data class ShowServerFailureError(
//        val title: UiText,
//        val message: UiText,
//        val buttonTitle: UiText? = null,
//        val action: (() -> Unit)? = null,
//    ) : UiEvent()
//
//    data class Navigate(val route: String,val popUpToRoute : String?= null , val inclusive : Boolean = false,) : UiEvent()
//    data class NavigatePopUp(val route: String) : UiEvent()
//
//    object SuccessValidation : UiEvent()
//    data class PasswordRecovery(val route: String) : UiEvent()
//    object PopBackStack : UiEvent()
//    object OnLogin : UiEvent()
//
//    data class OpenUrl(val url: String) : UiEvent()
//
//
//    //Todo remove from here and inject device util as a singleton to pass context to it
//    object ToggleBiometric : UiEvent()
//    object HideModalBottomSheet : UiEvent()
//    object HideKeyboard : UiEvent()
//    object ShowBiometric : UiEvent()
//    object KickedOut : UiEvent()
}