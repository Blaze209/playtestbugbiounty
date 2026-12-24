package androidx.media3.session;

import T8.AbstractC1093y;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import java.util.ArrayList;
import p037c1.C1774a;
import p037c1.C1777d;

/* JADX INFO: loaded from: classes.dex */
class ConnectionState {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f18269l = p037c1.S.L0(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f18270m = p037c1.S.L0(1);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f18271n = p037c1.S.L0(2);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f18272o = p037c1.S.L0(9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f18273p = p037c1.S.L0(3);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f18274q = p037c1.S.L0(4);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f18275r = p037c1.S.L0(5);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18276s = p037c1.S.L0(6);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f18277t = p037c1.S.L0(11);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f18278u = p037c1.S.L0(7);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f18279v = p037c1.S.L0(8);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f18280w = p037c1.S.L0(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IMediaSession f18283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f18284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X6 f18285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Z0.N.b f18286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z0.N.b f18287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f18288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f18289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PlayerInfo f18290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC1093y<C1483b> f18291k;

    private final class InProcessBinder extends Binder {
        private InProcessBinder() {
        }

        public ConnectionState a() {
            return ConnectionState.this;
        }
    }

    public ConnectionState(int i10, int i11, IMediaSession iMediaSession, PendingIntent pendingIntent, AbstractC1093y<C1483b> abstractC1093y, X6 x10, Z0.N.b bVar, Z0.N.b bVar2, Bundle bundle, Bundle bundle2, PlayerInfo playerInfo) {
        this.f18281a = i10;
        this.f18282b = i11;
        this.f18283c = iMediaSession;
        this.f18284d = pendingIntent;
        this.f18291k = abstractC1093y;
        this.f18285e = x10;
        this.f18286f = bVar;
        this.f18287g = bVar2;
        this.f18288h = bundle;
        this.f18289i = bundle2;
        this.f18290j = playerInfo;
    }

    public static ConnectionState b(Bundle bundle) {
        IBinder binder = bundle.getBinder(f18280w);
        if (binder instanceof InProcessBinder) {
            return ((InProcessBinder) binder).a();
        }
        int i10 = bundle.getInt(f18269l, 0);
        final int i11 = bundle.getInt(f18279v, 0);
        IBinder iBinder = (IBinder) C1774a.f(androidx.core.app.h.a(bundle, f18270m));
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f18271n);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f18272o);
        AbstractC1093y abstractC1093yD = parcelableArrayList != null ? C1777d.d(new S8.f() { // from class: androidx.media3.session.i
            @Override // S8.f
            public final Object apply(Object obj) {
                return ConnectionState.c(i11, (Bundle) obj);
            }
        }, parcelableArrayList) : AbstractC1093y.z();
        Bundle bundle2 = bundle.getBundle(f18273p);
        X6 x6E = bundle2 == null ? X6.f18972b : X6.e(bundle2);
        Bundle bundle3 = bundle.getBundle(f18275r);
        Z0.N.b bVarE = bundle3 == null ? Z0.N.b.f11946b : Z0.N.b.e(bundle3);
        Bundle bundle4 = bundle.getBundle(f18274q);
        Z0.N.b bVarE2 = bundle4 == null ? Z0.N.b.f11946b : Z0.N.b.e(bundle4);
        Bundle bundle5 = bundle.getBundle(f18276s);
        Bundle bundle6 = bundle.getBundle(f18277t);
        Bundle bundle7 = bundle.getBundle(f18278u);
        return new ConnectionState(i10, i11, IMediaSession.Stub.Z(iBinder), pendingIntent, abstractC1093yD, x6E, bVarE2, bVarE, bundle5 == null ? Bundle.EMPTY : bundle5, bundle6 == null ? Bundle.EMPTY : bundle6, bundle7 == null ? PlayerInfo.f18723F : PlayerInfo.B(bundle7, i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ C1483b c(int i10, Bundle bundle) {
        return C1483b.c(bundle, i10);
    }

    public Bundle d(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f18269l, this.f18281a);
        androidx.core.app.h.b(bundle, f18270m, this.f18283c.asBinder());
        bundle.putParcelable(f18271n, this.f18284d);
        if (!this.f18291k.isEmpty()) {
            bundle.putParcelableArrayList(f18272o, C1777d.h(this.f18291k, new S8.f() { // from class: androidx.media3.session.j
                @Override // S8.f
                public final Object apply(Object obj) {
                    return ((C1483b) obj).f();
                }
            }));
        }
        bundle.putBundle(f18273p, this.f18285e.f());
        bundle.putBundle(f18274q, this.f18286f.h());
        bundle.putBundle(f18275r, this.f18287g.h());
        bundle.putBundle(f18276s, this.f18288h);
        bundle.putBundle(f18277t, this.f18289i);
        bundle.putBundle(f18278u, this.f18290j.A(K6.f(this.f18286f, this.f18287g), false, false).E(i10));
        bundle.putInt(f18279v, this.f18282b);
        return bundle;
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBinder(f18280w, new InProcessBinder());
        return bundle;
    }
}
