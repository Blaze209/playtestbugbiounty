package androidx.media3.session;

import T8.AbstractC1093y;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import androidx.media3.common.BundleListRetriever;
import java.util.Iterator;
import java.util.List;
import p037c1.C1774a;
import p037c1.C1777d;

/* JADX INFO: renamed from: androidx.media3.session.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LibraryResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1603q<V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f19754g = p037c1.S.L0(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f19755h = p037c1.S.L0(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19756i = p037c1.S.L0(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f19757j = p037c1.S.L0(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f19758k = p037c1.S.L0(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f19759l = p037c1.S.L0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f19762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J2 f19764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Y6 f19765f;

    private C1603q(int i10, long j10, J2 j11, Y6 y10, V v10, int i11) {
        this.f19760a = i10;
        this.f19761b = j10;
        this.f19764e = j11;
        this.f19765f = y10;
        this.f19762c = v10;
        this.f19763d = i11;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    private static C1603q<?> a(Bundle bundle, Integer num) {
        Y6 y10;
        Y6 y11;
        int i10;
        Bundle bundle2;
        IBinder iBinderA;
        int i11 = bundle.getInt(f19754g, 0);
        long j10 = bundle.getLong(f19755h, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f19756i);
        Object objB = null;
        J2 j2A = bundle3 == null ? null : J2.a(bundle3);
        Bundle bundle4 = bundle.getBundle(f19759l);
        if (bundle4 == null) {
            if (i11 != 0) {
                y11 = new Y6(i11, "no error message provided");
            } else {
                y10 = null;
            }
            i10 = bundle.getInt(f19758k);
            if (i10 != 1) {
                if (i10 != 2) {
                    C1774a.h(num != null || num.intValue() == 2);
                    bundle2 = bundle.getBundle(f19757j);
                    if (bundle2 != null) {
                        objB = Z0.A.b(bundle2);
                    }
                } else if (i10 != 3) {
                    C1774a.h(num != null || num.intValue() == 3);
                    iBinderA = androidx.core.app.h.a(bundle, f19757j);
                    if (iBinderA != null) {
                        objB = C1777d.d(new C1587o(), BundleListRetriever.a(iBinderA));
                    }
                } else if (i10 != 4) {
                    throw new IllegalStateException();
                }
            }
            return new C1603q<>(i11, j10, j2A, y10, objB, i10);
        }
        y11 = Y6.a(bundle4);
        y10 = y11;
        i10 = bundle.getInt(f19758k);
        if (i10 != 1) {
            if (i10 != 2) {
                C1774a.h(num != null || num.intValue() == 2);
                bundle2 = bundle.getBundle(f19757j);
                if (bundle2 != null) {
                    objB = Z0.A.b(bundle2);
                }
            } else if (i10 != 3) {
                C1774a.h(num != null || num.intValue() == 3);
                iBinderA = androidx.core.app.h.a(bundle, f19757j);
                if (iBinderA != null) {
                    objB = C1777d.d(new C1587o(), BundleListRetriever.a(iBinderA));
                }
            } else if (i10 != 4) {
                throw new IllegalStateException();
            }
        }
        return new C1603q<>(i11, j10, j2A, y10, objB, i10);
    }

    public static C1603q<?> b(Bundle bundle) {
        return a(bundle, null);
    }

    public static <V> C1603q<V> c(int i10) {
        return d(new Y6(i10, "no error message provided", Bundle.EMPTY));
    }

    public static <V> C1603q<V> d(Y6 y10) {
        return new C1603q<>(y10.f18992a, SystemClock.elapsedRealtime(), null, y10, null, 4);
    }

    public static C1603q<Z0.A> e(Z0.A a10, J2 j10) {
        h(a10);
        return new C1603q<>(0, SystemClock.elapsedRealtime(), j10, null, a10, 2);
    }

    public static C1603q<AbstractC1093y<Z0.A>> f(List<Z0.A> list, J2 j10) {
        Iterator<Z0.A> it = list.iterator();
        while (it.hasNext()) {
            h(it.next());
        }
        return new C1603q<>(0, SystemClock.elapsedRealtime(), j10, null, AbstractC1093y.v(list), 3);
    }

    private static void h(Z0.A a10) {
        C1774a.e(a10.f11672a, "mediaId must not be empty");
        C1774a.b(a10.f11676e.f11874q != null, "mediaMetadata must specify isBrowsable");
        C1774a.b(a10.f11676e.f11875r != null, "mediaMetadata must specify isPlayable");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r2 != 4) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle g() {
        /*
            r5 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = androidx.media3.session.C1603q.f19754g
            int r2 = r5.f19760a
            r0.putInt(r1, r2)
            java.lang.String r1 = androidx.media3.session.C1603q.f19755h
            long r2 = r5.f19761b
            r0.putLong(r1, r2)
            androidx.media3.session.J2 r1 = r5.f19764e
            if (r1 == 0) goto L20
            java.lang.String r2 = androidx.media3.session.C1603q.f19756i
            android.os.Bundle r1 = r1.b()
            r0.putBundle(r2, r1)
        L20:
            androidx.media3.session.Y6 r1 = r5.f19765f
            if (r1 == 0) goto L2d
            java.lang.String r2 = androidx.media3.session.C1603q.f19759l
            android.os.Bundle r1 = r1.b()
            r0.putBundle(r2, r1)
        L2d:
            java.lang.String r1 = androidx.media3.session.C1603q.f19758k
            int r2 = r5.f19763d
            r0.putInt(r1, r2)
            V r1 = r5.f19762c
            if (r1 != 0) goto L39
            return r0
        L39:
            int r2 = r5.f19763d
            r3 = 1
            if (r2 == r3) goto L6c
            r3 = 2
            if (r2 == r3) goto L60
            r1 = 3
            if (r2 == r1) goto L48
            r1 = 4
            if (r2 == r1) goto L6c
            goto L6b
        L48:
            java.lang.String r1 = androidx.media3.session.C1603q.f19757j
            androidx.media3.common.BundleListRetriever r2 = new androidx.media3.common.BundleListRetriever
            V r3 = r5.f19762c
            T8.y r3 = (T8.AbstractC1093y) r3
            androidx.media3.session.p r4 = new androidx.media3.session.p
            r4.<init>()
            T8.y r3 = p037c1.C1777d.i(r3, r4)
            r2.<init>(r3)
            androidx.core.app.h.b(r0, r1, r2)
            goto L6b
        L60:
            java.lang.String r2 = androidx.media3.session.C1603q.f19757j
            Z0.A r1 = (Z0.A) r1
            android.os.Bundle r1 = r1.e()
            r0.putBundle(r2, r1)
        L6b:
            return r0
        L6c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.C1603q.g():android.os.Bundle");
    }
}
