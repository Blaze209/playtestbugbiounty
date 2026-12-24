package A4;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: compiled from: VendorIdentifier.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static String a(Context context) {
        SharedPreferences sharedPreferencesA = p252q2.b.a(context);
        String string = sharedPreferencesA.getString("TRUSTKIT_VENDOR_ID", "");
        if (!string.equals("")) {
            return string;
        }
        a.a("Generating new vendor identifier...");
        String string2 = UUID.randomUUID().toString();
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        editorEdit.putString("TRUSTKIT_VENDOR_ID", string2);
        editorEdit.apply();
        return string2;
    }
}
