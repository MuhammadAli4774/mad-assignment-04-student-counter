package edu.uol.studentcounter;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.Source;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

final class StudentStore {
    private final FirebaseFirestore firestore = FirebaseFirestore.getInstance();
    private final CollectionReference students = firestore.collection("students");
    private final DocumentReference counter = firestore.collection("counters").document("students");

    Task<String> save(String name, String section) {
        return firestore.runTransaction(transaction -> {
            DocumentSnapshot counterSnapshot = transaction.get(counter);
            Long nextNumber = counterSnapshot.exists() ? counterSnapshot.getLong("nextNumber") : Long.valueOf(1);
            if (nextNumber == null || nextNumber < 1 || nextNumber == Long.MAX_VALUE) {
                throw new FirebaseFirestoreException("The student counter is invalid.",
                        FirebaseFirestoreException.Code.FAILED_PRECONDITION);
            }

            String studentId = String.format(Locale.US, "Student-%02d", nextNumber);
            DocumentReference studentReference = students.document(studentId);
            if (transaction.get(studentReference).exists()) {
                throw new FirebaseFirestoreException("The student ID already exists.",
                        FirebaseFirestoreException.Code.FAILED_PRECONDITION);
            }

            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);
            student.put("sequence", nextNumber);

            transaction.set(studentReference, student);
            transaction.set(counter, Collections.singletonMap("nextNumber", nextNumber + 1));
            return studentId;
        });
    }

    Task<QuerySnapshot> load() {
        return students.orderBy("sequence").get(Source.SERVER);
    }
}
