package com.ansssiaz.sign_up_screen

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ansssiaz.component.theme.Orange
import com.ansssiaz.component.ui_components.GroupSocialButtons
import com.ansssiaz.component.ui_components.SnackTrackTextField
import com.ansssiaz.feature.sign_up_screen.R
import com.ansssiaz.shared.core.Home
import com.ansssiaz.shared.core.LogIn
import com.ansssiaz.shared.core.Welcome
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SignUpScreen(
    navController: NavController,
    viewModel: SignUpViewModel = hiltViewModel()
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        val errorMessage = remember { mutableStateOf<String?>(null) }
        val isLoading = remember { mutableStateOf(false) }

        val name = viewModel.state.collectAsStateWithLifecycle().value.name
        val email = viewModel.state.collectAsStateWithLifecycle().value.email
        val password = viewModel.state.collectAsStateWithLifecycle().value.password
        val passwordVisible = viewModel.state.collectAsStateWithLifecycle().value.passwordVisible

        val signUpUiState = viewModel.state.collectAsState()
        when (signUpUiState.value.uiState) {
            is SignUpEvent.Error -> {
                isLoading.value = false
                errorMessage.value = "Error"
            }

            is SignUpEvent.Loading -> {
                isLoading.value = true
                errorMessage.value = null
            }

            else -> {
                isLoading.value = false
                errorMessage.value = null
            }
        }

        LaunchedEffect(true) {
            viewModel.navigationEvent.collectLatest { event ->
                when (event) {
                    SignUpViewModel.SignUpNavigationEvent.NavigateToHome -> {
                        navController.navigate(Home) {
                            popUpTo(Welcome) {
                                inclusive = true
                            }
                        }
                    }

                    SignUpViewModel.SignUpNavigationEvent.NavigateToLogIn -> {
                        navController.navigate(LogIn)
                    }
                }
            }
        }

        Image(
            modifier = Modifier.fillMaxSize(),
            painter = painterResource(id = R.drawable.ic_auth),
            contentDescription = null,
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(modifier = Modifier.weight(1f))

            Text(
                text = stringResource(R.string.sign_up_title),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()

            )

            Spacer(modifier = Modifier.size(31.dp))

            SnackTrackTextField(
                value = name,
                onValueChange = { viewModel.onNameChange(it) },
                label = {
                    Text(
                        text = stringResource(id = R.string.full_name), color = Color.Gray
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            )

            SnackTrackTextField(
                value = email,
                onValueChange = { viewModel.onEmailChange(it) },
                label = {
                    Text(
                        text = stringResource(id = R.string.email), color = Color.Gray
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            )

            SnackTrackTextField(
                value = password,
                onValueChange = { viewModel.onPasswordChange(it) },
                label = {
                    Text(
                        text = stringResource(id = R.string.password), color = Color.Gray
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { viewModel.onPasswordVisibleChange(!passwordVisible) }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_eye),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                })

            Spacer(modifier = Modifier.size(16.dp))

            Text(text = errorMessage.value ?: "", color = Color.Red)

            Button(
                onClick = { viewModel.onSignUpButtonClick() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height((60.dp))
                    .padding(horizontal = 65.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Orange)
            ) {
                Box {
                    AnimatedContent(
                        targetState = isLoading.value, transitionSpec = {
                            fadeIn(animationSpec = tween(300)) + scaleIn(initialScale = 0.8f) togetherWith fadeOut(
                                animationSpec = tween(300)
                            ) + scaleOut(targetScale = 0.8f)
                        }) { target ->
                        if (target) {
                            CircularProgressIndicator(
                                color = Color.White
                            )
                        } else {
                            Text(
                                text = stringResource(id = R.string.sign_up)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.size(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(id = R.string.already_have_account),
                    color = Color.Black,
                    fontSize = 16.sp
                )

                TextButton(
                    onClick = { viewModel.onLogInClick() },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = stringResource(id = R.string.sign_in_text_button),
                        color = Orange,
                        fontSize = 16.sp,
                        textDecoration = TextDecoration.Underline
                    )
                }
            }

            Spacer(modifier = Modifier.size(16.dp))

            GroupSocialButtons(color = Color.Black, onFacebookClick = {/*TODO*/ }) {}
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSignUpScreen() {
    SignUpScreen(rememberNavController())
}