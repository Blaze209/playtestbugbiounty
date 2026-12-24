package p365xa;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.Metadata;
import p262qc.E;

/* JADX INFO: compiled from: PushClusterModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lxa/c;", "Lcom/facebook/react/bridge/WritableMap;", "kotlin.jvm.PlatformType", "b", "(Lxa/c;)Lcom/facebook/react/bridge/WritableMap;", "sie_ps-mobile-rn-push-cluster_productionRelease"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class D {
    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap b(MockWebSocketTransitionResult mockWebSocketTransitionResult) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("success", mockWebSocketTransitionResult.getSuccess());
        if (!mockWebSocketTransitionResult.getSuccess()) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            String errorCode = mockWebSocketTransitionResult.getErrorCode();
            if (errorCode == null) {
                errorCode = "PUSH_CLUSTER_MOCK_SOCKET";
            }
            writableMapCreateMap2.putString("code", errorCode);
            String errorMessage = mockWebSocketTransitionResult.getErrorMessage();
            if (errorMessage == null) {
                errorMessage = "Unable to change Push Cluster WebSocket mode";
            }
            writableMapCreateMap2.putString("message", errorMessage);
            E e10 = E.f45250a;
            writableMapCreateMap.putMap("error", writableMapCreateMap2);
        }
        return writableMapCreateMap;
    }
}
