package U2;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: PinterestShare.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends n {
    public k(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // U2.m
    protected String b() {
        return "https://pinterest.com/pin/create/button/?url={url}&media=$media&description={message}";
    }

    @Override // U2.m
    protected String h() {
        return "com.pinterest";
    }

    @Override // U2.m
    protected String i() {
        return "market://details?id=com.pinterest";
    }

    @Override // U2.n, U2.m
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        m();
    }
}
