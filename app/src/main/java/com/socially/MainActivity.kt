package com.socially

// These are the corrected, full "addresses" for your other files
//import ActivityAdapter
import ActivityItem
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feed)

        // --- Your RecyclerView setup code ---

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        // We call the new function to get the data for the "You" feed
        val exactDataList = createYouActivityData()

       // val adapter = ActivityAdapter(exactDataList)
//        recyclerView.adapter = adapter
//        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    // This function now creates the data for the "You" screen
    private fun createYouActivityData(): List<ActivityItem> {
        return listOf(
            ActivityItem(
                type = ActivityType.SECTION_HEADER,
                activityText = "This Week"
            ),
            ActivityItem(
                type = ActivityType.SINGLE_POST,
                primaryUserProfileImage = R.drawable.profilepic,
                activityText = "karennne liked your photo.",
                timestamp = "1h",
                singlePostImage = R.drawable.mother
            ),
            ActivityItem(
                type = ActivityType.MULTI_USER,
                primaryUserProfileImage = R.drawable.profilepic,
                secondaryUserProfileImage = R.drawable.mother,
                activityText = "kiero_d, zackjohn and 26 others liked your photo.",
                timestamp = "3h",
                singlePostImage = R.drawable.profilepic
            ),
            ActivityItem(
                type = ActivityType.MENTION,
                primaryUserProfileImage = R.drawable.mother,
                activityText = "craig_love mentioned you in a comment:",
                timestamp = "2d",
                commentPreview = "@jacob_w exactly..",
                singlePostImage = R.drawable.profilepic
            ),
            ActivityItem(
                type = ActivityType.FOLLOW_WITH_BUTTON,
                primaryUserProfileImage = R.drawable.profilepic,
                activityText = "martini_rond started following you.",
                timestamp = "3d",
                buttonText = "Message"
            ),
            ActivityItem(
                type = ActivityType.FOLLOW_WITH_BUTTON,
                primaryUserProfileImage = R.drawable.mother,
                activityText = "mis_potter started following you.",
                timestamp = "3d",
                buttonText = "Follow"
            )
        )
    }
}