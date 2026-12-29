package com.treinetic.dealzone.ui.fragments.productlist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.treinetic.dealzone.R
import com.treinetic.dealzone.core.constants.NavigationStrings
import com.treinetic.dealzone.core.theme.DealZoneTheme
import com.treinetic.dealzone.ui.fragments.productlist.composable.ProductListScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProductListFragment : Fragment() {

    private val viewModel: ProductListViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                DealZoneTheme {
                    ProductListScreen(
                        viewModel = viewModel,
                        onProductClick = { productId ->
                            findNavController().navigate(
                                R.id.action_productListFragment_to_productDetailFragment,
                                bundleOf(NavigationStrings.PRODUCT_ID to productId)
                            )
                        },
                        onProfileClick = {
                            findNavController().navigate(R.id.action_productListFragment_to_profileFragment)
                        }
                    )
                }
            }
        }
    }
}
