package p291sb;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: compiled from: ActivityResponseReceiver.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends ResultReceiver {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f46222q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Integer f46223u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Bundle f46224v;

    public a(Handler handler, Object obj) {
        super(handler);
        this.f46223u = null;
        this.f46224v = null;
        this.f46222q = obj;
    }

    public Integer a() {
        return this.f46223u;
    }

    public Bundle b() {
        return this.f46224v;
    }

    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int i10, Bundle bundle) {
        super.onReceiveResult(i10, bundle);
        this.f46223u = Integer.valueOf(i10);
        this.f46224v = bundle;
        synchronized (this.f46222q) {
            this.f46222q.notifyAll();
        }
    }
}
