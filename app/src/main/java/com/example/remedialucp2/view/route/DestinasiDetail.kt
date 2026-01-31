package com.example.remedialucp2.view.route

import com.example.remedialucp2.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "item_details"
    override val titleRes = R.string.detail_buku
    const val bukuIdArg = "idBuku"
    val routeWithArgs = "$route/{$bukuIdArg}"
}