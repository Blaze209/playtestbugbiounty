package com.google.android.gms.common.api.internal;

import L7.a.b;
import L7.m;
import M7.C0860j;
import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2017d<R extends L7.m, A extends L7.a.b> extends BasePendingResult<R> implements InterfaceC2019e<R> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final L7.a.c<A> f26594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final L7.a<?> f26595q;

    protected AbstractC2017d(L7.a<?> aVar, L7.g gVar) {
        super((L7.g) C0860j.m(gVar, "GoogleApiClient must not be null"));
        C0860j.m(aVar, "Api must not be null");
        this.f26594p = aVar.b();
        this.f26595q = aVar;
    }

    private void p(RemoteException remoteException) {
        q(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    public /* bridge */ /* synthetic */ void a(Object obj) {
        super.g((L7.m) obj);
    }

    protected abstract void m(A a10);

    public final void o(A a10) throws DeadObjectException {
        try {
            m(a10);
        } catch (DeadObjectException e10) {
            p(e10);
            throw e10;
        } catch (RemoteException e11) {
            p(e11);
        }
    }

    public final void q(Status status) {
        C0860j.b(!status.t(), "Failed result must not be success");
        R rD = d(status);
        g(rD);
        n(rD);
    }

    protected void n(R r10) {
    }
}
