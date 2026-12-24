package p141ib;

import android.os.Bundle;
import android.os.Handler;
import p079eb.j;
import p079eb.m;

/* JADX INFO: compiled from: OnSsoEventListenerItem.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f37103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f37104b;

    public i(j jVar, Handler handler) {
        this.f37103a = jVar;
        this.f37104b = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(m.a aVar, Bundle bundle) {
        this.f37103a.e(aVar, bundle);
    }

    public void c(final m.a aVar, final Bundle bundle) {
        j jVar = this.f37103a;
        if (jVar == null) {
            return;
        }
        Handler handler = this.f37104b;
        if (handler != null) {
            handler.post(new Runnable() { // from class: ib.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f37100q.b(aVar, bundle);
                }
            });
        } else {
            jVar.e(aVar, bundle);
        }
    }
}
