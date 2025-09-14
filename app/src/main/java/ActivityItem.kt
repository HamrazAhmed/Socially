// This enum helps us easily identify the type of layout we need to use.
enum class ActivityType {
    FOLLOW,          // For list_item_follow.xml
    SINGLE_POST,     // For list_item_activity.xml
    MULTI_USER,      // For list_item_multi_user.xml
    MULTI_POST       // For list_item_multi_image.xml
}

// This data class holds all possible pieces of information for any row type.
// Some fields will be null depending on the ActivityType.
data class ActivityItem(
    val type: ActivityType,
    val primaryUserProfileImage: Int,
    val activityText: String,
    val timestamp: String,

    // Nullable fields that are only used by specific types
    val secondaryUserProfileImage: Int? = null, // Only for MULTI_USER
    val singlePostImage: Int? = null,           // Only for SINGLE_POST and MULTI_USER
    val multiplePostImages: List<Int>? = null   // Only for MULTI_POST
)