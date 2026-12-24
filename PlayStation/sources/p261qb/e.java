package p261qb;

import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.os.Bundle;
import java.io.IOException;
import p095fb.a;
import p201mb.b;

/* JADX INFO: compiled from: ApiTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c<V> f45242a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f45243b = false;

    protected Bundle a(a aVar, Activity activity) {
        Bundle bundleG = p291sb.e.g(aVar.a());
        if (activity == null && bundleG.containsKey("intent") && !bundleG.containsKey("9qz")) {
            bundleG.putInt("9qz", -2131755004);
        }
        return bundleG;
    }

    public final V b(b bVar) {
        this.f45243b = true;
        return i(bVar);
    }

    protected abstract V c(b bVar, Exception exc);

    protected abstract V d(b bVar, V v10);

    protected c<V> e() {
        return this.f45242a;
    }

    protected void f(int i10, String str) throws IOException, AuthenticatorException {
        if (i10 == 3) {
            throw new IOException(str);
        }
        if (i10 == 6) {
            throw new UnsupportedOperationException(str);
        }
        if (i10 == 5) {
            throw new AuthenticatorException(str);
        }
        if (i10 != 7) {
            throw new AuthenticatorException(str);
        }
        throw new IllegalArgumentException(str);
    }

    protected void g(Bundle bundle) throws a, OperationCanceledException, IOException, AuthenticatorException {
        if (bundle == null) {
            throw new OperationCanceledException("No bundle");
        }
        if (bundle.getBoolean("booleanResult")) {
            return;
        }
        int i10 = bundle.getInt("errorCode", -1);
        if (i10 <= 0) {
            throw new a(bundle);
        }
        f(i10, bundle.getString("errorMessage"));
    }

    protected void h(c<V> cVar) {
        this.f45242a = cVar;
    }

    protected abstract V i(b bVar);

    public V j(b bVar, Exception exc) {
        this.f45242a.b();
        return c(bVar, exc);
    }

    public V k(b bVar, V v10) {
        this.f45242a.b();
        return d(bVar, v10);
    }

    public boolean l() {
        return this.f45243b;
    }

    protected abstract void m(b bVar);

    protected void n(b bVar) {
        m(bVar);
    }
}
