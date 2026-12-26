package com.example.task17_2026_alertdialog;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

/**
 * המחלקה הראשית של אפליקציית תיבות הדו-שיח (AlertDialog).
 * מממשת מסך עם חמישה כפתורים, כאשר כל כפתור מפעיל תיבת דו-שיח שונה
 * בהתאם לדרישות התרגיל, באמצעות מאזין לחיצות מרכזי אחד ובנאי דיאלוג יחיד.
 */
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    LinearLayout mainLayout;
    Button btn1, btn2, btn3, btn4, btn5;

    AlertDialog.Builder adb;

    /**
     * מתודת האתחול של המסך.
     * טוענת את קובץ הפריסה (XML), מקשרת את רכיבי הממשק למשתנים,
     * ומחברת את כל חמשת הכפתורים למאזין הלחיצות המרכזי.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.main);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);

        btn1.setOnClickListener(this);
        btn2.setOnClickListener(this);
        btn3.setOnClickListener(this);
        btn4.setOnClickListener(this);
        btn5.setOnClickListener(this);
    }

    /**
     * מאזין לחיצות מרכזי המטפל בכל חמשת הכפתורים במסך.
     * מזהה את הכפתור שנלחץ לפי ה-ID שלו וקורא למתודה המתאימה להצגת תיבת הדו-שיח.
     *
     * @param view רכיב הכפתור שעליו לחץ המשתמש.
     */
    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.btn1) {
            showDialog1();
        } else if (id == R.id.btn2) {
            showDialog2();
        } else if (id == R.id.btn3) {
            showDialog3();
        } else if (id == R.id.btn4) {
            showDialog4();
        } else if (id == R.id.btn5) {
            showDialog5();
        }
    }

    /**
     * מציגה תיבת דו-שיח ראשונה: הודעה טקסטואלית בלבד ללא איור וללא לחצנים.
     */
    private void showDialog1() {
        adb = new AlertDialog.Builder(this);

        adb.setTitle("הודעה");
        adb.setMessage("זוהי תיבת דו-שיח של הודעה בלבד.");
        adb.create().show();
    }

    /**
     * מציגה תיבת דו-שיח שנייה: הודעה טקסטואלית הכוללת איור (אייקון) וללא לחצנים.
     */
    private void showDialog2() {
        adb = new AlertDialog.Builder(this);

        adb.setTitle("הודעה עם איור");
        adb.setMessage("זוהי תיבת דו-שיח של הודעה הכוללת איור.");
        adb.setIcon(android.R.drawable.ic_dialog_info);
        adb.create().show();

    }

    /**
     * מציגה תיבת דו-שיח שלישית: הודעה הכוללת איור ולחצן אחד לסגירת ההודעה.
     */
    private void showDialog3() {
        adb = new AlertDialog.Builder(this);

        adb.setTitle("הודעה עם כפתור סגירה");
        adb.setMessage("זוהי תיבת דו-שיח עם איור וכפתור לסגירת ההודעה.");
        adb.setIcon(android.R.drawable.ic_dialog_alert);

        adb.setPositiveButton("סגור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                dialog.cancel();
            }
        });
        adb.create().show();
    }

    /**
     * מציגה תיבת דו-שיח רביעית: הודעה להחלפת צבע הרקע עם שני לחצנים:
     * לחצן להחלפת רקע המסך לצבע אקראי, ולחצן לסגירת ההודעה.
     */
    private void showDialog4() {
        adb = new AlertDialog.Builder(this);

        adb.setTitle("החלפת צבע רקע");
        adb.setMessage("לחץ כדי לשנות את צבע הרקע לצבע אקראי:");

        adb.setPositiveButton("החלף צבע", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                setRandomBackgroundColor();
            }
        });
        adb.setNegativeButton("סגור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        adb.create().show();
    }

    /**
     * מציגה תיבת דו-שיח חמישית: הודעה לניהול צבע הרקע עם שלושה לחצנים:
     * לחצן להחלפת רקע המסך לצבע אקראי, לחצן לאיפוס הרקע ללבן, ולחצן לסגירת ההודעה.
     */
    private void showDialog5() {
        adb = new AlertDialog.Builder(this);

        adb.setTitle("ניהול צבע רקע");
        adb.setMessage("בחר פעולה לשינוי צבע הרקע במסך:");

        adb.setPositiveButton("צבע אקראי", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                setRandomBackgroundColor();
            }
        });
        adb.setNeutralButton("איפוס ללבן", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                mainLayout.setBackgroundColor(Color.WHITE);
            }
        });
        adb.setNegativeButton("סגור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        adb.create().show();
    }

    /**
     * מגרילה צבע ARGB אקראי מלא (אטימות 255) ומגדירה אותו כצבע הרקע של הפריסה הראשית.
     */
    private void setRandomBackgroundColor() {
        int color = Color.argb(255, (int) (Math.random() * 256), (int) (Math.random() * 256), (int) (Math.random() * 256));
        mainLayout.setBackgroundColor(color);
    }
}