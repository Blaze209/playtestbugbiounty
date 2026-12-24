package U;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: U.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioStats.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1098b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<Integer> f9193a = Collections.unmodifiableSet(new HashSet(Arrays.asList(2, 3, 4)));

    AbstractC1098b() {
    }

    static AbstractC1098b d(int i10, Throwable th, double d10) {
        return new C1102d(i10, d10, th);
    }

    abstract double a();

    public abstract int b();

    public abstract Throwable c();
}
