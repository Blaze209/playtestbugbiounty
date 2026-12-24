package com.playstation.pushcluster;

import app.notifee.core.event.LogEvent;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.m;
import p262qc.t;
import p277rc.I;

/* JADX INFO: compiled from: AuthConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/playstation/pushcluster/AuthConfig;", "Lbb/a;", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "nativeTelemetryEventEmitter", "<init>", "(Lcom/playstation/telemetry/NativeTelemetryEventEmitter;)V", "Lcom/playstation/pushcluster/AuthConfig$AccessTokenReceiver;", "receiver", "Lqc/E;", "nativeGetAccessToken", "(Lcom/playstation/pushcluster/AuthConfig$AccessTokenReceiver;)V", "Ljava/util/concurrent/Future;", "", "a", "()Ljava/util/concurrent/Future;", "b", "c", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "AccessTokenReceiver", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthConfig implements p031bb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final NativeTelemetryEventEmitter nativeTelemetryEventEmitter;

    /* JADX INFO: compiled from: AuthConfig.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/playstation/pushcluster/AuthConfig$AccessTokenReceiver;", "", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "nativeTelemetryEventEmitter", "Ljava/util/concurrent/CompletableFuture;", "", "future", "<init>", "(Lcom/playstation/telemetry/NativeTelemetryEventEmitter;Ljava/util/concurrent/CompletableFuture;)V", "accessToken", "Lqc/E;", "accessTokenReceived", "(Ljava/lang/String;)V", "a", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "b", "Ljava/util/concurrent/CompletableFuture;", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AccessTokenReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final NativeTelemetryEventEmitter nativeTelemetryEventEmitter;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final CompletableFuture<String> future;

        public AccessTokenReceiver(NativeTelemetryEventEmitter nativeTelemetryEventEmitter, CompletableFuture<String> future) {
            l.g(nativeTelemetryEventEmitter, "nativeTelemetryEventEmitter");
            l.g(future, "future");
            this.nativeTelemetryEventEmitter = nativeTelemetryEventEmitter;
            this.future = future;
        }

        public final void accessTokenReceived(String accessToken) {
            l.g(accessToken, "accessToken");
            if (accessToken.length() == 0) {
                this.nativeTelemetryEventEmitter.sendApplicationError(I.l(t.a("severity", LogEvent.LEVEL_INFO), t.a("mobileFeatureArea", "core"), t.a("errorMessage", "failed to get access token")));
            }
            this.future.complete(accessToken);
        }
    }

    public AuthConfig(NativeTelemetryEventEmitter nativeTelemetryEventEmitter) {
        l.g(nativeTelemetryEventEmitter, "nativeTelemetryEventEmitter");
        this.nativeTelemetryEventEmitter = nativeTelemetryEventEmitter;
    }

    private final native void nativeGetAccessToken(AccessTokenReceiver receiver);

    @Override // p031bb.a
    public Future<String> a() {
        CompletableFuture completableFuture = new CompletableFuture();
        nativeGetAccessToken(new AccessTokenReceiver(this.nativeTelemetryEventEmitter, completableFuture));
        return completableFuture;
    }

    @Override // p031bb.a
    public Future<String> b() {
        throw new m("An operation is not implemented: Not yet implemented");
    }

    @Override // p031bb.a
    public Future<String> c() {
        throw new m("An operation is not implemented: Not yet implemented");
    }
}
