package androidx.media3.session;

import T8.AbstractC1093y;
import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.session.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaNotification.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1495c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Notification f19105b;

    /* JADX INFO: renamed from: androidx.media3.session.c3$a */
    /* JADX INFO: compiled from: MediaNotification.java */
    public interface a {
        PendingIntent a(C1575m3 c1575m3, long j10);

        androidx.core.app.m.a b(C1575m3 c1575m3, IconCompat iconCompat, CharSequence charSequence, int i10);

        androidx.core.app.m.a c(C1575m3 c1575m3, C1483b c1483b);
    }

    /* JADX INFO: renamed from: androidx.media3.session.c3$b */
    /* JADX INFO: compiled from: MediaNotification.java */
    public interface b {

        /* JADX INFO: renamed from: androidx.media3.session.c3$b$a */
        /* JADX INFO: compiled from: MediaNotification.java */
        public interface a {
            void a(C1495c3 c1495c3);
        }

        C1495c3 a(C1575m3 c1575m3, AbstractC1093y<C1483b> abstractC1093y, a aVar, a aVar2);

        boolean b(C1575m3 c1575m3, String str, Bundle bundle);
    }

    public C1495c3(int i10, Notification notification) {
        this.f19104a = i10;
        this.f19105b = (Notification) C1774a.f(notification);
    }
}
