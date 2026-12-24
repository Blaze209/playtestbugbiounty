package C1;

import java.util.Arrays;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: DefaultAllocator.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f1180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a[] f1184g;

    public g(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // C1.b
    public synchronized void a(a aVar) {
        a[] aVarArr = this.f1184g;
        int i10 = this.f1183f;
        this.f1183f = i10 + 1;
        aVarArr[i10] = aVar;
        this.f1182e--;
        notifyAll();
    }

    @Override // C1.b
    public synchronized a b() {
        a aVar;
        try {
            this.f1182e++;
            int i10 = this.f1183f;
            if (i10 > 0) {
                a[] aVarArr = this.f1184g;
                int i11 = i10 - 1;
                this.f1183f = i11;
                aVar = (a) C1774a.f(aVarArr[i11]);
                this.f1184g[this.f1183f] = null;
            } else {
                aVar = new a(new byte[this.f1179b], 0);
                int i12 = this.f1182e;
                a[] aVarArr2 = this.f1184g;
                if (i12 > aVarArr2.length) {
                    this.f1184g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // C1.b
    public synchronized void c() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, S.n(this.f1181d, this.f1179b) - this.f1182e);
            int i11 = this.f1183f;
            if (iMax >= i11) {
                return;
            }
            if (this.f1180c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    a aVar = (a) C1774a.f(this.f1184g[i10]);
                    if (aVar.f1103a == this.f1180c) {
                        i10++;
                    } else {
                        a aVar2 = (a) C1774a.f(this.f1184g[i12]);
                        if (aVar2.f1103a != this.f1180c) {
                            i12--;
                        } else {
                            a[] aVarArr = this.f1184g;
                            aVarArr[i10] = aVar2;
                            aVarArr[i12] = aVar;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f1183f) {
                    return;
                }
            }
            Arrays.fill(this.f1184g, iMax, this.f1183f, (Object) null);
            this.f1183f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // C1.b
    public synchronized int d() {
        return this.f1182e * this.f1179b;
    }

    @Override // C1.b
    public synchronized void e(b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.f1184g;
                int i10 = this.f1183f;
                this.f1183f = i10 + 1;
                aVarArr[i10] = aVar.a();
                this.f1182e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // C1.b
    public int f() {
        return this.f1179b;
    }

    public synchronized void g() {
        if (this.f1178a) {
            h(0);
        }
    }

    public synchronized void h(int i10) {
        boolean z10 = i10 < this.f1181d;
        this.f1181d = i10;
        if (z10) {
            c();
        }
    }

    public g(boolean z10, int i10, int i11) {
        C1774a.a(i10 > 0);
        C1774a.a(i11 >= 0);
        this.f1178a = z10;
        this.f1179b = i10;
        this.f1183f = i11;
        this.f1184g = new a[i11 + 100];
        if (i11 <= 0) {
            this.f1180c = null;
            return;
        }
        this.f1180c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f1184g[i12] = new a(this.f1180c, i12 * i10);
        }
    }
}
