package com.playstation.persistent;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: PersistentDataManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f29511c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, SharedPreferences> f29513b;

    a(Context context) {
        HashMap<String, SharedPreferences> map = new HashMap<>();
        this.f29513b = map;
        this.f29512a = context;
        map.put("PersistentData", context.getSharedPreferences("PersistentData", 0));
    }

    public static synchronized a e(Context context) {
        try {
            if (f29511c == null) {
                f29511c = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f29511c;
    }

    private SharedPreferences h(String str) {
        if (str == null) {
            str = "PersistentData";
        }
        if (!this.f29513b.containsKey(str)) {
            this.f29513b.put(str, this.f29512a.getSharedPreferences(str, 0));
        }
        return this.f29513b.get(str);
    }

    public Boolean a() {
        return b(null);
    }

    public Boolean b(String str) {
        SharedPreferences.Editor editorEdit = h(str).edit();
        editorEdit.clear();
        return Boolean.valueOf(editorEdit.commit());
    }

    public Map<String, ?> c() {
        return h(null).getAll();
    }

    public Map<String, ?> d(String str) {
        return h(str).getAll();
    }

    public String f(String str) {
        return g(str, null);
    }

    public String g(String str, String str2) {
        return h(str2).getString(str, null);
    }

    public Boolean i(String str) {
        return j(str, null);
    }

    public Boolean j(String str, String str2) {
        SharedPreferences.Editor editorEdit = h(str2).edit();
        editorEdit.remove(str);
        return Boolean.valueOf(editorEdit.commit());
    }

    public Boolean k(String str, String str2) {
        return l(str, str2, null);
    }

    public Boolean l(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = h(str3).edit();
        editorEdit.putString(str, str2);
        return Boolean.valueOf(editorEdit.commit());
    }
}
