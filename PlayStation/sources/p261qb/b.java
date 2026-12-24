package p261qb;

import android.accounts.AccountManagerCallback;
import android.os.Handler;

/* JADX INFO: compiled from: AccountManagerCallbackApiTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<V> extends e<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AccountManagerCallback<V> f45233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f45234d;

    public b(AccountManagerCallback<V> accountManagerCallback, Handler handler) {
        this.f45233c = accountManagerCallback;
        this.f45234d = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.f45233c.run(e());
    }

    @Override // p261qb.e
    public V j(p201mb.b bVar, Exception exc) {
        try {
            return (V) super.j(bVar, exc);
        } finally {
            p();
        }
    }

    @Override // p261qb.e
    public V k(p201mb.b bVar, V v10) {
        try {
            return (V) super.k(bVar, v10);
        } finally {
            p();
        }
    }

    public void p() {
        if (this.f45233c != null) {
            this.f45234d.post(new Runnable() { // from class: qb.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45232q.q();
                }
            });
        }
    }
}
