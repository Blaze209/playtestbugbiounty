package com.sony.sie.metropolis.push;

import Zd.l;
import android.util.Log;
import com.google.firebase.messaging.U;
import io.invertase.firebase.messaging.ReactNativeFirebaseMessagingService;
import kotlin.Metadata;

/* JADX INFO: compiled from: FcmMessagingService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/sony/sie/metropolis/push/FcmMessagingService;", "Lio/invertase/firebase/messaging/ReactNativeFirebaseMessagingService;", "<init>", "()V", "Lcom/google/firebase/messaging/U;", "remoteMessage", "", "e", "(Lcom/google/firebase/messaging/U;)Z", "d", "c", "Lqc/E;", "onMessageReceived", "(Lcom/google/firebase/messaging/U;)V", "q", "a", "app_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FcmMessagingService extends ReactNativeFirebaseMessagingService {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f29981u = FcmMessagingService.class.getSimpleName();

    private final boolean c(U remoteMessage) {
        String str = remoteMessage.p().get("nparam");
        return str != null && l.M(str, "\"nid\":", false, 2, null);
    }

    private final boolean d(U remoteMessage) {
        return remoteMessage.p().get("NID") != null;
    }

    private final boolean e(U remoteMessage) {
        return d(remoteMessage);
    }

    @Override // io.invertase.firebase.messaging.ReactNativeFirebaseMessagingService, com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(U remoteMessage) {
        kotlin.jvm.internal.l.g(remoteMessage, "remoteMessage");
        Log.d(f29981u, "onMessageReceived");
        if (e(remoteMessage) || !c(remoteMessage)) {
            return;
        }
        super.onMessageReceived(remoteMessage);
    }
}
