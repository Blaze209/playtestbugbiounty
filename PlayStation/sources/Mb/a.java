package Mb;

import Ob.o;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: NpSharedPreferencesManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5997a = "NpSharedPreferencesManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<String, b> f5998b = new HashMap<>();

    private static File a(Context context, String str) {
        return b(new File(context.getNoBackupFilesDir(), "prefs"), str + ".dat");
    }

    private static File b(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator.");
    }

    private static boolean c(Context context, String str, int i10, b bVar) {
        String str2 = f5997a;
        o.o(str2, "Migration started. name=%s", str);
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, i10);
        Map<String, ?> all = sharedPreferences.getAll();
        if (all.isEmpty() && bVar.i()) {
            o.o(str2, "Migration unnecessary. name=%s", str);
            return true;
        }
        boolean zE = e(bVar, all);
        if (!zE) {
            o.i(str2, "Failed to migrate to no-backup preferences. name=%s", str);
        }
        if (!d(sharedPreferences)) {
            o.i(str2, "Failed to cleanup of pre-migration preferences. name=%s", str);
        }
        o.o(str2, "Migration terminated. name=%s, succeeded=%b", str, Boolean.valueOf(zE));
        return zE;
    }

    private static boolean d(SharedPreferences sharedPreferences) {
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            return editorEdit.commit();
        } catch (Throwable th) {
            o.i(f5997a, "Catch a throwable. t=%s, msg=%s", th.getClass().getSimpleName(), th.getMessage());
            return false;
        }
    }

    private static boolean e(SharedPreferences sharedPreferences, Map<String, ?> map) {
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    editorEdit.putString(key, (String) value);
                } else if (value instanceof Set) {
                    editorEdit.putStringSet(key, (Set) value);
                } else if (value instanceof Integer) {
                    editorEdit.putInt(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    editorEdit.putLong(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    editorEdit.putFloat(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                } else if (value == null) {
                    o.i(f5997a, "Ignore null value. key=%s", key);
                } else {
                    o.i(f5997a, "Ignore unsupported type value. key=%s, type=%s", key, value.getClass().getSimpleName());
                }
            }
            return editorEdit.commit();
        } catch (Throwable th) {
            o.i(f5997a, "Catch a throwable. t=%s, msg=%s", th.getClass().getSimpleName(), th.getMessage());
            return false;
        }
    }

    public static SharedPreferences f(Context context, String str, int i10) {
        b bVar;
        HashMap<String, b> map = f5998b;
        synchronized (map) {
            try {
                bVar = map.get(str);
                if (bVar == null) {
                    b bVar2 = new b(a(context, str));
                    map.put(str, bVar2);
                    if (bVar2.i()) {
                        c(context, str, i10, bVar2);
                    }
                    bVar = bVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }
}
