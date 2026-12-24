package p386z1;

import Z0.C1276u;
import java.util.Arrays;
import p037c1.S;
import p085f1.InterfaceC2176g;
import p085f1.n;
import p085f1.o;

/* JADX INFO: compiled from: DataChunk.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f50449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f50450k;

    public k(InterfaceC2176g interfaceC2176g, o oVar, int i10, C1276u c1276u, int i11, Object obj, byte[] bArr) {
        super(interfaceC2176g, oVar, i10, c1276u, i11, obj, -9223372036854775807L, -9223372036854775807L);
        this.f50449j = bArr == null ? S.f22452f : bArr;
    }

    private void i(int i10) {
        byte[] bArr = this.f50449j;
        if (bArr.length < i10 + 16384) {
            this.f50449j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // C1.l.e
    public final void b() {
        try {
            this.f50412i.a(this.f50405b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f50450k) {
                i(i11);
                i10 = this.f50412i.read(this.f50449j, i11, 16384);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f50450k) {
                g(this.f50449j, i11);
            }
        } finally {
            n.a(this.f50412i);
        }
    }

    @Override // C1.l.e
    public final void c() {
        this.f50450k = true;
    }

    protected abstract void g(byte[] bArr, int i10);

    public byte[] h() {
        return this.f50449j;
    }
}
