package U2;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: FacebookPagesManagerShare.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends n {
    public b(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // U2.m
    protected String b() {
        return "https://www.facebook.com/sharer/sharer.php?u={url}";
    }

    @Override // U2.m
    protected String h() {
        return "com.facebook.pages.app";
    }

    @Override // U2.m
    protected String i() {
        return null;
    }

    @Override // U2.n, U2.m
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        m();
    }
}
