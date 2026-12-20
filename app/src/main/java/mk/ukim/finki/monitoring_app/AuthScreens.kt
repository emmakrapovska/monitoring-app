package mk.ukim.finki.monitoring_app

import android.util.Patterns
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.userProfileChangeRequest
import mk.ukim.finki.blizu.core.designsystem.BlizuMark
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiFooter
import mk.ukim.finki.blizu.core.designsystem.FinkiOutlinedButton
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

private const val MIN_PASSWORD = 8

/** Најава и регистрација според дизајните „02 Најава“ и „03 Регистрација“. */
@Composable
fun AuthScreen(onLoggedIn: () -> Unit) {
    var isLogin by remember { mutableStateOf(true) }
    if (isLogin) {
        LoginScreen(onLoggedIn = onLoggedIn, onCreateAccount = { isLogin = false })
    } else {
        RegisterScreen(onRegistered = onLoggedIn, onBack = { isLogin = true })
    }
}

// ───────────────────────── Најава ─────────────────────────

@Composable
private fun LoginScreen(onLoggedIn: () -> Unit, onCreateAccount: () -> Unit) {
    val auth = remember { FirebaseAuth.getInstance() }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var info by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }

    fun submit() {
        if (loading) return
        info = null
        when {
            !isValidEmail(email) -> { error = "Внесете важечка е-пошта."; return }
            password.isEmpty() -> { error = "Внесете ја лозинката."; return }
        }
        loading = true
        error = null
        auth.signInWithEmailAndPassword(email.trim(), password).addOnCompleteListener { result ->
            loading = false
            if (result.isSuccessful) onLoggedIn() else error = authErrorMessage(result.exception)
        }
    }

    fun resetPassword() {
        error = null
        info = null
        if (!isValidEmail(email)) {
            error = "Внесете ја вашата е-пошта погоре за да ви испратиме врска за нова лозинка."
            return
        }
        loading = true
        auth.sendPasswordResetEmail(email.trim()).addOnCompleteListener { result ->
            loading = false
            if (result.isSuccessful) info = "Испративме врска за нова лозинка на ${email.trim()}."
            else error = authErrorMessage(result.exception)
        }
    }

    AuthScaffold(
        footer = { FinkiFooter() },
        header = { BlizuMark(Modifier.size(64.dp)) },
        title = "Најава",
        subtitle = "Најавете се за да ги видите вашите следења.",
        content = {
            FormField(
                label = "Е-пошта",
                value = email,
                onValueChange = { email = it; error = null },
                placeholder = "ime@primer.com",
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
            )
            Spacer(Modifier.height(FinkiDimens.Space4))
            PasswordField(
                label = "Лозинка",
                value = password,
                onValueChange = { password = it; error = null },
                imeAction = ImeAction.Done,
                onDone = ::submit,
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = ::resetPassword, enabled = !loading) {
                    Text(
                        "Ја заборавивте лозинката?",
                        style = MaterialTheme.typography.labelLarge,
                        color = FinkiTheme.extra.link,
                        textDecoration = TextDecoration.Underline,
                    )
                }
            }
            Banner(error = error, info = info)
        },
        actions = {
            FinkiPrimaryButton(
                text = if (loading) "Се најавувате…" else "Најави се",
                onClick = ::submit,
                enabled = !loading,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(FinkiDimens.Space3))
            FinkiOutlinedButton(
                text = "Нов профил",
                onClick = onCreateAccount,
                enabled = !loading,
                modifier = Modifier.fillMaxWidth(),
            )
        },
        loading = loading,
    )
}

// ───────────────────────── Регистрација ─────────────────────────

@Composable
private fun RegisterScreen(onRegistered: () -> Unit, onBack: () -> Unit) {
    val auth = remember { FirebaseAuth.getInstance() }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }

    fun submit() {
        if (loading) return
        error = when {
            name.isBlank() -> "Внесете го вашето име и презиме."
            !isValidEmail(email) -> "Внесете важечка е-пошта."
            password.length < MIN_PASSWORD -> "Лозинката мора да има најмалку $MIN_PASSWORD знаци."
            password != confirm -> "Лозинките не се исти."
            else -> null
        }
        if (error != null) return
        loading = true
        auth.createUserWithEmailAndPassword(email.trim(), password).addOnCompleteListener { result ->
            if (!result.isSuccessful) {
                loading = false
                error = authErrorMessage(result.exception)
                return@addOnCompleteListener
            }
            // Го зачувуваме името; грешка тука не го блокира влегувањето.
            val profile = userProfileChangeRequest { displayName = name.trim() }
            result.result.user?.updateProfile(profile)?.addOnCompleteListener {
                loading = false
                onRegistered()
            } ?: run {
                loading = false
                onRegistered()
            }
        }
    }

    AuthScaffold(
        header = {
            IconButton(onClick = onBack, enabled = !loading, modifier = Modifier.size(FinkiDimens.TargetMin)) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Назад")
            }
        },
        title = "Нов профил",
        subtitle = "Пополнете ги податоците подолу.",
        content = {
            FormField(
                label = "Име и презиме",
                value = name,
                onValueChange = { name = it; error = null },
                placeholder = "Марија Петровска",
                imeAction = ImeAction.Next,
            )
            Spacer(Modifier.height(FinkiDimens.Space4))
            FormField(
                label = "Е-пошта",
                value = email,
                onValueChange = { email = it; error = null },
                placeholder = "ime@primer.com",
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
            )
            Spacer(Modifier.height(FinkiDimens.Space4))
            PasswordField(
                label = "Лозинка",
                value = password,
                onValueChange = { password = it; error = null },
                placeholder = "Најмалку $MIN_PASSWORD знаци",
                imeAction = ImeAction.Next,
            )
            Spacer(Modifier.height(FinkiDimens.Space4))
            PasswordField(
                label = "Потврди лозинка",
                value = confirm,
                onValueChange = { confirm = it; error = null },
                imeAction = ImeAction.Done,
                onDone = ::submit,
            )
            Banner(error = error, info = null)
        },
        actions = {
            FinkiPrimaryButton(
                text = if (loading) "Се создава профил…" else "Регистрирај се",
                onClick = ::submit,
                enabled = !loading,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(FinkiDimens.Space2))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    "Веќе имате профил?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FinkiTheme.extra.inkMuted,
                )
                TextButton(onClick = onBack, enabled = !loading) {
                    Text(
                        "Најава",
                        style = MaterialTheme.typography.labelLarge,
                        color = FinkiTheme.extra.link,
                        textDecoration = TextDecoration.Underline,
                    )
                }
            }
        },
        loading = loading,
    )
}

// ───────────────────────── Заеднички делови ─────────────────────────

/**
 * Распоред на двата екрана: заглавје, наслов + поднаслов, поле, па акции залепени при дното.
 * Се лизга кога тастатурата или големиот фонт не оставаат простор.
 */
@Composable
private fun AuthScaffold(
    header: @Composable () -> Unit,
    title: String,
    subtitle: String,
    content: @Composable () -> Unit,
    actions: @Composable () -> Unit,
    loading: Boolean,
    footer: (@Composable () -> Unit)? = null,
) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(Modifier.fillMaxSize().systemBarsPadding().imePadding()) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = FinkiDimens.Space5),
            ) {
                Spacer(Modifier.height(FinkiDimens.Space4))
                header()
                Spacer(Modifier.height(FinkiDimens.Space5))
                Text(
                    title,
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.semantics { heading() },
                )
                Spacer(Modifier.height(FinkiDimens.Space2))
                Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = FinkiTheme.extra.inkMuted)
                Spacer(Modifier.height(FinkiDimens.Space5))
                content()
                Spacer(Modifier.weight(1f))
                Spacer(Modifier.height(FinkiDimens.Space5))
                actions()
                if (loading) {
                    Spacer(Modifier.height(FinkiDimens.Space3))
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp).align(Alignment.CenterHorizontally),
                        strokeWidth = 3.dp,
                    )
                }
                Spacer(Modifier.height(FinkiDimens.Space5))
            }
            footer?.invoke()
        }
    }
}

/** Ознака над полето (како во дизајнот), со големо поле со бела позадина. */
@Composable
private fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    onDone: (() -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    val x = FinkiTheme.extra
    val focus = LocalFocusManager.current
    Column {
        Text(label, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
        Spacer(Modifier.height(FinkiDimens.Space2))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().heightIn(min = FinkiDimens.TargetMin),
            placeholder = { Text(placeholder, color = x.inkMuted) },
            singleLine = true,
            shape = RoundedCornerShape(FinkiDimens.RadiusMd),
            textStyle = MaterialTheme.typography.bodyLarge,
            visualTransformation = visualTransformation,
            trailingIcon = trailing,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
            keyboardActions = KeyboardActions(
                onNext = { focus.moveFocus(FocusDirection.Down) },
                onDone = { focus.clearFocus(); onDone?.invoke() },
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                focusedBorderColor = x.focus,
                unfocusedBorderColor = x.border,
            ),
        )
    }
}

/** Поле за лозинка со копче „Прикажи/Скриј“ (без дополнителни икони, читливо за сите). */
@Composable
private fun PasswordField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    imeAction: ImeAction,
    onDone: (() -> Unit)? = null,
) {
    var visible by remember { mutableStateOf(false) }
    FormField(
        label = label,
        value = value,
        onValueChange = onValueChange,
        placeholder = placeholder,
        keyboardType = KeyboardType.Password,
        imeAction = imeAction,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        onDone = onDone,
        trailing = {
            TextButton(onClick = { visible = !visible }) {
                Text(
                    if (visible) "Скриј" else "Прикажи",
                    style = MaterialTheme.typography.labelLarge,
                    color = FinkiTheme.extra.link,
                )
            }
        },
    )
}

/** Порака за грешка (црвена) или успех, со икона за да не зависи само од боја. */
@Composable
private fun Banner(error: String?, info: String?) {
    val x = FinkiTheme.extra
    val message = error ?: info ?: return
    val isError = error != null
    Spacer(Modifier.height(FinkiDimens.Space3))
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(FinkiDimens.RadiusMd),
        color = if (isError) x.dangerBg else x.statusOkBg,
        border = BorderStroke(1.dp, if (isError) x.danger else x.statusOk),
    ) {
        Row(
            Modifier.padding(FinkiDimens.Space3),
            horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space2),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                if (isError) Icons.Rounded.Warning else Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = if (isError) x.danger else x.statusOk,
            )
            Text(
                message,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isError) x.danger else x.statusOk,
            )
        }
    }
}

private fun isValidEmail(email: String) = Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()

/** Разбирливи пораки на македонски наместо англиските од Firebase. */
private fun authErrorMessage(e: Exception?): String = when (e) {
    is FirebaseAuthInvalidUserException,
    is FirebaseAuthInvalidCredentialsException -> "Погрешна е-пошта или лозинка."
    is FirebaseAuthUserCollisionException -> "Веќе постои профил со оваа е-пошта."
    is FirebaseNetworkException -> "Нема врска со интернет. Обидете се повторно."
    else -> "Настана грешка. Обидете се повторно."
}
