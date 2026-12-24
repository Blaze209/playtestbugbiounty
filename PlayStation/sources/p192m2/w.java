package p192m2;

import java.util.Arrays;
import p037c1.C1774a;

/* JADX INFO: compiled from: NalUnitTargetBuffer.java */
/* JADX INFO: loaded from: classes.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f40173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40174e;

    public w(int i10, int i11) {
        this.f40170a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f40173d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i10, int i11) {
        if (this.f40171b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f40173d;
            int length = bArr2.length;
            int i13 = this.f40174e;
            if (length < i13 + i12) {
                this.f40173d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f40173d, this.f40174e, i12);
            this.f40174e += i12;
        }
    }

    public boolean b(int i10) {
        if (!this.f40171b) {
            return false;
        }
        this.f40174e -= i10;
        this.f40171b = false;
        this.f40172c = true;
        return true;
    }

    public boolean c() {
        return this.f40172c;
    }

    public void d() {
        this.f40171b = false;
        this.f40172c = false;
    }

    public void e(int i10) {
        C1774a.h(!this.f40171b);
        boolean z10 = i10 == this.f40170a;
        this.f40171b = z10;
        if (z10) {
            this.f40174e = 3;
            this.f40172c = false;
        }
    }
}
