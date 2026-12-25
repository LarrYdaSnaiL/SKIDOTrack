package com.skidotrack.skidotrack.datas

data class DataAnak(
    var id: String = "",
    var fotoAnak: String? = null,
    var namaLengkap: String? = null,
    var tanggalLahir: String? = null,
    var jenisKelamin: String? = null,
)

data class DataOrtu(
    var id: String = "",
    var fotoOrtu: String? = null,
    var namaLengkap: String? = null,
    var totalAnak: Int = 0,
    var jenisKelamin: String? = null,
)

data class ProfilAnak(
    val id: String = "",
    val namaLengkap: String? = null,
    val fotoAnak: String? = null,
    val jenisKelamin: String? = null,
)

data class Histori(
    val id: Int = 0,
    val tanggal: String? = null,
    val fotoAnak: String? = null,
    val beratBadan: String? = null,
    val tinggiBadan: String? = null,
    val umur: String? = null,
    val tanggalLahir: String? = null,
    val jenisKelamin: String? = null,
)

data class Forum(
    val id: Int = 0,
    val idForum: String = "",
    val fotoOrtu: String? = null,
    val namaOrtu: String? = null,
    val status: String? = null,
    val jam: String? = null,
    val tanggal: String? = null,
    val isiPesan: String? = null,
    val fotoPesan: String? = null,
    var isBookmarked: Boolean = false,
    val commentCount: Int = 0,
)

data class Comment(
    val id: Int = 0,
    val idComment: String = "",
    val fotoOrtu: String? = null,
    val namaOrtu: String? = null,
    val jam: String? = null,
    val tanggal: String? = null,
    val isiComment: String? = null,
    val fotoComment: String? = null,
    val repliedName: String? = null,
)

data class HUB(
    var id: Int = 0,
    val fotoBahan: String? = null,
    val namaBahan: String? = null,
)

data class DetailHub(
    val id: Int = 0,
    val kandungan: String? = null,
    val jumlah: String? = null,
)

data class MenuHub(
    var id: Int = 0,
    val namaMasakan: String? = null,
    val linkYoutube: String? = null,
)

data class InputItem(
    var kandungan: String = "",
    var jumlah: String = "",
)

data class InputMenu(
    var namaMasakan: String = "",
    var linkYoutube: String = "",
)
