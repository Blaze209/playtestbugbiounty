package Md;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: Md.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0880f0 extends P0 implements Qd.j, Qd.k {
    public AbstractC0880f0() {
        super(null);
    }

    public abstract AbstractC0880f0 U0(boolean z10);

    public abstract AbstractC0880f0 V0(u0 u0Var);

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Wc.c> it = getAnnotations().iterator();
        while (it.hasNext()) {
            Zd.l.i(sb2, "[", p368xd.n.Q(p368xd.n.f49720k, it.next(), null, 2, null), "] ");
        }
        sb2.append(N0());
        if (!L0().isEmpty()) {
            p277rc.y.m0(L0(), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "<", (124 & 8) == 0 ? ">" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        if (O0()) {
            sb2.append("?");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
