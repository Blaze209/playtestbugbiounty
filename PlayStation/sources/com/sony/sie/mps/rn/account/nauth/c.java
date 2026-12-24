package com.sony.sie.mps.rn.account.nauth;

import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p079eb.m;

/* JADX INFO: compiled from: NativeAuthSignIn.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static c f30035h = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f30036a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f30037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f30039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Future<Bundle> f30040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bundle f30041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.a f30042g;

    /* JADX INFO: compiled from: NativeAuthSignIn.java */
    private static class a implements Callable<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f30043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private m f30044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f30045c;

        public a(Context context) {
            this.f30043a = context;
        }

        private AccountManagerFuture<Bundle> d() {
            d dVar = this.f30045c;
            Jb.b bVar = dVar.f30048c;
            m mVar = this.f30044b;
            boolean z10 = dVar.f30046a;
            Activity activity = dVar.f30047b;
            String strA = bVar.a();
            String strB = bVar.b();
            String strE = bVar.e();
            String strD = bVar.d();
            d dVar2 = this.f30045c;
            return mVar.y(z10, activity, strA, strB, strE, strD, dVar2.f30049d, dVar2.f30050e, null, null);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bundle call() throws Ya.b, OperationCanceledException, IOException, AuthenticatorException {
            Bundle result = d().getResult();
            if (!result.getBoolean("booleanResult", false)) {
                throw com.sony.sie.mps.rn.account.ls.module.a.c(result);
            }
            com.sony.sie.mps.rn.account.ls.client.a.c().a(this.f30043a);
            return result;
        }

        public void b(d dVar) {
            this.f30045c = dVar;
        }

        public void c(m mVar) {
            this.f30044b = mVar;
        }
    }

    private c() {
    }

    public static c a() {
        return f30035h;
    }

    boolean b(Context context, ExecutorService executorService, int i10) {
        synchronized (this.f30036a) {
            try {
                if (this.f30039d != null) {
                    return false;
                }
                this.f30037b = executorService;
                this.f30038c = i10;
                this.f30039d = new a(context);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void c(m mVar, d dVar) {
        synchronized (this.f30036a) {
            try {
                a aVar = this.f30039d;
                if (aVar == null) {
                    throw new IllegalStateException("This instance has not been initialized yet.");
                }
                if (mVar == null || dVar == null) {
                    throw new IllegalArgumentException("The parameter must not be null.");
                }
                if (this.f30040e != null) {
                    throw new IllegalStateException("The sign-in task has already been invoked.");
                }
                aVar.c(mVar);
                this.f30039d.b(dVar);
                this.f30040e = this.f30037b.submit(this.f30039d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(int i10, Promise promise) {
        synchronized (this.f30036a) {
            try {
                if (this.f30041f == null || promise == null) {
                    b.a aVar = this.f30042g;
                    if (aVar == null || promise == null) {
                        Future<Bundle> future = this.f30040e;
                        if (future == null && promise != null) {
                            promise.reject(b.d(-2097151989), "No future, maybe sign-in task has not been invoked.");
                        } else if (!future.isCancelled() || promise == null) {
                            try {
                                Bundle bundle = this.f30040e.get(i10, TimeUnit.MILLISECONDS);
                                this.f30041f = bundle;
                                if (promise != null) {
                                    promise.resolve(com.sony.sie.mps.rn.account.ls.module.a.a(bundle));
                                }
                            } catch (Exception e10) {
                                e = e10;
                                if (promise != null) {
                                    if (this.f30042g == null) {
                                        if ((e instanceof ExecutionException) && (e.getCause() instanceof Exception)) {
                                            e = (Exception) e.getCause();
                                        }
                                        this.f30042g = b.a(e);
                                    }
                                    promise.reject(this.f30042g.a(), this.f30042g.getMessage());
                                }
                            }
                        } else {
                            promise.reject(b.d(-2097151985), "Sign-in task was cancelled.");
                        }
                    } else {
                        promise.reject(aVar.a(), this.f30042g.getMessage());
                    }
                } else {
                    promise.resolve(Arguments.createMap());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
