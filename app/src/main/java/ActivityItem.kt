// This enum helps us easily identify the type of layout we need to use.
enum class ActivityType {
    // Types from the "Following" screen
    FOLLOW,
    SINGLE_POST,
    MULTI_USER,
    MULTI_POST,

    // NEW types for the "You" screen
    SECTION_HEADER,
    FOLLOW_WITH_BUTTON,
    MENTION
}

// This data class holds all possible pieces of information for any row type.
data class ActivityItem(
    val type: ActivityType,
    val activityText: String,

    // Most rows will have these, but they can be null
    val primaryUserProfileImage: Int? = null,
    val timestamp: String? = null,

    // Fields for specific types
    val secondaryUserProfileImage: Int? = null, // For MULTI_USER
    val singlePostImage: Int? = null,           // For SINGLE_POST, MULTI_USER, MENTION
    val multiplePostImages: List<Int>? = null,  // For MULTI_POST
    val commentPreview: String? = null,         // For MENTION
    val buttonText: String? = null              // For FOLLOW_WITH_BUTTON
)