package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: FragmentHostCallback.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class n<E> extends Q0.k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Activity f16958q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Context f16959u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Handler f16960v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f16961w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final q f16962x;

    n(j jVar) {
        this(jVar, jVar, new Handler(), 0);
    }

    @Override // Q0.k
    public View h(int i10) {
        return null;
    }

    @Override // Q0.k
    public boolean j() {
        return true;
    }

    Activity k() {
        return this.f16958q;
    }

    Context l() {
        return this.f16959u;
    }

    public Handler n() {
        return this.f16960v;
    }

    public abstract E s();

    public LayoutInflater v() {
        return LayoutInflater.from(this.f16959u);
    }

    public void x(i iVar, Intent intent, int i10, Bundle bundle) {
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.b.o(this.f16959u, intent, bundle);
    }

    n(Activity activity, Context context, Handler handler, int i10) {
        this.f16962x = new r();
        this.f16958q = activity;
        this.f16959u = (Context) p340w0.f.h(context, "context == null");
        this.f16960v = (Handler) p340w0.f.h(handler, "handler == null");
        this.f16961w = i10;
    }

    public void z() {
    }

    public void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
