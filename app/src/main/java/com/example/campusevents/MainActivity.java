
package com.example.campusevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    static final String VENUE_NAME = "National University Manila";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);
                    return insets;
                });

        // TODO 3: Get input fields
        EditText eventInput = findViewById(R.id.eventInput);
        EditText seatInput = findViewById(R.id.seatInput);

        findViewById(R.id.openDetails).setOnClickListener(v -> {

            // TODO 4: Read and validate event title
            String title = eventInput.getText()
                    .toString().trim();

            if (title.isEmpty()) {
                eventInput.setError("Enter an event title");
                return;
            }

            // TODO 5: Read and validate seat count
            String seatsText = seatInput.getText()
                    .toString().trim();

            int seats;

            try {
                seats = Integer.parseInt(seatsText);

                if (seats < 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {
                seatInput.setError(
                        "Enter a whole number of 0 or more");
                return;
            }

            // TODO 6: Create explicit Intent and add extras
            Intent intent = new Intent(
                    MainActivity.this,
                    EventDetailsActivity.class);

            intent.putExtra(IntentKeys.TITLE, title);
            intent.putExtra(IntentKeys.SEATS, seats);
            intent.putExtra(IntentKeys.VENUE, VENUE_NAME);

            // TODO 7: Start destination Activity
            startActivity(intent);
        });
    }
}
