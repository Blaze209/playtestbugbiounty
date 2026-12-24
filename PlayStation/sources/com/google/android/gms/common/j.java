package com.google.android.gms.common;

import M7.C0860j;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h;
import androidx.fragment.app.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class j extends DialogInterfaceOnCancelListenerC1429h {

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private Dialog f26832M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private DialogInterface.OnCancelListener f26833N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private Dialog f26834O0;

    public static j A2(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        j jVar = new j();
        Dialog dialog2 = (Dialog) C0860j.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        jVar.f26832M0 = dialog2;
        if (onCancelListener != null) {
            jVar.f26833N0 = onCancelListener;
        }
        return jVar;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f26833N0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h
    public Dialog r2(Bundle bundle) {
        Dialog dialog = this.f26832M0;
        if (dialog != null) {
            return dialog;
        }
        x2(false);
        if (this.f26834O0 == null) {
            this.f26834O0 = new AlertDialog.Builder((Context) C0860j.l(F())).create();
        }
        return this.f26834O0;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h
    public void z2(q qVar, String str) {
        super.z2(qVar, str);
    }
}
