package com.socially


import ActivityAdapter
import ActivityItem
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.socially.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feed)

        // --- START: Your RecyclerView setup code ---

        // 1. Find the RecyclerView in our layout
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        // 2. Create the exact data list by calling the function
        val exactDataList = createDummyData()

        // 3. Create an instance of our adapter
        val adapter = ActivityAdapter(exactDataList)

        // 4. Set the adapter and a layout manager on the RecyclerView
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // --- END: Your RecyclerView setup code ---
    }

    // --- PASTE THE EXACT DATA FUNCTION HERE ---
    private fun createDummyData(): List<ActivityItem> {
        return listOf(
            ActivityItem(
                type = ActivityType.MULTI_POST,
                primaryUserProfileImage = R.drawable.profilepic,
                activityText = "karennne liked 3 posts.",
                timestamp = "3h",
                multiplePostImages = listOf(R.drawable.profilepic, R.drawable.profilepic, R.drawable.profilepic)
            ),
            ActivityItem(
                type = ActivityType.MULTI_USER,
                primaryUserProfileImage = R.drawable.profilepic,
                secondaryUserProfileImage = R.drawable.profilepic,
                activityText = "kiero_d, zackjohn and craig_love liked joshua_l photo.",
                timestamp = "3h",
                singlePostImage = R.drawable.profilepic
            ),
            ActivityItem(
                type = ActivityType.FOLLOW,
                primaryUserProfileImage = R.drawable.profilepic,
                activityText = "kiero_d started following craig_love.",
                timestamp = "3h"
            ),
            ActivityItem(
                type = ActivityType.MULTI_POST,
                primaryUserProfileImage = R.drawable.profilepic,
                activityText = "craig_love liked 8 posts.",
                timestamp = "3h",
                multiplePostImages = listOf(R.drawable.profilepic, R.drawable.mother, R.drawable.mother
                )
            ),
            ActivityItem(
                type = ActivityType.MULTI_USER,
                primaryUserProfileImage = R.drawable.mother,
                secondaryUserProfileImage = R.drawable.profilepic,
                activityText = "maxjacobson and zackjohn liked mis_potter's post.",
                timestamp = "3h",
                singlePostImage = R.drawable.mother
            ),
            ActivityItem(
                type = ActivityType.MULTI_USER,
                primaryUserProfileImage = R.drawable.profilepic,
                secondaryUserProfileImage = R.drawable.mother,
                activityText = "maxjacobson and craig_love liked martini_rond's post.",
                timestamp = "3h",
                singlePostImage = R.drawable.profilepic
            ),
            ActivityItem(
                type = ActivityType.SINGLE_POST,
                primaryUserProfileImage = R.drawable.mother,
                activityText = "karennne liked martini_rond's comment: @martini_rond Nice!",
                timestamp = "3h",
                singlePostImage = R.drawable.mother
            ),
            ActivityItem(
                type = ActivityType.MULTI_POST,
                primaryUserProfileImage = R.drawable.profilepic,
                activityText = "maxjacobson liked 3 posts.",
                timestamp = "3h",
                multiplePostImages = listOf(R.drawable.profilepic, R.drawable.mother, R.drawable.mother
                )
            )
        )
    }
}