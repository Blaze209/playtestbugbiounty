package io.invertase.firebase.messaging;

import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.U;

/* JADX INFO: loaded from: classes2.dex */
public interface ReactNativeFirebaseMessagingStore {
    void clearFirebaseMessage(String str);

    @Deprecated
    U getFirebaseMessage(String str);

    WritableMap getFirebaseMessageMap(String str);

    void storeFirebaseMessage(U u10);
}
