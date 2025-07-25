package com.example.lingo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class StoryActivity2 extends AppCompatActivity {

    private RecyclerView videoRecyclerView;
    private VideoAdapter videoAdapter;
    private List<Video> videoList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story2);

        // Find the back button and set a click listener
        TextView backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to HomeActivity
                Intent intent = new Intent(StoryActivity2.this, HomeActivity2.class);
                startActivity(intent);
                finish(); // Optional: finish the current activity to prevent back navigation to MainActivity
            }
        });

        videoRecyclerView = findViewById(R.id.videoRecyclerView);
        videoRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize video list
        videoList = new ArrayList<>();
        videoList.add(new Video("Sample Video 1", "android.resource://" + getPackageName() + "/" + R.raw.story_video1));
        videoList.add(new Video("Sample Video 2", "android.resource://" + getPackageName() + "/" + R.raw.story_video2));
        videoList.add(new Video("Sample Video 3", "android.resource://" + getPackageName() + "/" + R.raw.story_video3));
        videoList.add(new Video("Sample Video 4", "android.resource://" + getPackageName() + "/" + R.raw.story_video1));
        videoList.add(new Video("Sample Video 5", "android.resource://" + getPackageName() + "/" + R.raw.story_video3));
        // Set up adapter
        videoAdapter = new VideoAdapter(videoList, video -> {
            // Open VideoPlayerActivity when a video is clicked
            Intent intent = new Intent(StoryActivity2.this, VideoPlayerActivity.class);
            intent.putExtra("videoUri", video.getUri());
            startActivity(intent);
        });

        videoRecyclerView.setAdapter(videoAdapter);
    }
}
