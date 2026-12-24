package com.facebook.react.modules.dialog;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h;
import com.facebook.react.C1934n;
import com.facebook.react.C1936p;
import p067e.j;
import p355x0.v;

/* JADX INFO: compiled from: AlertFragment.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends DialogInterfaceOnCancelListenerC1429h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private final DialogModule.b f24866M0;

    /* JADX INFO: compiled from: AlertFragment.java */
    class a extends C1371a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f24867d;

        a(TextView textView) {
            this.f24867d = textView;
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, v vVar) {
            super.g(this.f24867d, vVar);
            vVar.t0(true);
        }
    }

    public b() {
        this.f24866M0 = null;
    }

    private static Dialog A2(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
        androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(context);
        if (bundle.containsKey("title")) {
            aVar.b(D2(context, (String) p009a6.a.c(bundle.getString("title"))));
        }
        if (bundle.containsKey("button_positive")) {
            aVar.i(bundle.getString("button_positive"), onClickListener);
        }
        if (bundle.containsKey("button_negative")) {
            aVar.f(bundle.getString("button_negative"), onClickListener);
        }
        if (bundle.containsKey("button_neutral")) {
            aVar.g(bundle.getString("button_neutral"), onClickListener);
        }
        if (bundle.containsKey("message")) {
            aVar.e(bundle.getString("message"));
        }
        if (bundle.containsKey("items")) {
            aVar.d(bundle.getCharSequenceArray("items"), onClickListener);
        }
        return aVar.create();
    }

    @Deprecated(forRemoval = true, since = "0.75.0")
    private static Dialog B2(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        if (bundle.containsKey("title")) {
            builder.setCustomTitle(D2(context, (String) p009a6.a.c(bundle.getString("title"))));
        }
        if (bundle.containsKey("button_positive")) {
            builder.setPositiveButton(bundle.getString("button_positive"), onClickListener);
        }
        if (bundle.containsKey("button_negative")) {
            builder.setNegativeButton(bundle.getString("button_negative"), onClickListener);
        }
        if (bundle.containsKey("button_neutral")) {
            builder.setNeutralButton(bundle.getString("button_neutral"), onClickListener);
        }
        if (bundle.containsKey("message")) {
            builder.setMessage(bundle.getString("message"));
        }
        if (bundle.containsKey("items")) {
            builder.setItems(bundle.getCharSequenceArray("items"), onClickListener);
        }
        return builder.create();
    }

    public static Dialog C2(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
        return E2(context) ? A2(context, bundle, onClickListener) : B2(context, bundle, onClickListener);
    }

    private static View D2(Context context, String str) {
        View viewInflate = LayoutInflater.from(context).inflate(C1936p.f24977a, (ViewGroup) null);
        TextView textView = (TextView) p009a6.a.c((TextView) viewInflate.findViewById(C1934n.f24960k));
        textView.setText(str);
        textView.setFocusable(true);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setAccessibilityHeading(true);
        } else {
            C1382f0.n0(textView, new a(textView));
        }
        return viewInflate;
    }

    private static boolean E2(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(j.f31660y0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(j.f31433D0);
        typedArrayObtainStyledAttributes.recycle();
        return zHasValue;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        DialogModule.b bVar = this.f24866M0;
        if (bVar != null) {
            bVar.onClick(dialogInterface, i10);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogModule.b bVar = this.f24866M0;
        if (bVar != null) {
            bVar.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1429h
    public Dialog r2(Bundle bundle) {
        return C2(N1(), O1(), this);
    }

    @SuppressLint({"ValidFragment"})
    public b(DialogModule.b bVar, Bundle bundle) {
        this.f24866M0 = bVar;
        V1(bundle);
    }
}
