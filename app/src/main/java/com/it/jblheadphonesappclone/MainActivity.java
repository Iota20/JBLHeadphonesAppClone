package com.it.jblheadphonesappclone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.imageview.ShapeableImageView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<Headphone> headphoneList;
    private ProductAdapter adapter;

    private Headphone headphone1;
    private Headphone headphone2;

    private ImageView infoButton;

    private final ActivityResultLauncher<Intent> detailsLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Headphone updatedHeadphone = (Headphone) result.getData().getSerializableExtra("updatedHeadphone");
                    if (updatedHeadphone != null) {
                        for (int i = 0; i < headphoneList.size(); i++) {
                            if (headphoneList.get(i).getName().equals(updatedHeadphone.getName())) {
                                headphoneList.set(i, updatedHeadphone);
                                adapter.notifyItemChanged(i); // This refreshes the specific item in the list
                                break;
                            }
                        }
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        headphoneList = new ArrayList<>();

        // Initialize headphones
        headphone1 = new Headphone("JBL Tune 760NC", Headphone.ProductType.HEADPHONES, R.drawable.ic_sevensixtync);
        headphone1.setAncLevel(5);
        headphone1.setAmbientAwareLevel(3);
        headphone1.setHeadphoneBattery(85);

        headphone2 = new Headphone("JBL Live Pro 2", Headphone.ProductType.EARBUDS, R.drawable.ic_liveprotwo);
        headphone2.setAncLevel(7);
        headphone2.setAmbientAwareLevel(4);
        headphone2.setLeftBattery(90);
        headphone2.setRightBattery(90);
        headphone2.setCaseBattery(50);

        headphoneList.add(headphone1);
        headphoneList.add(headphone2);

        RecyclerView recyclerView = findViewById(R.id.productRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(headphoneList, headphone -> openDetails(headphone));
        recyclerView.setAdapter(adapter);

        infoButton = findViewById(R.id.infoButton);
        infoButton.setOnClickListener(v -> openInfo());
    }


    private void openDetails(Headphone headphone) {
        Intent intent = new Intent(MainActivity.this, ProductDetailsActivity.class);
        intent.putExtra("headphone", headphone);
        detailsLauncher.launch(intent);
    }

    private void openInfo() {
        Intent intent = new Intent(MainActivity.this, InfoActivity.class);
        startActivity(intent);
    }
}

