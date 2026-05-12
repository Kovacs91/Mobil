package hu.unideb.inf.sor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Beer> beerList = new ArrayList<>();
    private ArrayAdapter<Beer> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.beerListView);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, beerList);
        listView.setAdapter(adapter);

        Button btnAdd = findViewById(R.id.btnAddBeer);
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddBeerActivity.class);
            startActivityForResult(intent, 1);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            Beer newBeer = (Beer) data.getSerializableExtra("beer");
            beerList.add(newBeer);
            adapter.notifyDataSetChanged();
        }
    }
}