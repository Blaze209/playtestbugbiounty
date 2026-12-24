package com.RNFetchBlob;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: RNFetchBlobConfig.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f22886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ReadableMap f22889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f22890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f22891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f22892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f22893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f22894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f22895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f22896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f22897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Boolean f22898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ReadableArray f22899n;

    b(ReadableMap readableMap) {
        Boolean bool = Boolean.FALSE;
        this.f22891f = bool;
        Boolean bool2 = Boolean.TRUE;
        this.f22895j = bool2;
        this.f22896k = 60000L;
        this.f22897l = bool;
        this.f22898m = bool2;
        this.f22899n = null;
        if (readableMap == null) {
            return;
        }
        this.f22886a = Boolean.valueOf(readableMap.hasKey("fileCache") ? readableMap.getBoolean("fileCache") : false);
        this.f22887b = readableMap.hasKey("path") ? readableMap.getString("path") : null;
        this.f22888c = readableMap.hasKey("appendExt") ? readableMap.getString("appendExt") : "";
        this.f22890e = Boolean.valueOf(readableMap.hasKey("trusty") ? readableMap.getBoolean("trusty") : false);
        this.f22891f = Boolean.valueOf(readableMap.hasKey("wifiOnly") ? readableMap.getBoolean("wifiOnly") : false);
        if (readableMap.hasKey("addAndroidDownloads")) {
            this.f22889d = readableMap.getMap("addAndroidDownloads");
        }
        if (readableMap.hasKey("binaryContentTypes")) {
            this.f22899n = readableMap.getArray("binaryContentTypes");
        }
        String str = this.f22887b;
        if (str != null && str.toLowerCase().contains("?append=true")) {
            this.f22895j = bool;
        }
        if (readableMap.hasKey("overwrite")) {
            this.f22895j = Boolean.valueOf(readableMap.getBoolean("overwrite"));
        }
        if (readableMap.hasKey("followRedirect")) {
            this.f22898m = Boolean.valueOf(readableMap.getBoolean("followRedirect"));
        }
        this.f22892g = readableMap.hasKey("key") ? readableMap.getString("key") : null;
        this.f22893h = readableMap.hasKey("contentType") ? readableMap.getString("contentType") : null;
        this.f22897l = Boolean.valueOf(readableMap.hasKey("increment") ? readableMap.getBoolean("increment") : false);
        this.f22894i = Boolean.valueOf(readableMap.hasKey("auto") ? readableMap.getBoolean("auto") : false);
        if (readableMap.hasKey("timeout")) {
            this.f22896k = readableMap.getInt("timeout");
        }
    }
}
