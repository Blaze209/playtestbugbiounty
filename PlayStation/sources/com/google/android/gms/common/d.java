package com.google.android.gms.common;

import M7.C0860j;
import M7.v;
import M7.y;
import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.InterfaceC2027i;
import com.google.android.gms.common.api.internal.U;
import com.google.android.gms.common.api.internal.V;
import com.google.android.gms.common.api.internal.Y;
import com.google.errorprone.annotations.RestrictedInheritance;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import p213n8.AbstractC3022l;
import p213n8.C3025o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {Z7.c.class, Z7.d.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
public class d extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26712c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f26710e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f26711f = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f26709d = e.f26713a;

    public static d n() {
        return f26711f;
    }

    @Override // com.google.android.gms.common.e
    public Intent b(Context context, int i10, String str) {
        return super.b(context, i10, str);
    }

    @Override // com.google.android.gms.common.e
    public PendingIntent c(Context context, int i10, int i11) {
        return super.c(context, i10, i11);
    }

    @Override // com.google.android.gms.common.e
    public final String e(int i10) {
        return super.e(i10);
    }

    @Override // com.google.android.gms.common.e
    @ResultIgnorabilityUnspecified
    public int g(Context context) {
        return super.g(context);
    }

    @Override // com.google.android.gms.common.e
    public int h(Context context, int i10) {
        return super.h(context, i10);
    }

    @Override // com.google.android.gms.common.e
    public final boolean j(int i10) {
        return super.j(i10);
    }

    public Dialog k(Activity activity, int i10, int i11) {
        return l(activity, i10, i11, null);
    }

    public Dialog l(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        return r(activity, i10, y.b(activity, b(activity, i10, "d"), i11), onCancelListener, null);
    }

    public PendingIntent m(Context context, a aVar) {
        return aVar.s() ? aVar.r() : c(context, aVar.i(), 0);
    }

    public AbstractC3022l<Void> o(Activity activity) {
        int i10 = f26709d;
        C0860j.e("makeGooglePlayServicesAvailable must be called from the main thread");
        int iH = h(activity, i10);
        if (iH == 0) {
            return C3025o.f(null);
        }
        Y yT = Y.t(activity);
        yT.s(new a(iH, null), 0);
        return yT.u();
    }

    @ResultIgnorabilityUnspecified
    public boolean p(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogL = l(activity, i10, i11, onCancelListener);
        if (dialogL == null) {
            return false;
        }
        u(activity, dialogL, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void q(Context context, int i10) {
        v(context, i10, null, d(context, i10, 0, "n"));
    }

    final Dialog r(Context context, int i10, y yVar, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder;
        AlertDialog.Builder builder2 = null;
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        if ("Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(context, 5);
        }
        if (builder2 == null) {
            builder2 = builder;
            builder2 = new AlertDialog.Builder(context);
        }
        builder2 = builder;
        builder2.setMessage(v.c(context, i10));
        if (onCancelListener != null) {
            builder2.setOnCancelListener(onCancelListener);
        }
        String strB = v.b(context, i10);
        DialogInterface.OnClickListener onClickListener2 = yVar;
        if (strB != null) {
            if (yVar == null) {
                onClickListener2 = onClickListener;
            }
            builder2.setPositiveButton(strB, onClickListener2);
        }
        String strF = v.f(context, i10);
        if (strF != null) {
            builder2.setTitle(strF);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i10)), new IllegalArgumentException());
        return builder2.create();
    }

    public final Dialog s(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(v.c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        u(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    @ResultIgnorabilityUnspecified
    public final V t(Context context, U u10) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        V v10 = new V(u10);
        Z7.g.q(context, v10, intentFilter);
        v10.a(context);
        if (i(context, "com.google.android.gms")) {
            return v10;
        }
        u10.a();
        v10.b();
        return null;
    }

    final void u(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof androidx.fragment.app.j) {
                j.A2(dialog, onCancelListener).z2(((androidx.fragment.app.j) activity).i0(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        b.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    final void v(Context context, int i10, String str, PendingIntent pendingIntent) {
        int i11;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i10), null), new IllegalArgumentException());
        if (i10 == 18) {
            w(context);
            return;
        }
        if (pendingIntent == null) {
            if (i10 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = v.e(context, i10);
        String strD = v.d(context, i10);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) C0860j.l(context.getSystemService("notification"));
        androidx.core.app.m.e eVarR = new androidx.core.app.m.e(context).E(true).j(true).s(strE).R(new androidx.core.app.m.c().m(strD));
        if (T7.g.c(context)) {
            C0860j.o(T7.l.e());
            eVarR.N(context.getApplicationInfo().icon).I(2);
            if (T7.g.d(context)) {
                eVarR.a(J7.a.f4294a, resources.getString(J7.b.f4309o), pendingIntent);
            } else {
                eVarR.q(pendingIntent);
            }
        } else {
            eVarR.N(R.drawable.stat_sys_warning).T(resources.getString(J7.b.f4302h)).Y(System.currentTimeMillis()).q(pendingIntent).r(strD);
        }
        if (T7.l.h()) {
            C0860j.o(T7.l.h());
            synchronized (f26710e) {
                str2 = this.f26712c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(J7.b.f4301g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVarR.m(str2);
        }
        Notification notificationD = eVarR.d();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            g.f26717b.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationD);
    }

    final void w(Context context) {
        new k(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    @ResultIgnorabilityUnspecified
    public final boolean x(Activity activity, InterfaceC2027i interfaceC2027i, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogR = r(activity, i10, y.c(interfaceC2027i, b(activity, i10, "d"), 2), onCancelListener, null);
        if (dialogR == null) {
            return false;
        }
        u(activity, dialogR, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean y(Context context, a aVar, int i10) {
        PendingIntent pendingIntentM;
        if (V7.a.a(context) || (pendingIntentM = m(context, aVar)) == null) {
            return false;
        }
        v(context, aVar.i(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentM, i10, true), Z7.h.f12799a | 134217728));
        return true;
    }
}
