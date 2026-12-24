package p354x;

import A.i1;
import D.i;
import android.graphics.Matrix;

/* JADX INFO: renamed from: x.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3232e0 implements Z {
    public static Z f(i1 i1Var, long j10, int i10, Matrix matrix) {
        return new C3229d(i1Var, j10, i10, matrix);
    }

    @Override // p354x.Z
    public abstract int a();

    @Override // p354x.Z
    public abstract long b();

    @Override // p354x.Z
    public abstract i1 c();

    @Override // p354x.Z
    public void d(i.b bVar) {
        bVar.m(a());
    }

    @Override // p354x.Z
    public abstract Matrix e();
}
