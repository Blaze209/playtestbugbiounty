package com.imagepicker;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f29155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f29156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f29157c;

    g() {
    }

    protected String a(String str, String str2) {
        try {
            Locale locale = Locale.US;
            Date date = new SimpleDateFormat(str2, locale).parse(str);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", locale);
            if (date != null) {
                return simpleDateFormat.format(date);
            }
            return null;
        } catch (Exception e10) {
            Log.e("RNIP", "Could not parse image datetime to UTC: " + e10.getMessage());
            return null;
        }
    }
}
