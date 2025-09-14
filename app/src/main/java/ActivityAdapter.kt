import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import de.hdodenhof.circleimageview.CircleImageView

// Note: You'll need to replace 'com.example.yourappname.R' with your actual package name.
import com.socially.R

class ActivityAdapter(private val items: List<ActivityItem>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    // --- View Holder Classes ---
    // We need a different ViewHolder for each of our XML layouts.

    class FollowViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profileImage: CircleImageView = itemView.findViewById(R.id.profile_image)
        val activityText: TextView = itemView.findViewById(R.id.activity_text)
    }

    class SinglePostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profileImage: CircleImageView = itemView.findViewById(R.id.profile_image)
        val activityText: TextView = itemView.findViewById(R.id.activity_text)
        val postImage: ImageView = itemView.findViewById(R.id.post_image)
    }

    class MultiUserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profileImageBack: CircleImageView = itemView.findViewById(R.id.profile_image_back)
        val profileImageFront: CircleImageView = itemView.findViewById(R.id.profile_image_front)
        val activityText: TextView = itemView.findViewById(R.id.activity_text)
        val postImage: ImageView = itemView.findViewById(R.id.post_image)
    }

    // For MultiPostViewHolder, we need to find all the image views.
    // In a real app, you'd do this more dynamically.
    class MultiPostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profileImage: CircleImageView = itemView.findViewById(R.id.profile_image)
        val activityText: TextView = itemView.findViewById(R.id.activity_text)
        val postImageViews: List<ImageView> = listOf(
            itemView.findViewById(R.id.post_image_1), // Make sure you add these IDs to your XML
            itemView.findViewById(R.id.post_image_2), // Make sure you add these IDs to your XML
            itemView.findViewById(R.id.post_image_3)  // Make sure you add these IDs to your XML
        )
    }

    // --- Adapter Core Methods ---

    // This is the "sorting hat". It tells the adapter which layout type to use for a given position.
    override fun getItemViewType(position: Int): Int {
        return items[position].type.ordinal
    }

    // This method is called to create the ViewHolder. It uses the viewType to decide which XML to inflate.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            ActivityType.FOLLOW.ordinal -> {
                val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_follow, parent, false)
                FollowViewHolder(view)
            }
            ActivityType.SINGLE_POST.ordinal -> {
                val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_activity, parent, false)
                SinglePostViewHolder(view)
            }
            ActivityType.MULTI_USER.ordinal -> {
                val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_multi_user, parent, false)
                MultiUserViewHolder(view)
            }
            ActivityType.MULTI_POST.ordinal -> {
                val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_multi_image, parent, false)
                MultiPostViewHolder(view)
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    // This method connects your data to the views in the ViewHolder.
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val currentItem = items[position]
        when (holder) {
            is FollowViewHolder -> {
                holder.profileImage.setImageResource(currentItem.primaryUserProfileImage)
                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
            }
            is SinglePostViewHolder -> {
                holder.profileImage.setImageResource(currentItem.primaryUserProfileImage)
                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
                currentItem.singlePostImage?.let { holder.postImage.setImageResource(it) }
            }
            is MultiUserViewHolder -> {
                holder.profileImageBack.setImageResource(currentItem.primaryUserProfileImage)
                currentItem.secondaryUserProfileImage?.let { holder.profileImageFront.setImageResource(it) }
                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
                currentItem.singlePostImage?.let { holder.postImage.setImageResource(it) }
            }
            is MultiPostViewHolder -> {
                holder.profileImage.setImageResource(currentItem.primaryUserProfileImage)
                holder.activityText.text = "${currentItem.activityText} ${currentItem.timestamp}"
                // Set the images for the multi-post view
                currentItem.multiplePostImages?.forEachIndexed { index, imageRes ->
                    if (index < holder.postImageViews.size) {
                        holder.postImageViews[index].setImageResource(imageRes)
                    }
                }
            }
        }
    }

    override fun getItemCount(): Int = items.size
}