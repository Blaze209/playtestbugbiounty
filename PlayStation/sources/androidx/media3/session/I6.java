package androidx.media3.session;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;

/* JADX INFO: compiled from: MediaStyleNotificationHelper.java */
/* JADX INFO: loaded from: classes.dex */
class I6 {
    @SuppressLint({"MissingPermission"})
    public static Notification.MediaStyle a(Notification.MediaStyle mediaStyle, CharSequence charSequence, int i10, PendingIntent pendingIntent) {
        mediaStyle.setRemotePlaybackInfo(charSequence, i10, pendingIntent);
        return mediaStyle;
    }
}
