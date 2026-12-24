package p156jb;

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

/* JADX INFO: compiled from: BrowserDelegateApiTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c<V> extends b<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f37690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f37691f;

    public c(Context context, AccountManagerCallback<V> accountManagerCallback, Handler handler) {
        super(accountManagerCallback, handler);
        this.f37690e = new Object();
        this.f37691f = new Handler(context.getMainLooper());
    }

    public Bundle r(Activity activity, Class<? extends Activity> cls, Uri uri, d dVar) throws OperationCanceledException, Kb.d {
        a aVar = new a(this.f37691f, this.f37690e);
        p231ob.a aVarA = p231ob.a.a();
        try {
            try {
                synchronized (this.f37690e) {
                    try {
                        Intent intent = new Intent(activity, cls);
                        intent.putExtra("EGH", true);
                        if (TextUtils.isEmpty(dVar.h())) {
                            intent.putExtra("GnH", uri.toString());
                        } else {
                            intent.putExtra("GnH", uri.buildUpon().appendQueryParameter("cid", dVar.h()).build().toString());
                        }
                        try {
                            aVarA.c(aVar);
                            activity.startActivity(intent);
                            h.c(this.f37690e);
                        } catch (RuntimeException e10) {
                            o.o(c.class.getSimpleName(), "Caught the exception. %s: %s", e10.getClass().getSimpleName(), e10.getMessage());
                            throw new OperationCanceledException(e10);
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
