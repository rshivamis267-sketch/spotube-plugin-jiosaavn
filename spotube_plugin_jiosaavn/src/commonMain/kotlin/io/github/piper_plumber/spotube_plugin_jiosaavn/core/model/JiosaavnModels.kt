object SongListOrEmptyStringSerializer :
    kotlinx.serialization.json.JsonTransformingSerializer<List<Song>>(
        kotlinx.serialization.builtins.ListSerializer(Song.serializer())
    ) {
    override fun transformDeserialize(
        element: kotlinx.serialization.json.JsonElement
    ): kotlinx.serialization.json.JsonElement {
        return if (element is kotlinx.serialization.json.JsonArray) {
            element
        } else {
            kotlinx.serialization.json.JsonArray(emptyList())
        }
    }
}

@Serializable
data class PlaylistDetails(
    @SerialName("id")
    val id: String = "",
    @SerialName("title")
    val title: String = "",
    @SerialName("subtitle")
    val subtitle: String = "",
    @SerialName("header_desc")
    val headerDesc: String = "",
    @SerialName("type")
    val type: String = "",
    @SerialName("perma_url")
    val permaUrl: String = "",
    @SerialName("image")
    val image: String = "",
    @SerialName("language")
    val language: String = "",
    @SerialName("year")
    val year: String? = null,
    @SerialName("play_count")
    val playCount: String? = null,
    @SerialName("explicit_content")
    val explicitContent: String = "",
    @SerialName("list_count")
    val listCount: String = "0",
    @SerialName("list_type")
    val listType: String = "",
    @SerialName("list")
    @Serializable(with = SongListOrEmptyStringSerializer::class)
    val list: List<Song> = emptyList(),
    @SerialName("more_info")
    val moreInfo: PlaylistDetailsMoreInfo,
)
