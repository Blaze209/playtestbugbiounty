package p216nb;

import Lb.d;
import Ob.h;
import Ob.o;
import android.accounts.AccountManagerCallback;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import p261qb.b;
import p291sb.a;

/* JADX INFO: compiled from: WebViewDelegateApiTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c<V> extends b<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f40903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f40904f;

    public c(Context context, AccountManagerCallback<V> accountManagerCallback, Handler handler) {
        super(accountManagerCallback, handler);
        this.f40903e = new Object();
        this.f40904f = new Handler(context.getMainLooper());
    }

    public Bundle r(Activity activity, Class<? extends Activity> cls, Uri uri, Uri uri2, d dVar) throws OperationCanceledException, Kb.d {
        a aVar = new a(this.f40904f, this.f40903e);
        p231ob.a aVarA = p231ob.a.a();
        try {
            try {
                synchronized (this.f40903e) {
                    try {
                        Intent intent = new Intent(activity, cls);
                        intent.putExtra("EGH", true);
                        if (TextUtils.isEmpty(dVar.h())) {
                            intent.putExtra("GnH", uri.toString());
                        } else {
                            intent.putExtra("GnH", uri.buildUpon().appendQueryParameter("cid", dVar.h()).build().toString());
                        }
                        intent.putExtra("jYf", uri2.toString());
                        try {
                            try {
                                aVarA.c(aVar);
                                activity.startActivity(intent);
                                h.c(this.f40903e);
                            } catch (RuntimeException e10) {
                                o.o(c.class.getSimpleName(), "Caught the exception. %s: %s", e10.getClass().getSimpleName(), e10.getMessage());
                                throw new OperationCanceledException(e10);
                            }
                        } catch (Exception e11) {
                            throw new OperationCanceledException(e11);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVarA.f();
                if (aVar.a().intValue() != 0) {
                    return aVar.b();
                }
                if (!aVar.b().containsKey("pD3")) {
                    throw new OperationCanceledException();
                }
                int i10 = aVar.b().getInt("pD3");
                if (Db.b.b(i10)) {
                    throw new OperationCanceledException();
                }
                Bundle bundleB = aVar.b();
                if (bundleB.containsKey("mzX")) {
                    Kb.d dVar2 = new Kb.d(i10);
                    dVar2.c(bundleB.getString("mzX"));
                    throw dVar2;
                }
                if (bundleB.containsKey("PcM")) {
                    throw new OperationCanceledException(bundleB.getString("PcM"));
                }
                throw new Kb.d(i10);
            } catch (InterruptedException unused) {
                throw new OperationCanceledException();
            }
        } catch (Throwable th2) {
            aVarA.f();
            throw th2;
        }
    }
}
