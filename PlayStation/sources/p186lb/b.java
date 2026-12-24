package p186lb;

import Ob.o;
import android.accounts.AccountManagerCallback;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import java.io.IOException;
import p276rb.a;

/* JADX INFO: compiled from: SsoServiceClientDelegateApiTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<V> extends p261qb.b<V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f39218g = "b";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f39219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f39220f;

    public b(Context context, Intent intent, AccountManagerCallback<V> accountManagerCallback, Handler handler, a aVar) {
        super(accountManagerCallback, handler);
        this.f39219e = aVar;
        this.f39220f = new d(context, intent);
    }

    private void r(Exception exc) {
        if (t().r()) {
            t().s(t().g(exc));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void s(V v10) {
        if (t().r()) {
            if (v10 instanceof Bundle) {
                t().s((Bundle) v10);
            } else {
                t().s(null);
            }
        }
    }

    @Override // p261qb.e
    protected void f(int i10, String str) throws OperationCanceledException, IOException, AuthenticatorException {
        if (i10 == 4) {
            throw new OperationCanceledException();
        }
        super.f(i10, str);
    }

    @Override // p261qb.b, p261qb.e
    public V j(p201mb.b bVar, Exception exc) {
        o.g(f39218g, "postExecute", exc);
        try {
            try {
                V v10 = (V) super.j(bVar, exc);
                s(v10);
                this.f39220f.d().G4();
                return v10;
            } catch (Exception e10) {
                r(e10);
                throw e10;
            }
        } catch (Throwable th) {
            this.f39220f.d().G4();
            throw th;
        }
    }

    @Override // p261qb.b, p261qb.e
    public V k(p201mb.b bVar, V v10) {
        String str = f39218g;
        o.f(str, "postExecute");
        try {
            if (t().r()) {
                o.f(str, "The AA flow is not completed.");
            }
            return (V) super.k(bVar, v10);
        } finally {
            this.f39220f.d().G4();
        }
    }

    public a t() {
        return this.f39219e;
    }

    public d u() {
        return this.f39220f;
    }
}
