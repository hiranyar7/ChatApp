package com.example.simplechat.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.simplechat.R;
import com.example.simplechat.adapters.MessageAdapter;
import com.example.simplechat.models.Message;

import java.util.ArrayList;

public class ChatActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText edtMessage;
    ImageView btnSend;

    ArrayList<Message> messages;
    MessageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        recyclerView = findViewById(R.id.recyclerView);
        edtMessage = findViewById(R.id.edtMessage);
        btnSend = findViewById(R.id.btnSend);

        messages = new ArrayList<>();
        adapter = new MessageAdapter(messages);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnSend.setOnClickListener(v -> {
            String text = edtMessage.getText().toString();

            if (!text.isEmpty()) {
                messages.add(new Message(text, true));
                adapter.notifyItemInserted(messages.size() - 1);
                edtMessage.setText("");
            }
        });
    }
}
