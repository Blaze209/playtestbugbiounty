package androidx.media3.session;

import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.graphics.drawable.IconCompat;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.session.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultActionFactory.java */
/* JADX INFO: loaded from: classes.dex */
final class C1555k implements C1495c3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Service f19250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19251b = 0;

    /* JADX INFO: renamed from: androidx.media3.session.k$a */
    /* JADX INFO: compiled from: DefaultActionFactory.java */
    private static final class a {
        public static PendingIntent a(Service service, int i10, Intent intent) {
            return PendingIntent.getForegroundService(service, i10, intent, 67108864);
        }
    }

    public C1555k(Service service) {
        this.f19250a = service;
    }

    private PendingIntent d(C1575m3 c1575m3, String str, Bundle bundle) {
        Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
        intent.setData(c1575m3.f().f0());
        Service service = this.f19250a;
        intent.setComponent(new ComponentName(service, service.getClass()));
        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", str);
        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", bundle);
        Service service2 = this.f19250a;
        int i10 = this.f19251b + 1;
        this.f19251b = i10;
        return PendingIntent.getService(service2, i10, intent, (p037c1.S.f22447a >= 23 ? 67108864 : 0) | 134217728);
    }

    public static KeyEvent g(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || !extras.containsKey("android.intent.extra.KEY_EVENT")) {
            return null;
        }
        return (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
    }

    private int j(long j10) {
        if (j10 == 8 || j10 == 9) {
            return 87;
        }
        if (j10 == 6 || j10 == 7) {
            return 88;
        }
        if (j10 == 3) {
            return 86;
        }
        if (j10 == 12) {
            return 90;
        }
        if (j10 == 11) {
            return 89;
        }
        return j10 == 1 ? 85 : 0;
    }

    @Override // androidx.media3.session.C1495c3.a
    public PendingIntent a(C1575m3 c1575m3, long j10) {
        int iJ = j(j10);
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(c1575m3.f().f0());
        Service service = this.f19250a;
        intent.setComponent(new ComponentName(service, service.getClass()));
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, iJ));
        int i10 = p037c1.S.f22447a;
        if (i10 < 26 || j10 != 1 || c1575m3.i().w()) {
            return PendingIntent.getService(this.f19250a, iJ, intent, i10 >= 23 ? 67108864 : 0);
        }
        return a.a(this.f19250a, iJ, intent);
    }

    @Override // androidx.media3.session.C1495c3.a
    public androidx.core.app.m.a b(C1575m3 c1575m3, IconCompat iconCompat, CharSequence charSequence, int i10) {
        return new androidx.core.app.m.a(iconCompat, charSequence, a(c1575m3, i10));
    }

    @Override // androidx.media3.session.C1495c3.a
    public androidx.core.app.m.a c(C1575m3 c1575m3, C1483b c1483b) {
        W6 w10 = c1483b.f19070a;
        C1774a.a(w10 != null && w10.f18956a == 0);
        W6 w11 = (W6) C1774a.f(c1483b.f19070a);
        return new androidx.core.app.m.a(IconCompat.j(this.f19250a, c1483b.f19073d), c1483b.f19075f, d(c1575m3, w11.f18957b, w11.f18958c));
    }

    public String e(Intent intent) {
        Bundle extras = intent.getExtras();
        Object obj = extras != null ? extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public Bundle f(Intent intent) {
        Bundle extras = intent.getExtras();
        Object obj = extras != null ? extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS") : null;
        return obj instanceof Bundle ? (Bundle) obj : Bundle.EMPTY;
    }

    public boolean h(Intent intent) {
        return "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction());
    }

    public boolean i(Intent intent) {
        return "android.intent.action.MEDIA_BUTTON".equals(intent.getAction());
    }
}
