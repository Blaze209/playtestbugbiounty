package com.playstation.ssowebview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: WebViewHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f29672a;

    static {
        HashSet hashSet = new HashSet();
        f29672a = hashSet;
        hashSet.add("http");
        hashSet.add("https");
    }

    public static boolean a(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        return !TextUtils.isEmpty(scheme) && f29672a.contains(scheme.toLowerCase());
    }

    public static boolean b(Context context, Uri uri, boolean z10) {
        if ((!z10 && !a(uri)) || context == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(268435456);
        context.startActivity(intent);
        return true;
    }
}
