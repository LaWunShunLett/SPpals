package com.example.sppals.Fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.ProgressBar;

import com.example.sppals.Adapter.PostAdapter;
import com.example.sppals.CCA;
import com.example.sppals.Model.Post;
import com.example.sppals.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HomeFragment extends Fragment {
    private RecyclerView recyclerView;
    private PostAdapter postAdapter;
    private List<Post> postLists;

    private List<String> followingList;
    private String selectedCategory = "All"; // Default to show all categories

    ProgressBar progressBar;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setReverseLayout(true);
        linearLayoutManager.setStackFromEnd(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        postLists = new ArrayList<>();
        postAdapter = new PostAdapter(getContext(), postLists);
        recyclerView.setAdapter(postAdapter);

        progressBar = view.findViewById(R.id.progress_circular);

        checkFollowing();

        ImageView optionsMenu = view.findViewById(R.id.filter);
        optionsMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPopupMenu(v);
            }
        });

        // Added OnClickListener to the ImageView
        ImageView ccaButton = view.findViewById(R.id.filter_CCA);
        ccaButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), CCA.class);
                startActivity(intent);
            }
        });

        return view;
    }

    private void showPopupMenu(View view) {
        PopupMenu popupMenu = new PopupMenu(getContext(), view);
        popupMenu.getMenuInflater().inflate(R.menu.post_filter, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.filter_all) {
                    filterPosts("All");
                    return true;
                } else if (itemId == R.id.filter_content) {
                    filterPosts("Content");
                    return true;
                } else if (itemId == R.id.filter_announcement) {
                    filterPosts("Announcement");
                    return true;
                } else if (itemId == R.id.filter_lost_found) {
                    filterPosts("Lost&Found");
                    return true;
                } else if (itemId == R.id.cca) {
                    filterPosts("CCA");
                    return true;
                } else {
                    return false;
                }
            }
        });
        popupMenu.show();
    }

    private void checkFollowing() {
        followingList = new ArrayList<>();

        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("Connect")
                .child(FirebaseAuth.getInstance().getCurrentUser().getUid())
                .child("connecting");

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                followingList.clear();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    followingList.add(snapshot.getKey());
                }
                readPosts();
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
            }
        });
    }

    private void readPosts() {
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("Posts");

        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                postLists.clear();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Post post = snapshot.getValue(Post.class);
                    if (post != null) {
                        boolean isLostAndFoundOrAnnouncement = "Lost&Found".equals(post.getCategory()) || "Announcement".equals(post.getCategory()) || "CCA".equals(post.getCategory());
                        boolean isConnected = followingList.contains(post.getPublisher());

                        if (isLostAndFoundOrAnnouncement || isConnected) {
                            if (selectedCategory.equals("All")) {
                                postLists.add(post);
                            } else {
                                String category = post.getCategory();
                                String description = post.getDescription();
                                if (selectedCategory.equals("Content") && (category == null || category.equals("Content"))) {
                                    postLists.add(post);
                                } else if (selectedCategory.equals("Announcement") && "Announcement".equals(category)) {
                                    postLists.add(post);
                                } else if (selectedCategory.equals("Lost&Found") && "Lost&Found".equals(category)) {
                                    postLists.add(post);
                                } else if (selectedCategory.equals("CCA") && "CCA".equals(category)) {
                                    postLists.add(post);
                                }
                            }
                        }
                    }
                }

                // Shuffle the post list to randomize the order
                Collections.shuffle(postLists);

                postAdapter.notifyDataSetChanged();
                progressBar.setVisibility(View.GONE);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                // Handle error
            }
        });
    }

    private void filterPosts(String category) {
        selectedCategory = category;
        readPosts();
    }
}