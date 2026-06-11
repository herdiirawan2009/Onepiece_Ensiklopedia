package com.example.onepieceensiklopedia.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.onepieceensiklopedia.data.model.Lore
import com.example.onepieceensiklopedia.data.model.OnePiece
import com.example.onepieceensiklopedia.data.model.Organisasi
import com.example.onepieceensiklopedia.data.repository.OnePieceRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class OnePieceViewModel : ViewModel() {
    private val repository = OnePieceRepository()

    // State Flows
    private val _allData = MutableStateFlow<List<OnePiece>>(emptyList())
    val allData: StateFlow<List<OnePiece>> = _allData.asStateFlow()

    private val _organisasiData = MutableStateFlow<List<Organisasi>>(emptyList())
    val listOrganisasi: StateFlow<List<Organisasi>> = _organisasiData.asStateFlow()

    private val _loreData = MutableStateFlow<List<Lore>>(emptyList())
    val listLore: StateFlow<List<Lore>> = _loreData.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isError = MutableStateFlow(false)
    val isError: StateFlow<Boolean> = _isError.asStateFlow()

    // UI States
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedFaction = MutableStateFlow<String?>(null)
    val selectedFaction: StateFlow<String?> = _selectedFaction.asStateFlow()

    private val _selectedCanon = MutableStateFlow<String?>(null)
    val selectedCanon: StateFlow<String?> = _selectedCanon.asStateFlow()

    private val _selectedCategory = MutableStateFlow("Beranda")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    // Filter Logic
    val filteredData = combine(
        _allData, _searchQuery, _selectedFaction, _selectedCanon, _selectedCategory
    ) { data, query, faction, canon, category ->
        data.filter { item ->
            val matchesCategory = if (category == "Beranda") true else item.category.equals(category, ignoreCase = true)
            val matchesQuery = item.title.contains(query, ignoreCase = true)
            val matchesFaction = faction == null || item.faction == faction
            val matchesCanon = canon == null || item.canonStatus == canon
            matchesCategory && matchesQuery && matchesFaction && matchesCanon
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch {
            _isLoading.value = true
            _isError.value = false

            try {
                // Mengambil data secara aman satu per satu agar jika satu gagal, yang lain tetap jalan
                val characters = runCatching { repository.getOnePieceData() }.getOrElse {
                    Log.e("DEBUG_API", "Gagal fetch Character: ${it.message}"); emptyList()
                }
                val organisasi = runCatching { repository.getOrganisasiData() }.getOrElse {
                    Log.e("DEBUG_API", "Gagal fetch Organisasi: ${it.message}"); emptyList()
                }
                val lore = runCatching { repository.getAllLore() }.getOrElse {
                    Log.e("DEBUG_API", "Gagal fetch Lore: ${it.message}"); emptyList()
                }

                _allData.value = characters
                _organisasiData.value = organisasi
                _loreData.value = lore

                // Jika setelah dicoba semuanya kosong, baru set error
                if (characters.isEmpty() && organisasi.isEmpty() && lore.isEmpty()) {
                    _isError.value = true
                }
            } catch (e: Exception) {
                _isError.value = true
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setSearchQuery(query: String) { _searchQuery.value = query }
    fun selectFaction(faction: String?) { _selectedFaction.value = if (_selectedFaction.value == faction) null else faction }
    fun selectCanon(canon: String?) { _selectedCanon.value = if (_selectedCanon.value == canon) null else canon }
    fun selectCategory(category: String) { _selectedCategory.value = category }
}