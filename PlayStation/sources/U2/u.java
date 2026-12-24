package U2;

import android.content.ComponentName;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: WhatsAppShare.java */
/* JADX INFO: loaded from: classes.dex */
public class u extends n {
    public u(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // U2.m
    protected String b() {
        return null;
    }

    @Override // U2.m
    protected String h() {
        return "com.whatsapp";
    }

    @Override // U2.m
    protected String i() {
        return "market://details?id=com.whatsapp";
    }

    @Override // U2.n, U2.m
    public void l(ReadableMap readableMap) {
        super.l(readableMap);
        if (readableMap.hasKey("whatsAppNumber")) {
            try {
                f().setComponent(new ComponentName("com.whatsapp", "com.whatsapp.Conversation"));
                m();
                Thread.sleep(10L);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        f().setComponent(null);
        m();
    }
}
