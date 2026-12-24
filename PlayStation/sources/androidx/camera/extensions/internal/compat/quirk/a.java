package androidx.camera.extensions.internal.compat.quirk;

import A.P0;
import A.Q0;
import A.R0;
import A.T0;
import E.c;
import p354x.C3236g0;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile T0 f15185a;

    static {
        R0.b().c(c.b(), new p340w0.a() { // from class: R.a
            @Override // p340w0.a
            public final void accept(Object obj) {
                androidx.camera.extensions.internal.compat.quirk.a.c((Q0) obj);
            }
        });
    }

    public static <T extends P0> T b(Class<T> cls) {
        return (T) f15185a.b(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Q0 q10) {
        f15185a = new T0(b.a(q10));
        C3236g0.a("DeviceQuirks", "extensions DeviceQuirks = " + T0.d(f15185a));
    }
}
