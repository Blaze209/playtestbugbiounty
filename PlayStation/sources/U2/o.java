package U2;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: SnapChatShare.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends n {
    public o(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // U2.m
    protected String a() {
        return "com.snap.mushroom.MainActivity";
    }

    @Override // U2.m
    protected String b() {
        return null;
    }

    @Override // U2.m
    protected String h() {
        return "com.snapchat.android";
    }

    @Override // U2.m
    protected String i() {
        return "market://details?id=com.snapchat.android";
    }

    @Override // U2.n, U2.m
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        m();
    }
}
