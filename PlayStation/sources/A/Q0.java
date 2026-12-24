package A;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: QuirkSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f60a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<? extends P0>> f61b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<? extends P0>> f62c;

    /* JADX INFO: compiled from: QuirkSettings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f63a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<Class<? extends P0>> f64b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<Class<? extends P0>> f65c;

        public Q0 a() {
            return new Q0(this.f63a, this.f64b, this.f65c);
        }

        public b b(Set<Class<? extends P0>> set) {
            this.f65c = new HashSet(set);
            return this;
        }

        public b c(Set<Class<? extends P0>> set) {
            this.f64b = new HashSet(set);
            return this;
        }

        public b d(boolean z10) {
            this.f63a = z10;
            return this;
        }
    }

    public static Q0 b() {
        return new b().d(true).a();
    }

    public boolean a(Class<? extends P0> cls, boolean z10) {
        if (this.f61b.contains(cls)) {
            return true;
        }
        if (this.f62c.contains(cls)) {
            return false;
        }
        return this.f60a && z10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Q0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        Q0 q10 = (Q0) obj;
        return this.f60a == q10.f60a && Objects.equals(this.f61b, q10.f61b) && Objects.equals(this.f62c, q10.f62c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f60a), this.f61b, this.f62c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f60a + ", forceEnabledQuirks=" + this.f61b + ", forceDisabledQuirks=" + this.f62c + '}';
    }

    private Q0(boolean z10, Set<Class<? extends P0>> set, Set<Class<? extends P0>> set2) {
        this.f60a = z10;
        this.f61b = set == null ? Collections.emptySet() : new HashSet<>(set);
        this.f62c = set2 == null ? Collections.emptySet() : new HashSet<>(set2);
    }
}
