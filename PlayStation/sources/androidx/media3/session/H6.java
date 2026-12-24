package androidx.media3.session;

import android.app.Notification;
import android.media.session.MediaSession;
import p037c1.C1774a;

/* JADX INFO: compiled from: MediaStyleNotificationHelper.java */
/* JADX INFO: loaded from: classes.dex */
class H6 {
    public static Notification.MediaStyle a() {
        return new Notification.MediaStyle();
    }

    public static Notification.MediaStyle b(Notification.MediaStyle mediaStyle, int[] iArr, C1575m3 c1575m3) {
        C1774a.f(mediaStyle);
        C1774a.f(c1575m3);
        if (iArr != null) {
            d(mediaStyle, iArr);
        }
        mediaStyle.setMediaSession((MediaSession.Token) c1575m3.l().e().i());
        return mediaStyle;
    }

    static void c(Notification.Builder builder, Notification.MediaStyle mediaStyle) {
        builder.setStyle(mediaStyle);
    }

    public static void d(Notification.MediaStyle mediaStyle, int... iArr) {
        mediaStyle.setShowActionsInCompactView(iArr);
    }
}
