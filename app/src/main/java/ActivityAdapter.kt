//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import android.widget.Button
//import android.widget.ImageView
//import android.widget.TextView
//import androidx.recyclerview.widget.RecyclerView
//import com.socially.R // Make sure this import matches your package name
//import de.hdodenhof.circleimageview.CircleImageView
//
//class ActivityAdapter(private val items: List<ActivityItem>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
//
//    // --- ViewHolder Classes ---
//
//    // Old ViewHolders from the "Following" screen
//    class FollowViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val profileImage: CircleImageView = itemView.findViewById(R.id.profile_image)
//        val activityText: TextView = itemView.findViewById(R.id.activity_text)
//    }
//
//    class SinglePostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val profileImage: CircleImageView = itemView.findViewById(R.id.profile_image)
//        val activityText: TextView = itemView.findViewById(R.id.activity_text)
//        val postImage: ImageView = itemView.findViewById(R.id.post_image)
//    }
//
//    class MultiUserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val profileImageBack: CircleImageView = itemView.findViewById(R.id.profile_image_back)
//        val profileImageFront: CircleImageView = itemView.findViewById(R.id.profile_image_front)
//        val activityText: TextView = itemView.findViewById(R.id.activity_text)
//        val postImage: ImageView = itemView.findViewById(R.id.post_image)
//    }
//
//    class MultiPostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val profileImage: CircleImageView = itemView.findViewById(R.id.profile_image)
//        val activityText: TextView = itemView.findViewById(R.id.activity_text)
//        val postImageViews: List<ImageView> = listOf(
//            itemView.findViewById(R.id.post_image_1),
//            itemView.findViewById(R.id.post_image_2),
//            itemView.findViewById(R.id.post_image_3)
//        )
//    }
//
//    // NEW: ViewHolder for the section header ("This Week", etc.)
//    class SectionHeaderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val headerText: TextView = itemView as TextView
//    }
//
//    // NEW: ViewHolder for the follow row with a button
//    class FollowWithButtonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val profileImage: CircleImageView = itemView.findViewById(R.id.profile_image)
//        val activityText: TextView = itemView.findViewById(R.id.activity_text)
////        val actionButton: Button = itemView.findViewById(R.id.action_button)
//    }
//
//    // NEW: ViewHolder for the mention/comment row
//    class MentionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val profileImage: CircleImageView = itemView.findViewById(R.id.profile_image)
//        val postImage: ImageView = itemView.findViewById(R.id.post_image)
//        val activityText: TextView = itemView.findViewById(R.id.activity_text)
////        val commentPreviewText: TextView = itemView.findViewById(R.id.comment_preview_text)
////        val replyButton: TextView = itemView.findViewById(R.id.reply_button)
//    }
//
//
//    // --- Adapter Core Methods ---
//
//    override fun getItemViewType(position: Int): Int {
//        return items[position].type.ordinal
//    }
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
//        return when (viewType) {
//            // Old view types
//            ActivityType.FOLLOW.ordinal -> FollowViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_item_follow, parent, false))
//            ActivityType.SINGLE_POST.ordinal -> SinglePostViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_item_activity, parent, false))
//            ActivityType.MULTI_USER.ordinal -> MultiUserViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_item_multi_user, parent, false))
//            ActivityType.MULTI_POST.ordinal -> MultiPostViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_item_multi_image, parent, false))
//
//            // NEW: Inflate the new layouts for the "You" screen
//            ActivityType.SECTION_HEADER.ordinal -> {
//                SectionHeaderViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_item_section_header, parent, false))
//            }
//            ActivityType.FOLLOW_WITH_BUTTON.ordinal -> {
//                FollowWithButtonViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_item_follow_with_button, parent, false))
//            }
//            ActivityType.MENTION.ordinal -> {
//                MentionViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_item_mention, parent, false))
//            }
//            else -> throw IllegalArgumentException("Invalid view type")
//        }
//    }
//
//    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
//        val currentItem = items[position]
//        when (holder) {
//            // Old bindings
//            is FollowViewHolder -> {
//                currentItem.primaryUserProfileImage?.let { holder.profileImage.setImageResource(it) }
//                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
//            }
//            is SinglePostViewHolder -> {
//                currentItem.primaryUserProfileImage?.let { holder.profileImage.setImageResource(it) }
//                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
//                currentItem.singlePostImage?.let { holder.postImage.setImageResource(it) }
//            }
//            is MultiUserViewHolder -> {
//                currentItem.primaryUserProfileImage?.let { holder.profileImageBack.setImageResource(it) }
//                currentItem.secondaryUserProfileImage?.let { holder.profileImageFront.setImageResource(it) }
//                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
//                currentItem.singlePostImage?.let { holder.postImage.setImageResource(it) }
//            }
//            is MultiPostViewHolder -> {
//                currentItem.primaryUserProfileImage?.let { holder.profileImage.setImageResource(it) }
//                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
//                currentItem.multiplePostImages?.forEachIndexed { index, imageRes ->
//                    if (index < holder.postImageViews.size) {
//                        holder.postImageViews[index].setImageResource(imageRes)
//                    }
//                }
//            }
//
//            // NEW: Bind data to the new ViewHolders
//            is SectionHeaderViewHolder -> {
//                holder.headerText.text = currentItem.activityText
//            }
//            is FollowWithButtonViewHolder -> {
//                currentItem.primaryUserProfileImage?.let { holder.profileImage.setImageResource(it) }
//                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
//                holder.actionButton.text = currentItem.buttonText
//            }
//            is MentionViewHolder -> {
//                currentItem.primaryUserProfileImage?.let { holder.profileImage.setImageResource(it) }
//                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
//                holder.commentPreviewText.text = currentItem.commentPreview
//                currentItem.singlePostImage?.let { holder.postImage.setImageResource(it) }
//            }
//        }
//    }
//
//    override fun getItemCount(): Int = items.size
//}