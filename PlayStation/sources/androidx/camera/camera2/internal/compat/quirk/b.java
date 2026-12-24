package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import A.Q0;
import A.R0;
import A.T0;
import androidx.camera.camera2.internal.compat.quirk.b;
import p354x.C3236g0;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile T0 f15066a;

    static {
        R0.b().c(E.c.b(), new p340w0.a() { // from class: t.a
            @Override // p340w0.a
            public final void accept(Object obj) {
                b.d((Q0) obj);
            }
        });
    }

    public static <T extends P0> T b(Class<T> cls) {
        return (T) f15066a.b(cls);
    }

    public static T0 c() {
        return f15066a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Q0 q10) {
        f15066a = new T0(c.a(q10));
        C3236g0.a("DeviceQuirks", "camera2 DeviceQuirks = " + T0.d(f15066a));
    }
}
