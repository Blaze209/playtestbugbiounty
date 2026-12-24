package p200ma;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WebSocketObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0003H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H&¢\u0006\u0004\b\u0016\u0010\nJ!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lma/d;", "", "", "", "", "headers", "Lqc/E;", "onHttpUpgraded", "(Ljava/util/Map;)V", "onConnected", "()V", "", "error", "onConnectionFailed", "(Ljava/lang/Throwable;)V", "message", "onMessageReceived", "(Ljava/lang/String;)V", "", "data", "onDataReceived", "([B)V", "onPongReceived", "", "statusCode", "onDisconnected", "(ILjava/lang/Throwable;)V", "sie_ps-mobile-native-websocket_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d {
    void onConnected();

    void onConnectionFailed(Throwable error);

    void onDataReceived(byte[] data);

    void onDisconnected(int statusCode, Throwable error);

    void onHttpUpgraded(Map<String, ? extends List<String>> headers);

    void onMessageReceived(String message);

    void onPongReceived();
}
