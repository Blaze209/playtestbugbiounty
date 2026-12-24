package com.google.android.gms.common;

import M7.C0860j;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends DialogFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Dialog f26703q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private DialogInterface.OnCancelListener f26704u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Dialog f26705v;

    public static b a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        b bVar = new b();
        Dialog dialog2 = (Dialog) C0860j.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        bVar.f26703q = dialog2;
        if (onCancelListener != null) {
            bVar.f26704u = onCancelListener;
        }
        return bVar;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f26704u;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f26703q;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f26705v == null) {
            this.f26705v = new AlertDialog.Builder((Context) C0860j.l(getActivity())).create();
        }
        return this.f26705v;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
