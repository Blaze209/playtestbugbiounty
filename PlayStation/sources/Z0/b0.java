package Z0;

import T8.AbstractC1093y;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: compiled from: TrackSelectionOverride.java */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12080c = p037c1.S.L0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12081d = p037c1.S.L0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f12082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC1093y<Integer> f12083b;

    public b0(a0 a0Var, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= a0Var.f12075a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f12082a = a0Var;
        this.f12083b = AbstractC1093y.v(list);
    }

    public static b0 a(Bundle bundle) {
        return new b0(a0.b((Bundle) C1774a.f(bundle.getBundle(f12080c))), W8.f.c((int[]) C1774a.f(bundle.getIntArray(f12081d))));
    }

    public int b() {
        return this.f12082a.f12077c;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f12080c, this.f12082a.h());
        bundle.putIntArray(f12081d, W8.f.m(this.f12083b));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b0.class != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f12082a.equals(b0Var.f12082a) && this.f12083b.equals(b0Var.f12083b);
    }

    public int hashCode() {
        return this.f12082a.hashCode() + (this.f12083b.hashCode() * 31);
    }
}
