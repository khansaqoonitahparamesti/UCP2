package com.example.ucp2.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.R
import com.example.ucp2.uicontroller.DestinasiNavigasi
import com.example.ucp2.uicontroller.SiswaTopAppBar
import com.example.ucp2.viewmodel.EditViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

object DestinasiEditSiswa: DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}

@OptIn (ExperimentalMaterial3Api::class)
@Composable
fun EditSiswaScreen (
    navigateBack: () ->Unit,
    onNavigateUp:() -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
){
    Scaffold (topBar = {
        SiswaTopAppBar(
            title = stringResource(DestinasiEditSiswa.titleRes),
            canNavigateBack = true,
            navigateUp = onNavigateUp
        )
    },
    ){ innerPadding ->
        val coroutineScope = rememberCoroutineScope ()
        EntrySiswaBody(
            uiStateSiswa = viewModel.uiStateSiswa,
            onSiswaValueChange = viewModel::updateUIState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.updateSiswa()
                    navigateBack()
                }
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}