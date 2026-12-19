package edu.uol.studentcounter;

import android.app.Application;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.firestore.FirebaseFirestore;

public class StudentCounterApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        if (BuildConfig.USE_FIRESTORE_EMULATOR) {
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setProjectId("demo-student-counter")
                    .setApplicationId("1:1234567890:android:0000000000000000")
                    .setApiKey("demo-only")
                    .build();
            FirebaseApp.initializeApp(this, options);
            FirebaseFirestore.getInstance().useEmulator("10.0.2.2", 8080);
        }
    }
}
