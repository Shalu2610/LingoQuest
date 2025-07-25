package com.example.lingo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class VideoPlayerActivity1 extends AppCompatActivity {

    private VideoView videoView;
    private ImageButton playButton, pauseButton, rewindButton, forwardButton, backButton;
    private RecyclerView otherVideosRecyclerView;
    private VideoAdapter  videoAdapter;
    private List<Video> videoList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        // Initialize Views
        videoView = findViewById(R.id.videoView);
        playButton = findViewById(R.id.playButton);
        pauseButton = findViewById(R.id.pauseButton);
        rewindButton = findViewById(R.id.rewindButton);
        forwardButton = findViewById(R.id.forwardButton);
        backButton = findViewById(R.id.backButton);
        otherVideosRecyclerView = findViewById(R.id.otherVideosRecyclerView);

        // Get video URI from intent
        String videoUri = getIntent().getStringExtra("videoUri");
        if (videoUri != null) {
            videoView.setVideoURI(Uri.parse(videoUri));
            videoView.start(); // Start video playback automatically
        } else {
            Toast.makeText(this, "Video not found!", Toast.LENGTH_SHORT).show();
        }

        // Video Controls
        playButton.setOnClickListener(v -> videoView.start());
        pauseButton.setOnClickListener(v -> videoView.pause());
        rewindButton.setOnClickListener(v -> {
            int currentPosition = videoView.getCurrentPosition();
            videoView.seekTo(Math.max(currentPosition - 15000, 0));
        });
        forwardButton.setOnClickListener(v -> {
            int currentPosition = videoView.getCurrentPosition();
            int duration = videoView.getDuration();
            videoView.seekTo(Math.min(currentPosition + 15000, duration));
        });

        // Back Button Listener
        backButton.setOnClickListener(v -> onBackPressed());

        // Load Additional Videos
        videoList = new ArrayList<>();
        videoList.add(new Video("Sample Video 1", "android.resource://" + getPackageName() + "/" + R.raw.story_video1));
        videoList.add(new Video("Sample Video 2", "android.resource://" + getPackageName() + "/" + R.raw.story_video2));
        videoList.add(new Video("Sample Video 3", "android.resource://" + getPackageName() + "/" + R.raw.story_video3));

        videoList.add(new Video("Sample Video 4", "android.resource://" + getPackageName() + "/" + R.raw.story_video1));

        // Set up RecyclerView
        videoAdapter = new VideoAdapter(videoList, video -> {
            // Open VideoPlayerActivity when a video is clicked
            Intent intent = new Intent(VideoPlayerActivity1.this, VideoPlayerActivity1.class);
            intent.putExtra("videoUri", video.getUri());
            startActivity(intent);
        });
        otherVideosRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        otherVideosRecyclerView.setAdapter(videoAdapter);
    }
}
