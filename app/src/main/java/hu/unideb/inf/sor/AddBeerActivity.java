package hu.unideb.inf.sor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import androidx.appcompat.app.AppCompatActivity;

public class AddBeerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_beer);

        EditText etName = findViewById(R.id.etBeerName);
        RatingBar rbRating = findViewById(R.id.ratingBar);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            float rating = rbRating.getRating();

            if (!name.isEmpty()) {
                Beer beer = new Beer(name, rating);
                Intent resultIntent = new Intent();
                resultIntent.putExtra("beer", beer);
                setResult(RESULT_OK, resultIntent);
                finish(); // Bezárja ezt az "ablakot"
            }
        });
    }
}