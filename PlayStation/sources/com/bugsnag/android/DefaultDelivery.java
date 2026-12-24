package com.bugsnag.android;

import android.net.TrafficStats;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.JsonHelper;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import p262qc.E;

/* JADX INFO: compiled from: DefaultDelivery.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010\"J=\u0010\u001f\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\u0004\b\u001f\u0010$R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&¨\u0006'"}, d2 = {"Lcom/bugsnag/android/DefaultDelivery;", "Lcom/bugsnag/android/Delivery;", "Lcom/bugsnag/android/Connectivity;", "connectivity", "Lcom/bugsnag/android/Logger;", "logger", "<init>", "(Lcom/bugsnag/android/Connectivity;Lcom/bugsnag/android/Logger;)V", "Ljava/net/URL;", "url", "", "json", "", "integrity", "", "headers", "Ljava/net/HttpURLConnection;", "makeRequest", "(Ljava/net/URL;[BLjava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;", "", "code", "conn", "Lcom/bugsnag/android/DeliveryStatus;", "status", "Lqc/E;", "logRequestInfo", "(ILjava/net/HttpURLConnection;Lcom/bugsnag/android/DeliveryStatus;)V", "Lcom/bugsnag/android/Session;", "payload", "Lcom/bugsnag/android/DeliveryParams;", "deliveryParams", "deliver", "(Lcom/bugsnag/android/Session;Lcom/bugsnag/android/DeliveryParams;)Lcom/bugsnag/android/DeliveryStatus;", "Lcom/bugsnag/android/EventPayload;", "(Lcom/bugsnag/android/EventPayload;Lcom/bugsnag/android/DeliveryParams;)Lcom/bugsnag/android/DeliveryStatus;", "urlString", "(Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;)Lcom/bugsnag/android/DeliveryStatus;", "Lcom/bugsnag/android/Connectivity;", "Lcom/bugsnag/android/Logger;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class DefaultDelivery implements Delivery {
    private final Connectivity connectivity;
    private final Logger logger;

    public DefaultDelivery(Connectivity connectivity, Logger logger) {
        this.connectivity = connectivity;
        this.logger = logger;
    }

    private final void logRequestInfo(int code, HttpURLConnection conn, DeliveryStatus status) {
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            this.logger.i("Request completed with code " + code + ", message: " + ((Object) conn.getResponseMessage()) + ", headers: " + conn.getHeaderFields());
            p262qc.o.b(E.f45250a);
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            p262qc.o.b(p262qc.p.a(th));
        }
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(conn.getInputStream(), Zd.d.UTF_8), 8192);
                try {
                    this.logger.d(kotlin.jvm.internal.l.n("Received request response: ", Cc.j.d(bufferedReader)));
                    E e10 = E.f45250a;
                    Cc.a.a(bufferedReader, null);
                    p262qc.o.b(E.f45250a);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        Cc.a.a(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                p262qc.o.Companion companion3 = p262qc.o.INSTANCE;
                p262qc.o.b(p262qc.p.a(th4));
            }
            if (status != DeliveryStatus.DELIVERED) {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(conn.getErrorStream(), Zd.d.UTF_8), 8192);
                try {
                    this.logger.w(kotlin.jvm.internal.l.n("Request error details: ", Cc.j.d(bufferedReader2)));
                    E e11 = E.f45250a;
                    Cc.a.a(bufferedReader2, null);
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        Cc.a.a(bufferedReader2, th5);
                        throw th6;
                    }
                }
            }
            p262qc.o.b(E.f45250a);
        } catch (Throwable th7) {
            p262qc.o.Companion companion4 = p262qc.o.INSTANCE;
            p262qc.o.b(p262qc.p.a(th7));
        }
    }

    private final HttpURLConnection makeRequest(URL url, byte[] json, String integrity, Map<String, String> headers) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (uRLConnectionOpenConnection == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setFixedLengthStreamingMode(json.length);
        if (integrity != null) {
            httpURLConnection.addRequestProperty(DeliveryHeadersKt.HEADER_BUGSNAG_INTEGRITY, integrity);
        }
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value != null) {
                httpURLConnection.addRequestProperty(key, value);
            }
        }
        OutputStream outputStream = httpURLConnection.getOutputStream();
        try {
            outputStream.write(json);
            E e10 = E.f45250a;
            Cc.a.a(outputStream, null);
            return httpURLConnection;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(outputStream, th);
                throw th2;
            }
        }
    }

    @Override // com.bugsnag.android.Delivery
    public DeliveryStatus deliver(Session payload, DeliveryParams deliveryParams) {
        DeliveryStatus deliveryStatusDeliver = deliver(deliveryParams.getEndpoint(), JsonHelper.INSTANCE.serialize((JsonStream.Streamable) payload), payload.getIntegrityToken(), deliveryParams.getHeaders());
        this.logger.i(kotlin.jvm.internal.l.n("Session API request finished with status ", deliveryStatusDeliver));
        return deliveryStatusDeliver;
    }

    @Override // com.bugsnag.android.Delivery
    public DeliveryStatus deliver(EventPayload payload, DeliveryParams deliveryParams) throws IOException {
        DeliveryStatus deliveryStatusDeliver = deliver(deliveryParams.getEndpoint(), EventPayload.trimToSize$default(payload, 0, 1, null).toByteArray(), payload.getIntegrityToken(), deliveryParams.getHeaders());
        this.logger.i(kotlin.jvm.internal.l.n("Error API request finished with status ", deliveryStatusDeliver));
        return deliveryStatusDeliver;
    }

    public final DeliveryStatus deliver(String urlString, byte[] json, String integrity, Map<String, String> headers) {
        TrafficStats.setThreadStatsTag(1);
        Connectivity connectivity = this.connectivity;
        if (connectivity != null && !connectivity.hasNetworkConnection()) {
            return DeliveryStatus.UNDELIVERED;
        }
        HttpURLConnection httpURLConnectionMakeRequest = null;
        try {
            try {
                try {
                    httpURLConnectionMakeRequest = makeRequest(new URL(urlString), json, integrity, headers);
                    int responseCode = httpURLConnectionMakeRequest.getResponseCode();
                    DeliveryStatus deliveryStatusForHttpResponseCode = DeliveryStatus.INSTANCE.forHttpResponseCode(responseCode);
                    logRequestInfo(responseCode, httpURLConnectionMakeRequest, deliveryStatusForHttpResponseCode);
                    httpURLConnectionMakeRequest.disconnect();
                    return deliveryStatusForHttpResponseCode;
                } catch (OutOfMemoryError e10) {
                    this.logger.w("Encountered OOM delivering payload, falling back to persist on disk", e10);
                    DeliveryStatus deliveryStatus = DeliveryStatus.UNDELIVERED;
                    if (httpURLConnectionMakeRequest != null) {
                        httpURLConnectionMakeRequest.disconnect();
                    }
                    return deliveryStatus;
                }
            } catch (IOException e11) {
                this.logger.w("IOException encountered in request", e11);
                DeliveryStatus deliveryStatus2 = DeliveryStatus.UNDELIVERED;
                if (httpURLConnectionMakeRequest != null) {
                    httpURLConnectionMakeRequest.disconnect();
                }
                return deliveryStatus2;
            } catch (Exception e12) {
                this.logger.w("Unexpected error delivering payload", e12);
                DeliveryStatus deliveryStatus3 = DeliveryStatus.FAILURE;
                if (httpURLConnectionMakeRequest != null) {
                    httpURLConnectionMakeRequest.disconnect();
                }
                return deliveryStatus3;
            }
        } catch (Throwable th) {
            if (httpURLConnectionMakeRequest != null) {
                httpURLConnectionMakeRequest.disconnect();
            }
            throw th;
        }
    }
}
