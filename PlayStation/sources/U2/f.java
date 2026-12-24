package U2;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: GooglePlusShare.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends n {
    public f(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // U2.m
    protected String b() {
        return "https://plus.google.com/share?url={url}";
    }

    @Override // U2.m
    protected String h() {
        return "com.google.android.apps.plus";
    }

    @Override // U2.m
    protected String i() {
        return "market://details?id=com.google.android.apps.plus";
    }

    @Override // U2.n, U2.m
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        m();
    }
}
