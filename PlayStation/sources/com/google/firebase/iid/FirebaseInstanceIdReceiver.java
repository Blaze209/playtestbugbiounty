package com.google.firebase.iid;

import K7.AbstractC0796b;
import K7.C0795a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.C2059m;
import com.google.firebase.messaging.J;
import java.util.concurrent.ExecutionException;
import p213n8.C3025o;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC0796b {
    private static Intent f(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // K7.AbstractC0796b
    protected int b(Context context, C0795a c0795a) {
        try {
            return ((Integer) C3025o.a(new C2059m(context).k(c0795a.i()))).intValue();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e10);
            return 500;
        }
    }

    @Override // K7.AbstractC0796b
    protected void c(Context context, Bundle bundle) {
        Intent intentF = f(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (J.B(intentF)) {
            J.s(intentF);
        }
    }
}
