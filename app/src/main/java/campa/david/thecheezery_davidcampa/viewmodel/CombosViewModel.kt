package campa.david.thecheezery_davidcampa.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import campa.david.thecheezery_davidcampa.data.ComboDAO
import campa.david.thecheezery_davidcampa.domain.Combo
import kotlinx.coroutines.launch

class CombosViewModel(private val dao: ComboDAO, private val context: Context) : ViewModel() {

    var combosListState by mutableStateOf(listOf<Combo>())

    fun saveCombo(combo: Combo, productIds: List<Int>) {
        viewModelScope.launch {
            val result = dao.insertCombo(combo, productIds)
            if (result != -1L) {
                Toast.makeText(context, "Combo saved", Toast.LENGTH_SHORT).show()
                getAllCombos()
            } else {
                Toast.makeText(context, "Error saving combo", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun getAllCombos() {
        viewModelScope.launch {
            combosListState = dao.getAllCombos()
        }
    }
}
