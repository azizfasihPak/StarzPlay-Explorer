package com.starplayexplorer.ui.main

import android.os.Bundle
import androidx.activity.viewModels
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.starplayexplorer.R
import com.example.starplayexplorer.databinding.ActivityMainBinding
import com.starplayexplorer.base.BaseActivity
import com.starplayexplorer.ui.detail.DetailActivity
import com.starplayexplorer.ui.main.adapter.MediaCarouselAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    private val carouselAdapter by lazy {
        MediaCarouselAdapter(
            onItemClick = { mediaItem ->
                startActivity(DetailActivity.newIntent(this, mediaItem))
            }
        )
    }

    override fun insetTarget() = binding.main

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyEdgeToEdgeInsets()

        setupRecyclerView()
        setupSearch()
        observeUiState()
    }

    private fun setupRecyclerView() {
        binding.rvCarousels.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = carouselAdapter
        }
    }

    private fun setupSearch() {
        binding.etSearch.doOnTextChanged { text, _, _, _ ->
            val query = text?.toString().orEmpty()
            binding.icClearSearch.isVisible = query.isNotEmpty()
            viewModel.onIntent(
                MainIntent.OnSearchQueryChanged(query)
            )
        }
        binding.icClearSearch.setOnClickListener {
            binding.etSearch.setText("")
            binding.etSearch.clearFocus()
            viewModel.onIntent(
                MainIntent.ClearSearch
            )
        }
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    render(state)
                }
            }
        }
    }

    private fun render(state: MainUiState) {
        when (state) {
            MainUiState.Idle -> {
                binding.progressBar.isVisible = false
                binding.tvError.isVisible = false
            }

            MainUiState.Loading -> {
                binding.progressBar.isVisible = true
                binding.tvError.isVisible = false
            }

            is MainUiState.TrendingLoaded -> {
                binding.progressBar.isVisible = false
                binding.tvError.isVisible = false
                carouselAdapter.submitList(state.carousels)
            }

            is MainUiState.SearchLoaded -> {
                binding.progressBar.isVisible = false
                binding.tvError.isVisible = false
                carouselAdapter.submitList(state.carousels)
            }

            is MainUiState.Error -> {
                binding.progressBar.isVisible = false
                binding.tvError.isVisible = true
                binding.tvError.text = state.message
            }

            is MainUiState.NoInternet -> {
                binding.progressBar.isVisible = false
                binding.tvError.isVisible = true
                binding.tvError.text = getString(R.string.no_internet_error)
            }
        }
    }
}