package com.brentvatne.exoplayer;

import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import java.util.Map;
import kotlin.Metadata;
import p085f1.C2170a;
import p085f1.InterfaceC2176g;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataSourceUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ7\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J#\u0010\u0017\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001e¨\u0006 "}, d2 = {"Lcom/brentvatne/exoplayer/g;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReactContext;", "context", "", "h", "(Lcom/facebook/react/bridge/ReactContext;)Ljava/lang/String;", "LC1/i;", "bandwidthMeter", "", "requestHeaders", "Lf1/g$a;", "f", "(Lcom/facebook/react/bridge/ReactContext;LC1/i;Ljava/util/Map;)Lf1/g$a;", "Lf1/v;", "g", "(Lcom/facebook/react/bridge/ReactContext;LC1/i;Ljava/util/Map;)Lf1/v;", "d", "e", "Landroid/net/Uri;", "srcUri", "b", "(Lcom/facebook/react/bridge/ReactContext;Landroid/net/Uri;)Lf1/g$a;", "Lf1/g$a;", "defaultDataSourceFactory", "c", "Lf1/v;", "defaultHttpDataSourceFactory", "Ljava/lang/String;", "userAgent", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1851g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1851g f23160a = new C1851g();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static InterfaceC2176g.a defaultDataSourceFactory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static p085f1.v defaultHttpDataSourceFactory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static String userAgent;

    private C1851g() {
    }

    public static final InterfaceC2176g.a b(ReactContext context, Uri srcUri) throws C2170a.C0394a {
        kotlin.jvm.internal.l.d(srcUri);
        p085f1.o oVar = new p085f1.o(srcUri);
        kotlin.jvm.internal.l.d(context);
        final C2170a c2170a = new C2170a(context);
        c2170a.a(oVar);
        return new InterfaceC2176g.a() { // from class: com.brentvatne.exoplayer.f
            @Override // p085f1.InterfaceC2176g.a
            public final InterfaceC2176g a() {
                return C1851g.c(c2170a);
            }
        };
    }

    private final InterfaceC2176g.a d(ReactContext context, C1.i bandwidthMeter, Map<String, String> requestHeaders) {
        return new f1.p.a(context, e(context, bandwidthMeter, requestHeaders));
    }

    private final p085f1.v e(ReactContext context, C1.i bandwidthMeter, Map<String, String> requestHeaders) {
        ke.z zVarF = com.facebook.react.modules.network.j.f();
        ke.n cookieJar = zVarF.getCookieJar();
        kotlin.jvm.internal.l.e(cookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
        ((com.facebook.react.modules.network.a) cookieJar).c(new ke.w(new com.facebook.react.modules.network.e(context)));
        kotlin.jvm.internal.l.e(zVarF, "null cannot be cast to non-null type okhttp3.Call.Factory");
        h1.a.b bVarD = new h1.a.b(zVarF).d(bandwidthMeter);
        kotlin.jvm.internal.l.f(bVarD, "setTransferListener(...)");
        if (requestHeaders != null) {
            bVarD.c(requestHeaders);
            if (!requestHeaders.containsKey("User-Agent")) {
                bVarD.e(h(context));
            }
        } else {
            kotlin.jvm.internal.l.d(bVarD.e(h(context)));
        }
        return bVarD;
    }

    public static final InterfaceC2176g.a f(ReactContext context, C1.i bandwidthMeter, Map<String, String> requestHeaders) {
        kotlin.jvm.internal.l.g(context, "context");
        if (defaultDataSourceFactory == null || (requestHeaders != null && !requestHeaders.isEmpty())) {
            defaultDataSourceFactory = f23160a.d(context, bandwidthMeter, requestHeaders);
        }
        InterfaceC2176g.a aVar = defaultDataSourceFactory;
        kotlin.jvm.internal.l.e(aVar, "null cannot be cast to non-null type androidx.media3.datasource.DataSource.Factory");
        return aVar;
    }

    public static final p085f1.v g(ReactContext context, C1.i bandwidthMeter, Map<String, String> requestHeaders) {
        kotlin.jvm.internal.l.g(context, "context");
        if (defaultHttpDataSourceFactory == null || (requestHeaders != null && !requestHeaders.isEmpty())) {
            defaultHttpDataSourceFactory = f23160a.e(context, bandwidthMeter, requestHeaders);
        }
        p085f1.v vVar = defaultHttpDataSourceFactory;
        kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.media3.datasource.HttpDataSource.Factory");
        return vVar;
    }

    private final String h(ReactContext context) {
        if (userAgent == null) {
            userAgent = p037c1.S.B0(context, context.getPackageName());
        }
        String str = userAgent;
        kotlin.jvm.internal.l.e(str, "null cannot be cast to non-null type kotlin.String");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2176g c(C2170a c2170a) {
        return c2170a;
    }
}
