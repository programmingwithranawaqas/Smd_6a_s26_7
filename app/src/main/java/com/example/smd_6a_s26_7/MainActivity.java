package com.example.smd_6a_s26_7;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    TabLayout tabLayout;
    ViewPager2 viewPager2;
    ViewPagerAdapter adapter;
    boolean isFirst;
    TabLayoutMediator mediator;

    SharedPreferences sPref;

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
        init();

        if(!sPref.getBoolean("isLogin", false))
        {
            startActivity(new Intent(MainActivity.this, Login.class));
            finish();
        }

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);

                if(isFirst) {
                    TabLayout.Tab tab = tabLayout.getTabAt(position);
                    BadgeDrawable badge = tab.getOrCreateBadge();
                    badge.setNumber(0);
                    badge.setVisible(false);
                }
                else {
                    isFirst = true;
                }


            }
        });
    }

    private void init()
    {
        tabLayout = findViewById(R.id.tablayout);
        viewPager2 = findViewById(R.id.viewpager);
        adapter = new ViewPagerAdapter(this);
        sPref = getSharedPreferences("user", MODE_PRIVATE);

        viewPager2.setAdapter(adapter);

        isFirst = false;
        mediator = new TabLayoutMediator(
                tabLayout,
                viewPager2,
                (tab, position)->{
                    switch (position)
                    {
                        case 0:
                            tab.setText("Chats");
                            tab.setIcon(R.drawable.chats_icon);
                            BadgeDrawable badgeDrawable = tab.getOrCreateBadge();
                            badgeDrawable.setNumber(100);
                            badgeDrawable.setMaxCharacterCount(3);
                            break;
                        case 1:
                            tab.setText("Status");
                            tab.setIcon(R.drawable.status_icon);
                            break;
                        case 2:
                            tab.setText("Calls");
                            BadgeDrawable badgeDrawable1 = tab.getOrCreateBadge();
                            badgeDrawable1.setNumber(9);
                            badgeDrawable1.setMaxCharacterCount(3);
                            tab.setIcon(R.drawable.calls_icon);
                            break;
                    }
                }
        );

        mediator.attach();
    }
}