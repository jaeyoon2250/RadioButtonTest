package kr.ac.kopo.radiobuttontest;

import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    RadioGroup rg;
    RadioButton rb1, rb2;
    TextView tv1;
    ImageView iv;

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

        rg = findViewById(R.id.rg);
        rb1 = findViewById(R.id.rb_female);
        rb2 = findViewById(R.id.rb_male);
        tv1 = findViewById(R.id.tv);
        iv = findViewById(R.id.iv);

        rg.setOnCheckedChangeListener(listener);
    }

    RadioGroup.OnCheckedChangeListener listener = new RadioGroup.OnCheckedChangeListener() {
    @Override
        public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
        String result = "";
        int ivRes = 0;
        if (checkedId == rb1.getId()) {
            result = "여성";
            ivRes = R.drawable.woman;
        }
        else {
            result = "남성";
            ivRes = R.drawable.man;
        }

        tv1.setText(result + "을 선택하셨습니다.");
        iv.setImageResource(ivRes);
        }
    };
}