package com.example.worldcup2026.presentation.onboarding

import androidx.lifecycle.ViewModel
import com.example.worldcup2026.util.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {
    fun completeOnboarding() {
        preferencesManager.onboardingCompleted = true
    }
}