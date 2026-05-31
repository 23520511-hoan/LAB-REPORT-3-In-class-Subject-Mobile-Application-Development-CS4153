package com.hoan.viewholder;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);

        // Add data y chang ảnh thầy cho
        List<User> userList = new ArrayList<>();
        userList.add(new User("Harry", "San Diego"));
        userList.add(new User("Marla", "San Francisco"));
        userList.add(new User("Sarah", "San Marco"));

        CustomAdapter adapter = new CustomAdapter(this, R.layout.list_item, userList);
        listView.setAdapter(adapter);
    }
}