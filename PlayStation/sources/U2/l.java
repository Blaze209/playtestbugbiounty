package U2;

import android.provider.Telephony;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: SMSShare.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ReactApplicationContext f9403h;

    public l(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f9403h = reactApplicationContext;
    }

    @Override // U2.m
    protected String b() {
        return null;
    }

    @Override // U2.m
    protected String h() {
        return Telephony.Sms.getDefaultSmsPackage(this.f9403h);
    }

    @Override // U2.m
    protected String i() {
        return "market://details?id=com.android.mms";
    }

    @Override // U2.n, U2.m
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        m();
    }
}
