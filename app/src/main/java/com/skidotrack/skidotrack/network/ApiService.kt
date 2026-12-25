package com.skidotrack.skidotrack.network

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("api/auth/forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): ForgotPasswordResponse

    @POST("api/auth/verify-reset-otp")
    suspend fun verifyResetOtp(@Body request: VerifyResetOtpRequest): VerifyResetOtpResponse

    @POST("api/auth/reset-password")
    suspend fun resetPassword(@Body request: ResetPasswordRequest): MessageResponse

    @GET("api/auth/me")
    suspend fun getMe(): UserResponse

    @GET("api/users/me")
    suspend fun getMyProfile(): UserResponse

    @Multipart
    @PUT("api/users/me")
    suspend fun updateMyProfile(
        @Part("namaLengkap") namaLengkap: RequestBody? = null,
        @Part("email") email: RequestBody? = null,
        @Part("jenisKelamin") jenisKelamin: RequestBody? = null,
        @Part("alamat") alamat: RequestBody? = null,
        @Part("pekerjaan") pekerjaan: RequestBody? = null,
        @Part("nomorTelepon") nomorTelepon: RequestBody? = null,
        @Part fotoOrtu: MultipartBody.Part? = null,
    ): UserResponse

    @DELETE("api/users/me")
    suspend fun deleteMyAccount(): MessageResponse

    @GET("api/parents")
    suspend fun listParents(): ParentsResponse

    @GET("api/parents/{parentId}/children")
    suspend fun listParentChildren(@Path("parentId") parentId: String): ChildrenResponse

    @GET("api/parents/{parentId}/children/{childId}/growth")
    suspend fun listParentChildGrowth(
        @Path("parentId") parentId: String,
        @Path("childId") childId: String,
        @Query("order") order: String = "asc",
    ): GrowthListResponse

    @GET("api/children")
    suspend fun listChildren(): ChildrenResponse

    @GET("api/children/{childId}")
    suspend fun getChild(@Path("childId") childId: String): ChildResponse

    @Multipart
    @POST("api/children")
    suspend fun createChild(
        @Part("namaLengkap") namaLengkap: RequestBody,
        @Part("jenisKelamin") jenisKelamin: RequestBody,
        @Part("tanggalLahir") tanggalLahir: RequestBody,
        @Part("beratBadan") beratBadan: RequestBody,
        @Part("tinggiBadan") tinggiBadan: RequestBody,
        @Part("jenisUkur") jenisUkur: RequestBody? = null,
        @Part fotoAnak: MultipartBody.Part? = null,
    ): ChildResponse

    @DELETE("api/children/{childId}")
    suspend fun deleteChild(@Path("childId") childId: String): MessageResponse

    @GET("api/children/{childId}/growth")
    suspend fun listGrowthRecords(
        @Path("childId") childId: String,
        @Query("order") order: String = "asc",
    ): GrowthListResponse

    @Multipart
    @POST("api/children/{childId}/growth")
    suspend fun addGrowthRecord(
        @Path("childId") childId: String,
        @Part("tanggal") tanggal: RequestBody,
        @Part("beratBadan") beratBadan: RequestBody,
        @Part("tinggiBadan") tinggiBadan: RequestBody,
        @Part("jenisUkur") jenisUkur: RequestBody? = null,
        @Part fotoAnak: MultipartBody.Part? = null,
    ): GrowthRecordResponse

    @GET("api/forum")
    suspend fun listForumPosts(@Query("search") search: String? = null): ForumListResponse

    @GET("api/forum/bookmarks")
    suspend fun listBookmarkedPosts(): ForumListResponse

    @GET("api/forum/{postId}")
    suspend fun getForumPost(@Path("postId") postId: Int): ForumDetailResponse

    @Multipart
    @POST("api/forum")
    suspend fun createForumPost(
        @Part("isiPesan") isiPesan: RequestBody,
        @Part fotoPesan: MultipartBody.Part? = null,
    ): ForumPostResponse

    @GET("api/forum/{postId}/comments")
    suspend fun listComments(@Path("postId") postId: Int): CommentListResponse

    @Multipart
    @POST("api/forum/{postId}/comments")
    suspend fun createComment(
        @Path("postId") postId: Int,
        @Part("isiComment") isiComment: RequestBody,
        @Part("parentCommentId") parentCommentId: RequestBody? = null,
        @Part fotoComment: MultipartBody.Part? = null,
    ): CommentResponse

    @POST("api/forum/{postId}/bookmark")
    suspend fun toggleBookmark(@Path("postId") postId: Int): BookmarkToggleResponse

    @GET("api/hub")
    suspend fun listHubItems(): HubListResponse

    @GET("api/hub/{hubId}")
    suspend fun getHubDetail(@Path("hubId") hubId: Int): HubDetailResponse

    @Multipart
    @POST("api/hub")
    suspend fun createHubItem(
        @Part("namaBahan") namaBahan: RequestBody,
        @Part("nutrisi") nutrisi: RequestBody,
        @Part fotoBahan: MultipartBody.Part,
    ): HubDetailResponse

    @Multipart
    @PUT("api/hub/{hubId}")
    suspend fun updateHubItem(
        @Path("hubId") hubId: Int,
        @Part("namaBahan") namaBahan: RequestBody,
        @Part fotoBahan: MultipartBody.Part? = null,
    ): HubItemResponse

    @PUT("api/hub/{hubId}/details")
    suspend fun replaceHubDetails(
        @Path("hubId") hubId: Int,
        @Body request: ReplaceHubDetailsRequest,
    ): HubDetailResponse

    @DELETE("api/hub/{hubId}")
    suspend fun deleteHubItem(@Path("hubId") hubId: Int): MessageResponse
}
