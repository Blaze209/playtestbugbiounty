package com.imagepicker;

import android.text.TextUtils;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f29158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Boolean f29159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Boolean f29160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f29161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f29162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f29163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f29164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Boolean f29165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f29166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Boolean f29167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f29168k;

    h(ReadableMap readableMap) {
        this.f29161d = 1;
        this.f29167j = Boolean.FALSE;
        this.f29168k = readableMap.getString("mediaType");
        this.f29158a = readableMap.getInt("selectionLimit");
        this.f29159b = Boolean.valueOf(readableMap.getBoolean("includeBase64"));
        this.f29160c = Boolean.valueOf(readableMap.getBoolean("includeExtra"));
        String string = readableMap.getString("videoQuality");
        if (!TextUtils.isEmpty(string) && !string.toLowerCase().equals("high")) {
            this.f29161d = 0;
        }
        if (readableMap.getString("cameraType").equals("front")) {
            this.f29167j = Boolean.TRUE;
        }
        this.f29162e = (int) (readableMap.getDouble("quality") * 100.0d);
        this.f29164g = readableMap.getInt("maxHeight");
        this.f29163f = readableMap.getInt("maxWidth");
        this.f29165h = Boolean.valueOf(readableMap.getBoolean("saveToPhotos"));
        this.f29166i = readableMap.getInt("durationLimit");
    }
}
