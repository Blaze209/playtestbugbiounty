package com.dylanvann.fastimage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.h;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import java.util.HashMap;
import java.util.Map;
import p056d4.j;

/* JADX INFO: compiled from: FastImageViewConverter.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Drawable f23440a = new ColorDrawable(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, FastImageCacheControl> f23441b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, h> f23442c = new C0292b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, ImageView.ScaleType> f23443d = new c();

    /* JADX INFO: compiled from: FastImageViewConverter.java */
    class a extends HashMap<String, FastImageCacheControl> {
        a() {
            put("immutable", FastImageCacheControl.IMMUTABLE);
            put("web", FastImageCacheControl.WEB);
            put("cacheOnly", FastImageCacheControl.CACHE_ONLY);
        }
    }

    /* JADX INFO: renamed from: com.dylanvann.fastimage.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FastImageViewConverter.java */
    class C0292b extends HashMap<String, h> {
        C0292b() {
            put("low", h.LOW);
            put("normal", h.NORMAL);
            put("high", h.HIGH);
        }
    }

    /* JADX INFO: compiled from: FastImageViewConverter.java */
    class c extends HashMap<String, ImageView.ScaleType> {
        c() {
            put("contain", ImageView.ScaleType.FIT_CENTER);
            put("cover", ImageView.ScaleType.CENTER_CROP);
            put("stretch", ImageView.ScaleType.FIT_XY);
            put("center", ImageView.ScaleType.CENTER_INSIDE);
        }
    }

    /* JADX INFO: compiled from: FastImageViewConverter.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23444a;

        static {
            int[] iArr = new int[FastImageCacheControl.values().length];
            f23444a = iArr;
            try {
                iArr[FastImageCacheControl.WEB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23444a[FastImageCacheControl.CACHE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23444a[FastImageCacheControl.IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static void a(D0 d10, int i10, ReadableMap readableMap, String str) {
        if (readableMap == null) {
            new WritableNativeMap();
        }
        RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) d10.getJSModule(RCTEventEmitter.class);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("errorMessage", str);
        rCTEventEmitter.receiveEvent(i10, "onFastImageError", writableNativeMap);
    }

    private static FastImageCacheControl b(ReadableMap readableMap, int i10, D0 d10) {
        return (FastImageCacheControl) i("cache", "immutable", f23441b, readableMap, i10, d10);
    }

    static p056d4.h c(ReadableMap readableMap) {
        p056d4.h hVar = p056d4.h.f30885b;
        if (!readableMap.hasKey("headers")) {
            return hVar;
        }
        ReadableMap map = readableMap.getMap("headers");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        j.a aVar = new j.a();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            aVar.b(strNextKey, map.getString(strNextKey));
        }
        return aVar.c();
    }

    static FastImageSource d(Context context, ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        return new FastImageSource(context, readableMap.getString("uri"), c(readableMap));
    }

    static com.bumptech.glide.request.h e(Context context, FastImageSource fastImageSource, ReadableMap readableMap, int i10) {
        D0 d10 = (D0) context;
        h hVarF = f(readableMap, i10, d10);
        FastImageCacheControl fastImageCacheControlB = b(readableMap, i10, d10);
        Z3.j jVar = Z3.j.f12593e;
        int i11 = d.f23444a[fastImageCacheControlB.ordinal()];
        boolean z10 = true;
        boolean z11 = false;
        if (i11 == 1) {
            jVar = Z3.j.f12590b;
            z11 = true;
            z10 = false;
        } else if (i11 != 2) {
            z10 = false;
        }
        com.bumptech.glide.request.h hVarPlaceholder = new com.bumptech.glide.request.h().diskCacheStrategy(jVar).onlyRetrieveFromCache(z10).skipMemoryCache(z11).priority(hVarF).placeholder(f23440a);
        return fastImageSource.get_isResource() ? hVarPlaceholder.apply(com.bumptech.glide.request.h.signatureOf(p269r4.b.c(context))) : hVarPlaceholder;
    }

    private static h f(ReadableMap readableMap, int i10, D0 d10) {
        return (h) i("priority", "normal", f23442c, readableMap, i10, d10);
    }

    static ImageView.ScaleType g(String str, ReadableMap readableMap, int i10, D0 d10) {
        return (ImageView.ScaleType) h("resizeMode", "cover", f23443d, str, readableMap, i10, d10);
    }

    private static <T> T h(String str, String str2, Map<String, T> map, String str3, ReadableMap readableMap, int i10, D0 d10) {
        if (str3 != null) {
            str2 = str3;
        }
        T t10 = map.get(str2);
        if (t10 != null) {
            return t10;
        }
        String str4 = "FastImage, invalid" + str + " : " + str2;
        a(d10, i10, readableMap, "getValue: " + str4);
        throw new JSApplicationIllegalArgumentException(str4);
    }

    private static <T> T i(String str, String str2, Map<String, T> map, ReadableMap readableMap, int i10, D0 d10) {
        String string = null;
        if (readableMap != null) {
            try {
                string = readableMap.getString(str);
            } catch (NoSuchKeyException e10) {
                a(d10, i10, readableMap, "getValueFromSource: " + e10.getMessage());
            }
        }
        return (T) h(str, str2, map, string, readableMap, i10, d10);
    }
}
