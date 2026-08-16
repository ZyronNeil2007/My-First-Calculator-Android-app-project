package com.example.myfirstappproject;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    // ── Calculator state ─────────────────────────────────────────────────────
    private TextView display, formulaDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = Double.NaN;
    private DecimalFormat decimalFormat = new DecimalFormat("#.##########");

    // ── Easter egg #2 — in-card video ────────────────────────────────────────
    private CardView displayCard;
    private LinearLayout displayTextContainer;
    private VideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ── macOS 26 edge-to-edge: extend layout behind status bar ───────────
        ConstraintLayout calcContainer = findViewById(R.id.calc_container);
        calcContainer.setOnApplyWindowInsetsListener((v, insets) -> {
            int statusBarHeight = insets.getInsets(WindowInsets.Type.statusBars()).top;
            v.setPadding(
                    v.getPaddingLeft(),
                    statusBarHeight + (int)(36 * getResources().getDisplayMetrics().density),
                    v.getPaddingRight(),
                    v.getPaddingBottom()
            );
            return insets;
        });
        calcContainer.requestApplyInsets();

        // ── Bind display views ────────────────────────────────────────────────
        formulaDisplay       = findViewById(R.id.formula_display);
        display              = findViewById(R.id.display);
        displayCard          = findViewById(R.id.display_card);
        displayTextContainer = findViewById(R.id.display_text_container);
        videoView            = findViewById(R.id.video_view);

        // Tap the display card while video is playing → dismiss
        displayCard.setOnClickListener(v -> {
            if (videoView.getVisibility() == View.VISIBLE) {
                dismissVideo();
            }
        });

        // ── Number & dot buttons ──────────────────────────────────────────────
        int[] numberButtons = {
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9, R.id.btn_dot
        };

        View.OnClickListener numberClickListener = v -> {
            Button b = (Button) v;
            String text = b.getText().toString();

            if (text.equals(".") && currentInput.contains(".")) return;

            currentInput += text;
            display.setText(currentInput);

            if (!Double.isNaN(firstValue)) {
                formulaDisplay.setText(
                    decimalFormat.format(firstValue) + " " + operator + " " + currentInput);
            }
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberClickListener);
        }

        // ── Operator buttons ──────────────────────────────────────────────────
        findViewById(R.id.btn_add).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btn_sub).setOnClickListener(v -> setOperator("−"));
        findViewById(R.id.btn_mul).setOnClickListener(v -> setOperator("×"));
        findViewById(R.id.btn_div).setOnClickListener(v -> setOperator("÷"));

        // ── Percent button ────────────────────────────────────────────────────
        findViewById(R.id.btn_percent).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double value = Double.parseDouble(currentInput) / 100;
                currentInput = decimalFormat.format(value);
                display.setText(currentInput);
                if (!Double.isNaN(firstValue)) {
                    formulaDisplay.setText(
                        decimalFormat.format(firstValue) + " " + operator + " " + currentInput);
                }
            }
        });

        // ── Clear button ──────────────────────────────────────────────────────
        // If the easter egg video is playing, C stops it and restores the
        // calculator. Otherwise it just does a normal clear.
        findViewById(R.id.btn_clear).setOnClickListener(v -> {
            if (videoView.getVisibility() == View.VISIBLE) {
                dismissVideo(); // already resets state + restores display
            } else {
                currentInput = "";
                firstValue   = Double.NaN;
                operator     = "";
                display.setText("0");
                formulaDisplay.setText("");
            }
        });

        // ── Backspace button ──────────────────────────────────────────────────
        findViewById(R.id.btn_back).setOnClickListener(v -> {
            if (currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                display.setText(currentInput.isEmpty() ? "0" : currentInput);

                if (!Double.isNaN(firstValue)) {
                    if (currentInput.isEmpty()) {
                        formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator);
                    } else {
                        formulaDisplay.setText(
                            decimalFormat.format(firstValue) + " " + operator + " " + currentInput);
                    }
                }
            }
        });

        // ── Equals button ─────────────────────────────────────────────────────
        findViewById(R.id.btn_equal).setOnClickListener(v -> calculate());
    }

    // ════════════════════════════════════════════════════════════════════════
    // Calculator logic
    // ════════════════════════════════════════════════════════════════════════

    private void setOperator(String op) {
        if (!currentInput.isEmpty()) {
            if (!Double.isNaN(firstValue)) {
                intermediateCalculate();
            } else {
                firstValue = Double.parseDouble(currentInput);
            }
            operator = op;
            formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator);
            currentInput = "";
        } else if (!Double.isNaN(firstValue)) {
            operator = op;
            formulaDisplay.setText(decimalFormat.format(firstValue) + " " + operator);
        }
    }

    private void intermediateCalculate() {
        if (!Double.isNaN(firstValue) && !currentInput.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);
            firstValue = performOperation(firstValue, secondValue, operator);
            display.setText(decimalFormat.format(firstValue));
        }
    }

    private void calculate() {
        if (!Double.isNaN(firstValue) && !currentInput.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);

            // ── Easter Egg #1: 1 + 1 = "PA BABY PO" ─────────────────────────
            if (firstValue == 1 && secondValue == 1 && operator.equals("+")) {
                formulaDisplay.setText("1 + 1 =");
                display.setText("PA BABY PO");
                currentInput = "";
                firstValue   = Double.NaN;
                operator     = "";
                return;
            }

            // ── Easter Egg #2: 6 + 7 = play video inside the display card ────
            if (firstValue == 6 && secondValue == 7 && operator.equals("+")) {
                formulaDisplay.setText("6 + 7 =");
                display.setText("▶");
                currentInput = "";
                firstValue   = Double.NaN;
                operator     = "";
                playEasterEggVideo();
                return;
            }

            // ── Normal calculation ────────────────────────────────────────────
            double result = performOperation(firstValue, secondValue, operator);

            if (Double.isNaN(result)) {
                display.setText("Error");
                currentInput = "";
                firstValue   = Double.NaN;
                formulaDisplay.setText("");
            } else {
                String resultStr = decimalFormat.format(result);
                formulaDisplay.setText(
                    decimalFormat.format(firstValue) + " " + operator
                    + " " + decimalFormat.format(secondValue) + " =");
                display.setText(resultStr);
                currentInput = resultStr;
                firstValue   = Double.NaN;
                operator     = "";
            }
        }
    }

    private double performOperation(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "−": return a - b;
            case "×": return a * b;
            case "÷": return b != 0 ? a / b : Double.NaN;
            default:  return b;
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // Easter Egg #2 — video inside the display glass card
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Hides the text content, shows the VideoView inside the glass card,
     * and plays res/raw/easter_67.mp4. Tap the card to dismiss.
     */
    private void playEasterEggVideo() {
        Uri videoUri = Uri.parse(
            "android.resource://" + getPackageName() + "/" + R.raw.easter_67);

        videoView.setVideoURI(videoUri);

        // No MediaController — hides all play/pause/seek UI
        videoView.setMediaController(null);

        // Loop forever until the user interacts
        videoView.setOnPreparedListener(mp -> mp.setLooping(true));

        // Swap: hide text, show video — both live inside the same CardView
        displayTextContainer.setVisibility(View.GONE);
        videoView.setVisibility(View.VISIBLE);

        videoView.start();
    }

    /**
     * Stops playback, restores the text content inside the card,
     * and resets calculator state.
     */
    private void dismissVideo() {
        if (videoView.isPlaying()) {
            videoView.stopPlayback();
        }

        // Swap back: hide video, show text
        videoView.setVisibility(View.GONE);
        displayTextContainer.setVisibility(View.VISIBLE);

        // Reset display
        display.setText("0");
        formulaDisplay.setText("");
        currentInput = "";
        firstValue   = Double.NaN;
        operator     = "";
    }

    // ════════════════════════════════════════════════════════════════════════
    // Lifecycle — pause/release video properly
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Any touch anywhere on screen while the video is visible
     * instantly stops it and returns to normal calculator.
     * The touch is consumed so no button fires accidentally.
     */
    @Override
    public boolean dispatchTouchEvent(android.view.MotionEvent ev) {
        if (ev.getAction() == android.view.MotionEvent.ACTION_DOWN
                && videoView != null
                && videoView.getVisibility() == View.VISIBLE) {
            dismissVideo();
            return true; // consume — don't pass to buttons
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}
