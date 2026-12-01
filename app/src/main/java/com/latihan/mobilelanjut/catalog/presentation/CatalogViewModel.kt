package com.latihan.mobilelanjut.catalog.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

data class ProductUi(
    val id: Int,
    val name: String,
    val category: String,
    val price: String
)

sealed interface CatalogContentState {
    data object Loading : CatalogContentState
    data object Empty : CatalogContentState
    data class Success(val items: List<ProductUi>) : CatalogContentState
}

data class CatalogScreenState(
    val query: String = "",
    val selectedCategory: String = "Semua",
    val categories: List<String> = listOf("Semua", "Kopi & Minuman", "Pastry", "Aksesoris"),
    val cartCount: Int = 0,
    val content: CatalogContentState = CatalogContentState.Loading
)

sealed interface CatalogMessage {
    data class ShowSnackbar(val text: String) : CatalogMessage
}

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class CatalogViewModel : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _category = MutableStateFlow("Semua")
    private val _cartCount = MutableStateFlow(0)

    private val _uiState = MutableStateFlow(CatalogScreenState())
    val uiState: StateFlow<CatalogScreenState> = _uiState.asStateFlow()

    private val _messages = MutableSharedFlow<CatalogMessage>()
    val messages: SharedFlow<CatalogMessage> = _messages.asSharedFlow()

    private val allProducts = listOf(
        ProductUi(1, "Kopi Gula Aren Signature", "Kopi & Minuman", "Rp 25.000"),
        ProductUi(2, "Matcha Latte Dingin", "Kopi & Minuman", "Rp 28.000"),
        ProductUi(3, "Butter Croissant Panggang", "Pastry", "Rp 22.000"),
        ProductUi(4, "Almond Pain au Chocolat", "Pastry", "Rp 26.000"),
        ProductUi(5, "Tumbler Insulated 500ml", "Aksesoris", "Rp 149.000")
    )

    init {
        observeCatalogContent()
    }

    private fun observeCatalogContent() {
        combine(
            _query.debounce(400).distinctUntilChanged(),
            _category
        ) { query, category ->
            Pair(query, category)
        }.flatMapLatest { (query, category) ->
            flow {
                emit(CatalogContentState.Loading)
                delay(300)
                val filtered = allProducts.filter { product ->
                    val matchesQuery = product.name.contains(query, ignoreCase = true)
                    val matchesCategory = category == "Semua" || product.category.equals(category, ignoreCase = true)
                    matchesQuery && matchesCategory
                }
                if (filtered.isEmpty()) {
                    emit(CatalogContentState.Empty)
                } else {
                    emit(CatalogContentState.Success(filtered))
                }
            }
        }.onEach { contentState ->
            _uiState.value = _uiState.value.copy(content = contentState)
        }.launchIn(viewModelScope)

        viewModelScope.launch {
            _query.collect { q ->
                _uiState.value = _uiState.value.copy(query = q)
            }
        }

        viewModelScope.launch {
            _category.collect { cat ->
                _uiState.value = _uiState.value.copy(selectedCategory = cat)
            }
        }

        viewModelScope.launch {
            _cartCount.collect { count ->
                _uiState.value = _uiState.value.copy(cartCount = count)
            }
        }
    }

    fun onQueryChange(q: String) {
        _query.value = q
    }

    fun onCategorySelect(category: String) {
        _category.value = category
    }

    fun onAddToCart(item: ProductUi) {
        _cartCount.value += 1
        viewModelScope.launch {
            _messages.emit(CatalogMessage.ShowSnackbar("${item.name} telah ditambahkan ke keranjang!"))
        }
    }

    fun onResetCart() {
        _cartCount.value = 0
        viewModelScope.launch {
            _messages.emit(CatalogMessage.ShowSnackbar("Keranjang telah dikosongkan!"))
        }
    }
}
