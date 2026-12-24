package U2;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: TwitterShare.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends n {
    public r(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // U2.m
    protected String b() {
        return "https://twitter.com/intent/tweet?text={message}&url={url}";
    }

    @Override // U2.m
    protected String h() {
        return "com.twitter.android";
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
