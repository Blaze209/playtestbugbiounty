package p386z1;

import G1.C0712m;
import G1.O;
import p037c1.r;
import p356x1.a0;

/* JADX INFO: compiled from: BaseMediaChunkOutput.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f50382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0[] f50383b;

    public c(int[] iArr, a0[] a0VarArr) {
        this.f50382a = iArr;
        this.f50383b = a0VarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.f50383b.length];
        int i10 = 0;
        while (true) {
            a0[] a0VarArr = this.f50383b;
            if (i10 >= a0VarArr.length) {
                return iArr;
            }
            iArr[i10] = a0VarArr[i10].H();
            i10++;
        }
    }

    public void b(long j10) {
        for (a0 a0Var : this.f50383b) {
            a0Var.b0(j10);
        }
    }

    @Override // z1.f.b
    public O e(int i10, int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = this.f50382a;
            if (i12 >= iArr.length) {
                r.d("BaseMediaChunkOutput", "Unmatched track of type: " + i11);
                return new C0712m();
            }
            if (i11 == iArr[i12]) {
                return this.f50383b[i12];
            }
            i12++;
        }
    }
}
