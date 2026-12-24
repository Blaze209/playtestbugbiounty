package io.invertase.firebase.messaging;

import android.content.Intent;
import com.facebook.react.AbstractServiceC1927g;
import com.google.firebase.messaging.U;
import io.invertase.firebase.common.ReactNativeFirebaseJSON;

/* JADX INFO: loaded from: classes2.dex */
public class ReactNativeFirebaseMessagingHeadlessService extends AbstractServiceC1927g {
    private static final String TASK_KEY = "ReactNativeFirebaseMessagingHeadlessTask";
    private static final long TIMEOUT_DEFAULT = 60000;
    private static final String TIMEOUT_JSON_KEY = "messaging_android_headless_task_timeout";

    @Override // com.facebook.react.AbstractServiceC1927g
    protected p256q6.a getTaskConfig(Intent intent) {
        if (intent.getExtras() == null) {
            return null;
        }
        return new p256q6.a(TASK_KEY, ReactNativeFirebaseMessagingSerializer.remoteMessageToWritableMap((U) intent.getParcelableExtra("message")), ReactNativeFirebaseJSON.getSharedInstance().getLongValue(TIMEOUT_JSON_KEY, TIMEOUT_DEFAULT), true);
    }
}
