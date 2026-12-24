package com.playstation.pushcluster;

import android.util.Log;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p031bb.b;
import p031bb.c;
import p031bb.d;
import p031bb.e;
import p262qc.E;
import p262qc.t;
import p277rc.I;

/* JADX INFO: compiled from: WebApiConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0082 ¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/playstation/pushcluster/WebApiConfig;", "", "<init>", "()V", "Lkotlin/Function1;", "", "Lqc/E;", "callback", "nativeGetAccessToken", "(Lkotlin/jvm/functions/Function1;)V", "npEnv", "", "baseUrlOverrides", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "nativeTelemetryEventEmitter", "Lbb/a;", "npAuthConfig", "b", "(Ljava/lang/String;Ljava/util/Map;Lcom/playstation/telemetry/NativeTelemetryEventEmitter;Lbb/a;)V", "Lbb/b;", "Lbb/b;", "npConfig", "Lbb/d;", "c", "Lbb/d;", "a", "()Lbb/d;", "setNpContext", "(Lbb/d;)V", "npContext", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebApiConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WebApiConfig f29633a = new WebApiConfig();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static b npConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static d npContext;

    /* JADX INFO: compiled from: WebApiConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/playstation/pushcluster/WebApiConfig$a;", "Lbb/e$a;", "<init>", "()V", "", "hostname", "Ljavax/net/ssl/SSLSocketFactory;", "a", "(Ljava/lang/String;)Ljavax/net/ssl/SSLSocketFactory;", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements e.a {
        @Override // bb.e.a
        public SSLSocketFactory a(String hostname) {
            l.g(hostname, "hostname");
            SSLSocketFactory sSLSocketFactoryD = p344w4.a.b().d(hostname);
            l.f(sSLSocketFactoryD, "getSSLSocketFactory(...)");
            return sSLSocketFactoryD;
        }
    }

    private WebApiConfig() {
    }

    public static /* synthetic */ void c(WebApiConfig webApiConfig, String str, Map map, NativeTelemetryEventEmitter nativeTelemetryEventEmitter, p031bb.a aVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            aVar = new AuthConfig(nativeTelemetryEventEmitter);
        }
        webApiConfig.b(str, map, nativeTelemetryEventEmitter, aVar);
    }

    private final native void nativeGetAccessToken(Function1<? super String, E> callback);

    public final d a() {
        return npContext;
    }

    public final void b(String npEnv, Map<String, String> baseUrlOverrides, NativeTelemetryEventEmitter nativeTelemetryEventEmitter, p031bb.a npAuthConfig) {
        l.g(npEnv, "npEnv");
        l.g(baseUrlOverrides, "baseUrlOverrides");
        l.g(nativeTelemetryEventEmitter, "nativeTelemetryEventEmitter");
        l.g(npAuthConfig, "npAuthConfig");
        if (npConfig != null || npContext != null) {
            Log.d(PushClusterModule.NAME, "Kt already initialized");
            return;
        }
        b bVar = new b(new e(npEnv, new a(), null, 10000, 20000), npAuthConfig);
        bVar.d(I.e(t.a(npEnv, baseUrlOverrides)));
        c.b(bVar);
        npContext = new d(bVar);
        npConfig = bVar;
    }
}
