package com.skidotrack.skidotrack.network

import com.skidotrack.skidotrack.datas.Comment
import com.skidotrack.skidotrack.datas.DataAnak
import com.skidotrack.skidotrack.datas.DataOrtu
import com.skidotrack.skidotrack.datas.DetailHub
import com.skidotrack.skidotrack.datas.Forum
import com.skidotrack.skidotrack.datas.HUB
import com.skidotrack.skidotrack.datas.Histori
import com.skidotrack.skidotrack.datas.InputItem
import com.skidotrack.skidotrack.datas.InputMenu
import com.skidotrack.skidotrack.datas.MenuHub
import com.skidotrack.skidotrack.datas.ProfilAnak

data class RegisterRequest(
    val namaLengkap: String,
    val email: String,
    val password: String,
)

data class LoginRequest(
    val email: String,
    val password: String,
)

data class ForgotPasswordRequest(
    val email: String,
)

data class ForgotPasswordResponse(
    val message: String,
    val expiresInMinutes: Int = 15,
    val resendCooldownSeconds: Int = 60,
)

data class VerifyResetOtpRequest(
    val email: String,
    val otp: String,
)

data class VerifyResetOtpResponse(
    val valid: Boolean,
    val message: String,
)

data class ResetPasswordRequest(
    val email: String,
    val otp: String,
    val newPassword: String,
)

data class UserDto(
    val id: String,
    val email: String,
    val namaLengkap: String,
    val isUser: Boolean,
    val isCheck: Boolean,
    val status: String? = null,
    val jenisKelamin: String? = null,
    val alamat: String? = null,
    val pekerjaan: String? = null,
    val nomorTelepon: String? = null,
    val fotoOrtu: String? = null,
)

data class AuthResponse(
    val token: String,
    val user: UserDto,
)

data class UserResponse(
    val user: UserDto,
)

data class ParentSummaryDto(
    val id: String,
    val namaLengkap: String,
    val jenisKelamin: String? = null,
    val fotoOrtu: String? = null,
    val totalAnak: Int = 0,
)

data class ParentsResponse(
    val parents: List<ParentSummaryDto>,
)

data class ChildDto(
    val id: String,
    val userId: String,
    val namaLengkap: String,
    val jenisKelamin: String,
    val tanggalLahir: String,
    val fotoAnak: String? = null,
)

data class ChildrenResponse(
    val children: List<ChildDto>,
)

data class ChildResponse(
    val child: ChildDto,
)

data class GrowthRecordDto(
    val id: Int,
    val childId: String,
    val tanggal: String,
    val beratBadan: Double,
    val tinggiBadan: Double,
    val fotoAnak: String? = null,
    val jenisUkur: String? = null,
    val umur: String,
    val tanggalLahir: String? = null,
    val jenisKelamin: String? = null,
)

data class GrowthListResponse(
    val records: List<GrowthRecordDto>,
)

data class GrowthRecordResponse(
    val record: GrowthRecordDto,
)

data class ForumPostDto(
    val id: Int,
    val idForum: String,
    val userId: String? = null,
    val namaOrtu: String,
    val fotoOrtu: String? = null,
    val status: String? = null,
    val isiPesan: String,
    val fotoPesan: String? = null,
    val tanggal: String,
    val jam: String,
    val isBookmarked: Boolean = false,
    val commentCount: Int = 0,
)

data class ForumDetailDto(
    val id: Int,
    val idForum: String,
    val userId: String? = null,
    val namaOrtu: String,
    val fotoOrtu: String? = null,
    val status: String? = null,
    val isiPesan: String,
    val fotoPesan: String? = null,
    val tanggal: String,
    val jam: String,
    val isBookmarked: Boolean = false,
    val commentCount: Int = 0,
    val comments: List<CommentDto> = emptyList(),
)

data class CommentDto(
    val id: Int,
    val idComment: String,
    val postId: Int,
    val userId: String? = null,
    val parentCommentId: Int? = null,
    val namaOrtu: String,
    val fotoOrtu: String? = null,
    val isiComment: String,
    val fotoComment: String? = null,
    val repliedName: String,
    val tanggal: String,
    val jam: String,
)

data class ForumListResponse(
    val posts: List<ForumPostDto>,
)

data class ForumDetailResponse(
    val post: ForumDetailDto,
)

data class ForumPostResponse(
    val post: ForumPostDto,
)

data class CommentListResponse(
    val comments: List<CommentDto>,
)

data class CommentResponse(
    val comment: CommentDto,
)

data class BookmarkToggleResponse(
    val postId: Int,
    val idForum: String,
    val bookmarked: Boolean,
)

data class HubItemDto(
    val id: Int,
    val namaBahan: String,
    val fotoBahan: String,
)

data class HubNutrientDto(
    val id: Int,
    val sortOrder: Int,
    val kandungan: String,
    val jumlah: String,
)

data class HubRecipeDto(
    val id: Int,
    val sortOrder: Int,
    val namaMasakan: String,
    val linkYoutube: String,
)

data class HubDetailDto(
    val id: Int,
    val namaBahan: String,
    val fotoBahan: String,
    val nutrisi: List<HubNutrientDto> = emptyList(),
    val recipes: List<HubRecipeDto> = emptyList(),
)

data class HubListResponse(
    val items: List<HubItemDto>,
)

data class HubDetailResponse(
    val item: HubDetailDto,
)

data class HubItemResponse(
    val item: HubItemDto,
)

data class ReplaceHubDetailsRequest(
    val nutrisi: List<InputItem>,
    val recipes: List<InputMenu>,
)

data class MessageResponse(
    val message: String,
)

data class ErrorResponse(
    val error: String? = null,
)

fun ChildDto.toDataAnak(): DataAnak = DataAnak(
    id = id,
    fotoAnak = fotoAnak,
    namaLengkap = namaLengkap,
    tanggalLahir = tanggalLahir,
    jenisKelamin = jenisKelamin,
)

fun ChildDto.toProfilAnak(): ProfilAnak = ProfilAnak(
    id = id,
    namaLengkap = namaLengkap,
    fotoAnak = fotoAnak,
    jenisKelamin = jenisKelamin,
)

fun ParentSummaryDto.toDataOrtu(): DataOrtu = DataOrtu(
    id = id,
    fotoOrtu = fotoOrtu,
    namaLengkap = namaLengkap,
    totalAnak = totalAnak,
    jenisKelamin = jenisKelamin,
)

fun GrowthRecordDto.toHistori(): Histori = Histori(
    id = id,
    tanggal = tanggal,
    fotoAnak = fotoAnak,
    beratBadan = formatMeasurement(beratBadan),
    tinggiBadan = formatMeasurement(tinggiBadan),
    umur = umur,
    tanggalLahir = tanggalLahir,
    jenisKelamin = jenisKelamin,
)

fun ForumPostDto.toForum(): Forum = Forum(
    id = id,
    idForum = idForum,
    fotoOrtu = fotoOrtu,
    namaOrtu = namaOrtu,
    status = status,
    jam = jam,
    tanggal = tanggal,
    isiPesan = isiPesan,
    fotoPesan = fotoPesan,
    isBookmarked = isBookmarked,
    commentCount = commentCount,
)

fun CommentDto.toComment(): Comment = Comment(
    id = id,
    idComment = idComment,
    fotoOrtu = fotoOrtu,
    namaOrtu = namaOrtu,
    jam = jam,
    tanggal = tanggal,
    isiComment = isiComment,
    fotoComment = fotoComment,
    repliedName = repliedName,
)

fun HubItemDto.toHub(): HUB = HUB(
    id = id,
    fotoBahan = fotoBahan,
    namaBahan = namaBahan,
)

fun HubNutrientDto.toDetailHub(): DetailHub = DetailHub(
    id = id,
    kandungan = kandungan,
    jumlah = jumlah,
)

fun HubRecipeDto.toMenuHub(displayNumber: Int): MenuHub = MenuHub(
    id = displayNumber,
    namaMasakan = namaMasakan,
    linkYoutube = linkYoutube,
)

private fun formatMeasurement(value: Double): String =
    if (value % 1.0 == 0.0) value.toInt().toString() else value.toString()
