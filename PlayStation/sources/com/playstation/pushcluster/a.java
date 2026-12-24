package com.playstation.pushcluster;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PushClusterListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/playstation/pushcluster/a;", "", "Lqc/E;", "onSessionTimeoutTimerExpired", "()V", "", "message", "onWebSocketMessageReceived", "(Ljava/lang/String;)V", "onConnectionStatusChanged", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {
    void onConnectionStatusChanged();

    void onSessionTimeoutTimerExpired();

    void onWebSocketMessageReceived(String message);

    /* JADX INFO: renamed from: com.playstation.pushcluster.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PushClusterListener.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class C0356a {
        public static void c(a aVar, String message) {
            l.g(message, "message");
        }

        public static void a(a aVar) {
        }

        public static void b(a aVar) {
        }
    }
}
