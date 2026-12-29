package com.treinetic.dealzone.ui.fragments.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.treinetic.dealzone.core.theme.DealZoneTheme
import com.treinetic.dealzone.ui.fragments.profile.composable.ProfileScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment : Fragment() {

    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                DealZoneTheme {
                    ProfileScreen(
                        viewModel = viewModel,
                        onBackClick = { findNavController().popBackStack() },
                        onLogout = {
                            Toast.makeText(requireContext(), "Logged out", Toast.LENGTH_SHORT).show()
                            findNavController().popBackStack()
                        }
                    )
                }
            }
        }
    }
}
