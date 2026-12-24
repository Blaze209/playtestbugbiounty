package Ua;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.sony.sie.metropolis.secure.NativeResource;

/* JADX INFO: compiled from: SecureResource.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f9536b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9537a = new a();

    private b() {
    }

    public static b c() {
        if (f9536b == null) {
            f9536b = new b();
        }
        return f9536b;
    }

    public String a(String str) {
        String str2 = NativeResource.get(str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return this.f9537a.a(str2);
    }

    public WritableMap b(ReadableArray readableArray) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            String string = readableArray.getString(i10);
            writableMapCreateMap.putString(string, a(string));
        }
        return writableMapCreateMap;
    }

    public void d(Context context) {
        this.f9537a.b(context);
    }
}
