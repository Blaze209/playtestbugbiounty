package com.facebook.react.views.text.frescosupport;

import T6.q;
import android.content.Context;
import android.net.Uri;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.Locale;

/* JADX INFO: compiled from: FrescoBasedReactTextInlineImageShadowNode.java */
/* JADX INFO: loaded from: classes2.dex */
class a extends S6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f25878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ReadableMap f25879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p057d5.b f25880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f25881d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25883f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f25882e = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f25884g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f25885h = 0;

    public a(p057d5.b bVar, Object obj) {
        this.f25880c = bVar;
        this.f25881d = obj;
    }

    private static Uri f(Context context, String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return new Uri.Builder().scheme("res").path(String.valueOf(context.getResources().getIdentifier(str.toLowerCase(Locale.getDefault()).replace("-", "_"), "drawable", context.getPackageName()))).build();
    }

    @Override // S6.a
    public q b() {
        return new b(getThemedContext().getResources(), (int) Math.ceil(this.f25884g), (int) Math.ceil(this.f25882e), this.f25885h, g(), e(), d(), c(), this.f25883f);
    }

    public Object c() {
        return this.f25881d;
    }

    public p057d5.b d() {
        return this.f25880c;
    }

    public ReadableMap e() {
        return this.f25879b;
    }

    public Uri g() {
        return this.f25878a;
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public boolean isVirtual() {
        return true;
    }

    @F6.a(name = "headers")
    public void setHeaders(ReadableMap readableMap) {
        this.f25879b = readableMap;
    }

    @Override // com.facebook.react.uimanager.T
    public void setHeight(Dynamic dynamic) {
        if (dynamic.getType() == ReadableType.Number) {
            this.f25884g = (float) dynamic.asDouble();
        } else {
            M4.a.J("ReactNative", "Inline images must not have percentage based height");
            this.f25884g = Float.NaN;
        }
    }

    @F6.a(name = "resizeMode")
    public void setResizeMode(String str) {
        this.f25883f = str;
    }

    @F6.a(name = "src")
    public void setSource(ReadableArray readableArray) {
        Uri uriF = null;
        String string = (readableArray == null || readableArray.size() == 0) ? null : readableArray.getMap(0).getString("uri");
        if (string != null) {
            try {
                Uri uri = Uri.parse(string);
                try {
                    if (uri.getScheme() != null) {
                        uriF = uri;
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
            if (uriF == null) {
                uriF = f(getThemedContext(), string);
            }
        }
        if (uriF != this.f25878a) {
            markUpdated();
        }
        this.f25878a = uriF;
    }

    @F6.a(customType = "Color", name = "tintColor")
    public void setTintColor(int i10) {
        this.f25885h = i10;
    }

    @Override // com.facebook.react.uimanager.T
    public void setWidth(Dynamic dynamic) {
        if (dynamic.getType() == ReadableType.Number) {
            this.f25882e = (float) dynamic.asDouble();
        } else {
            M4.a.J("ReactNative", "Inline images must not have percentage based width");
            this.f25882e = Float.NaN;
        }
    }
}
