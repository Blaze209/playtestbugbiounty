package com.google.firebase.messaging;

import M7.C0858h;
import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TopicOperation.java */
/* JADX INFO: loaded from: classes2.dex */
final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f28793d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28796c;

    private e0(String str, String str2) {
        this.f28794a = d(str2, str);
        this.f28795b = str;
        this.f28796c = str + "!" + str2;
    }

    static e0 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new e0(strArrSplit[0], strArrSplit[1]);
    }

    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f28793d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public static e0 f(String str) {
        return new e0("S", str);
    }

    public static e0 g(String str) {
        return new e0("U", str);
    }

    public String b() {
        return this.f28795b;
    }

    public String c() {
        return this.f28794a;
    }

    public String e() {
        return this.f28796c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f28794a.equals(e0Var.f28794a) && this.f28795b.equals(e0Var.f28795b);
    }

    public int hashCode() {
        return C0858h.c(this.f28795b, this.f28794a);
    }
}
