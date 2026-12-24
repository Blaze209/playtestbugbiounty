package p261qb;

import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.os.Looper;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: AccountManagerFutureWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public class c<V> implements AccountManagerFuture<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future<V> f45235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f45236b = false;

    public c(Future<V> future) {
        this.f45235a = future;
    }

    private V a(Long l10, TimeUnit timeUnit) throws OperationCanceledException {
        try {
            try {
                try {
                    if (!this.f45236b && Looper.getMainLooper().equals(Looper.myLooper())) {
                        throw new IllegalStateException("calling this from your main thread can lead to blocking");
                    }
                    if (l10 != null) {
                        V v10 = this.f45235a.get(l10.longValue(), timeUnit);
                        cancel(true);
                        return v10;
                    }
                    V v11 = this.f45235a.get();
                    cancel(true);
                    return v11;
                } catch (IllegalStateException | InterruptedException | TimeoutException unused) {
                    cancel(true);
                    throw new OperationCanceledException();
                }
            } catch (CancellationException unused2) {
                throw new OperationCanceledException();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause instanceof CancellationException) {
                    throw new OperationCanceledException();
                }
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                if (cause instanceof UnsupportedOperationException) {
                    throw new AuthenticatorException(cause);
                }
                if (cause instanceof AuthenticatorException) {
                    throw ((AuthenticatorException) cause);
                }
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                if (cause instanceof OperationCanceledException) {
                    throw ((OperationCanceledException) cause);
                }
                if (cause instanceof IllegalArgumentException) {
                    throw new OperationCanceledException(cause);
                }
                if (cause instanceof IllegalStateException) {
                    throw new OperationCanceledException(cause);
                }
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IllegalStateException(cause);
            }
        } catch (Throwable th) {
            cancel(true);
            throw th;
        }
    }

    public void b() {
        this.f45236b = true;
    }

    @Override // android.accounts.AccountManagerFuture
    public boolean cancel(boolean z10) {
        return this.f45235a.cancel(z10);
    }

    @Override // android.accounts.AccountManagerFuture
    public V getResult() {
        return a(null, null);
    }

    @Override // android.accounts.AccountManagerFuture
    public boolean isCancelled() {
        return this.f45235a.isCancelled();
    }

    @Override // android.accounts.AccountManagerFuture
    public boolean isDone() {
        return this.f45235a.isDone();
    }

    @Override // android.accounts.AccountManagerFuture
    public V getResult(long j10, TimeUnit timeUnit) {
        return a(Long.valueOf(j10), timeUnit);
    }
}
