package com.playstation.party.signalingclient;

import com.google.gson.f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p200ma.b;
import p200ma.c;
import p200ma.d;
import p215na.C3028c;
import p262qc.E;

/* JADX INFO: compiled from: WebSocketClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0003J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u000fJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001bH\u0086 ¢\u0006\u0004\b \u0010\u001eJ\u0018\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001bH\u0086 ¢\u0006\u0004\b!\u0010\u001eJ\u0018\u0010\"\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001bH\u0086 ¢\u0006\u0004\b\"\u0010\u001eJ \u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b#\u0010$J)\u0010'\u001a\u00020\t2\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040%0\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u000fJ\u0017\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010\u0003J!\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b5\u00106R\u0016\u0010\u001f\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/playstation/party/signalingclient/WebSocketClient;", "Lma/d;", "<init>", "()V", "", "json", "", "toMap", "(Ljava/lang/String;)Ljava/util/Map;", "Lqc/E;", "callNativeOnConnected", "callNativeOnConnectionFailed", "callNativeOnDisconnected", "message", "callNativeOnMessageReceived", "(Ljava/lang/String;)V", "url", "headersJson", "", "timeoutMillis", "", "connect", "(Ljava/lang/String;Ljava/lang/String;I)Z", "isConnected", "()Z", "disconnect", "send", "", "nativePtr", "setNativeObserverPtr", "(J)V", "ptr", "nativeOnConnected", "nativeOnConnectionFailed", "nativeOnDisconnected", "nativeOnMessageReceived", "(JLjava/lang/String;)V", "", "headers", "onHttpUpgraded", "(Ljava/util/Map;)V", "onConnected", "", "error", "onConnectionFailed", "(Ljava/lang/Throwable;)V", "onMessageReceived", "", "data", "onDataReceived", "([B)V", "onPongReceived", "statusCode", "onDisconnected", "(ILjava/lang/Throwable;)V", "J", "", "lock", "Ljava/lang/Object;", "Lma/c;", "webSocket", "Lma/c;", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebSocketClient implements d {
    private final Object lock = new Object();
    private long ptr;
    private c webSocket;

    /* JADX INFO: compiled from: WebSocketClient.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/playstation/party/signalingclient/WebSocketClient$a", "Lcom/google/gson/reflect/a;", "", "", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends com.google.gson.reflect.a<Map<String, ? extends String>> {
        a() {
        }
    }

    private final void callNativeOnConnected() {
        nativeOnConnected(this.ptr);
    }

    private final void callNativeOnConnectionFailed() {
        nativeOnConnectionFailed(this.ptr);
    }

    private final void callNativeOnDisconnected() {
        nativeOnDisconnected(this.ptr);
    }

    private final void callNativeOnMessageReceived(String message) {
        nativeOnMessageReceived(this.ptr, message);
    }

    private final Map<String, String> toMap(String json) {
        Object objK = new f().k(json, new a().getType());
        l.f(objK, "fromJson(...)");
        return (Map) objK;
    }

    public final boolean connect(String url, String headersJson, int timeoutMillis) {
        l.g(url, "url");
        l.g(headersJson, "headersJson");
        C3028c.f40820a.a(url + " " + headersJson + " " + timeoutMillis);
        try {
            disconnect();
            b bVar = new b(url, toMap(headersJson), timeoutMillis, true);
            this.webSocket = bVar;
            bVar.d(this);
            c cVar = this.webSocket;
            if (cVar == null) {
                return true;
            }
            cVar.connect();
            return true;
        } catch (Exception e10) {
            C3028c.f40820a.c("connect() failed. " + e10);
            return false;
        }
    }

    public final void disconnect() {
        c cVar = this.webSocket;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final boolean isConnected() {
        c cVar = this.webSocket;
        if (cVar != null) {
            return cVar.g();
        }
        return false;
    }

    public final native void nativeOnConnected(long ptr);

    public final native void nativeOnConnectionFailed(long ptr);

    public final native void nativeOnDisconnected(long ptr);

    public final native void nativeOnMessageReceived(long ptr, String message);

    @Override // p200ma.d
    public void onConnected() {
        synchronized (this.lock) {
            C3028c.f40820a.a("onConnected(" + this.ptr + ")");
            if (this.ptr == 0) {
                return;
            }
            callNativeOnConnected();
            E e10 = E.f45250a;
        }
    }

    @Override // p200ma.d
    public void onConnectionFailed(Throwable error) {
        l.g(error, "error");
        synchronized (this.lock) {
            C3028c.f40820a.a("onConnectionFailed(" + this.ptr + "): " + error.getMessage());
            if (this.ptr == 0) {
                return;
            }
            callNativeOnConnectionFailed();
            E e10 = E.f45250a;
        }
    }

    @Override // p200ma.d
    public void onDataReceived(byte[] data) {
        l.g(data, "data");
        C3028c.f40820a.a("onDataReceived");
    }

    @Override // p200ma.d
    public void onDisconnected(int statusCode, Throwable error) {
        synchronized (this.lock) {
            try {
                C3028c.f40820a.a("onDisconnected(" + this.ptr + "): [" + statusCode + "] " + (error != null ? error.getMessage() : null));
                if (this.ptr == 0) {
                    return;
                }
                callNativeOnDisconnected();
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p200ma.d
    public void onHttpUpgraded(Map<String, ? extends List<String>> headers) {
        l.g(headers, "headers");
    }

    @Override // p200ma.d
    public void onMessageReceived(String message) {
        l.g(message, "message");
        synchronized (this.lock) {
            C3028c.f40820a.a("onMessageReceived(" + this.ptr + ")");
            if (this.ptr == 0) {
                return;
            }
            callNativeOnMessageReceived(message);
            E e10 = E.f45250a;
        }
    }

    @Override // p200ma.d
    public void onPongReceived() {
        C3028c.f40820a.a("onPongReceived");
    }

    public final void send(String message) {
        l.g(message, "message");
        c cVar = this.webSocket;
        if (cVar != null) {
            cVar.b(message);
        }
    }

    public final void setNativeObserverPtr(long nativePtr) {
        synchronized (this.lock) {
            C3028c.f40820a.a("setNativeObserverPtr: " + nativePtr);
            this.ptr = nativePtr;
            E e10 = E.f45250a;
        }
    }
}
