package com.playstation.party.core;

import com.facebook.react.bridge.ReactApplicationContext;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.t;
import p277rc.I;

/* JADX INFO: compiled from: NativeTelemetryService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJA\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/playstation/party/core/a;", "", "<init>", "()V", "", "httpStatusCode", "", "d", "(I)Ljava/lang/String;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Lqc/E;", "c", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "apiUrl", "method", "psnErrorCode", "errorMessage", "severity", "b", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "Lcom/playstation/telemetry/NativeTelemetryEventEmitter;", "nativeEmitter", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29358a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static NativeTelemetryEventEmitter nativeEmitter;

    private a() {
    }

    private final String d(int httpStatusCode) {
        if (500 <= httpStatusCode && httpStatusCode < 600) {
            return "Server error (5xx)";
        }
        if (400 > httpStatusCode || httpStatusCode >= 500) {
            return (200 > httpStatusCode || httpStatusCode >= 400) ? "Connectivity" : "";
        }
        return "Client error (4xx)";
    }

    public final void a(String errorMessage, String severity) {
        l.g(errorMessage, "errorMessage");
        l.g(severity, "severity");
        NativeTelemetryEventEmitter nativeTelemetryEventEmitter = nativeEmitter;
        if (nativeTelemetryEventEmitter != null) {
            nativeTelemetryEventEmitter.sendApplicationError(I.m(t.a("errorMessage", errorMessage), t.a("severity", severity), t.a("mobileFeatureArea", "voice chat")));
        }
    }

    public final void b(String apiUrl, String method, int httpStatusCode, Integer psnErrorCode, String errorMessage, String severity) {
        l.g(apiUrl, "apiUrl");
        l.g(method, "method");
        l.g(errorMessage, "errorMessage");
        l.g(severity, "severity");
        NativeTelemetryEventEmitter nativeTelemetryEventEmitter = nativeEmitter;
        if (nativeTelemetryEventEmitter != null) {
            Map<String, Object> mapM = I.m(t.a("apiUrl", apiUrl), t.a("httpRequestMethod", method), t.a("httpErrorCode", String.valueOf(httpStatusCode)), t.a("errorType", f29358a.d(httpStatusCode)), t.a("errorMessage", errorMessage), t.a("severity", severity), t.a("mobileFeatureArea", "voice chat"), t.a("testCaseId", ZonedDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss"))));
            if (psnErrorCode != null) {
                mapM.put("psnErrorCode", String.valueOf(psnErrorCode.intValue()));
            }
            nativeTelemetryEventEmitter.sendNetworkError(mapM);
        }
    }

    public final void c(ReactApplicationContext reactContext) {
        l.g(reactContext, "reactContext");
        nativeEmitter = new NativeTelemetryEventEmitter(reactContext);
    }
}
