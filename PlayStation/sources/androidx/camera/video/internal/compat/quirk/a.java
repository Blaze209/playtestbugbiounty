package androidx.camera.video.internal.compat.quirk;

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
    private static volatile T0 f15214a;

    static {
        R0.b().c(c.b(), new p340w0.a() { // from class: Z.b
            @Override // p340w0.a
            public final void accept(Object obj) {
                androidx.camera.video.internal.compat.quirk.a.d((Q0) obj);
            }
        });
    }

    public static <T extends P0> T b(Class<T> cls) {
        return (T) f15214a.b(cls);
    }

    public static T0 c() {
        return f15214a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Q0 q10) {
        f15214a = new T0(b.a(q10));
        C3236g0.a("DeviceQuirks", "video DeviceQuirks = " + T0.d(f15214a));
    }
}
