package com.sr.news

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayout
import com.google.gson.Gson
import com.sr.news.api.ApiManager
import com.sr.news.api.models.Sources
import com.sr.news.databinding.FragmentNewsBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class NewsFragment : Fragment() {
    lateinit var binding: FragmentNewsBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding =
            FragmentNewsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getSources()
    }

    private fun getSources() {
        showLoading()
        // show loading
        val newsServices = ApiManager.getNewsServices()
        val getSourcesCallBack = object : Callback<Sources> {

            override fun onResponse(call: Call<Sources>, response: Response<Sources>) {
                if (response.isSuccessful) {
                    handleVisibilityOnDataState()

                    val sources: Sources? = response.body()
                    sources?.sources?.forEach {
                        val tab = binding.categoriesTabs.newTab()
                        tab.text = it?.name
                        binding.categoriesTabs.addTab(tab)
                    }
                    if (sources != null && sources.sources!!.isNotEmpty()) {
                        binding.categoriesTabs.addOnTabSelectedListener(
                            object : TabLayout.OnTabSelectedListener {
                                override fun onTabSelected(tab: TabLayout.Tab?) {

                                }

                                override fun onTabUnselected(tab: TabLayout.Tab?) {

                                }

                                override fun onTabReselected(tab: TabLayout.Tab?) {

                                }

                            }
                        )
                        binding.categoriesTabs.getTabAt(0)?.select()
                    } else {
                        showError(message = "no sources found")
                    }
                    return
                }
                val errorResponse = response.errorBody()?.string()
                val error = Gson().fromJson<Sources>(errorResponse, Sources::class.java)
                showError(message = error.message ?: "some thing went wrong")
            }

            private fun handleVisibilityOnDataState() {
                binding.loadingLayout.visibility = View.GONE
                binding.errorLayout.visibility = View.GONE
                binding.categoriesTabs.visibility = View.VISIBLE
            }

            override fun onFailure(call: Call<Sources>, t: Throwable) {
                showError(message = t.localizedMessage ?: "some thing went wrong")
            }

        }
        newsServices.getSources().enqueue(
            getSourcesCallBack
        )
    }

    private fun showLoading() {
        binding.loadingLayout.visibility = View.VISIBLE
        binding.errorLayout.visibility = View.GONE
        binding.newsRecycler.visibility = View.GONE
    }

    fun showError(message: String, onRetry: (() -> Unit)? = null) {
        binding.loadingLayout.visibility = View.GONE
        binding.errorLayout.visibility = View.VISIBLE
        binding.newsRecycler.visibility = View.GONE

        binding.errorMessage.text = message
        binding.retryButton.setOnClickListener {
            onRetry?.invoke()
        }

    }
}