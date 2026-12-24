package p054d2;

import G1.E;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.O;
import G1.r;
import W8.f;
import Z0.C1276u;
import Z0.J;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p037c1.C;
import p037c1.C1774a;
import p037c1.InterfaceC1782i;
import p037c1.S;

/* JADX INFO: compiled from: SubtitleExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements InterfaceC0715p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f30786a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1276u f30788c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f30792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30793h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f30787b = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f30791f = S.f22452f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C f30790e = new C();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b> f30789d = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30794i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f30795j = S.f22453g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f30796k = -9223372036854775807L;

    /* JADX INFO: compiled from: SubtitleExtractor.java */
    private static class b implements Comparable<b> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final long f30797q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final byte[] f30798u;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f30797q, bVar.f30797q);
        }

        private b(long j10, byte[] bArr) {
            this.f30797q = j10;
            this.f30798u = bArr;
        }
    }

    public n(r rVar, C1276u c1276u) {
        this.f30786a = rVar;
        this.f30788c = c1276u.a().o0("application/x-media3-cues").O(c1276u.f12337n).S(rVar.c()).K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(d dVar) {
        b bVar = new b(dVar.f30777b, this.f30787b.a(dVar.f30776a, dVar.f30778c));
        this.f30789d.add(bVar);
        long j10 = this.f30796k;
        if (j10 == -9223372036854775807L || dVar.f30777b >= j10) {
            m(bVar);
        }
    }

    private void f() throws J {
        try {
            long j10 = this.f30796k;
            this.f30786a.b(this.f30791f, 0, this.f30793h, j10 != -9223372036854775807L ? r.b.c(j10) : r.b.b(), new InterfaceC1782i() { // from class: d2.m
                @Override // p037c1.InterfaceC1782i
                public final void accept(Object obj) {
                    this.f30785a.e((d) obj);
                }
            });
            Collections.sort(this.f30789d);
            this.f30795j = new long[this.f30789d.size()];
            for (int i10 = 0; i10 < this.f30789d.size(); i10++) {
                this.f30795j[i10] = this.f30789d.get(i10).f30797q;
            }
            this.f30791f = S.f22452f;
        } catch (RuntimeException e10) {
            throw J.a("SubtitleParser failed.", e10);
        }
    }

    private boolean j(InterfaceC0716q interfaceC0716q) {
        byte[] bArr = this.f30791f;
        if (bArr.length == this.f30793h) {
            this.f30791f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f30791f;
        int i10 = this.f30793h;
        int i11 = interfaceC0716q.read(bArr2, i10, bArr2.length - i10);
        if (i11 != -1) {
            this.f30793h += i11;
        }
        long length = interfaceC0716q.getLength();
        return (length != -1 && ((long) this.f30793h) == length) || i11 == -1;
    }

    private boolean k(InterfaceC0716q interfaceC0716q) {
        return interfaceC0716q.b((interfaceC0716q.getLength() > (-1L) ? 1 : (interfaceC0716q.getLength() == (-1L) ? 0 : -1)) != 0 ? f.d(interfaceC0716q.getLength()) : 1024) == -1;
    }

    private void l() {
        long j10 = this.f30796k;
        for (int iK = j10 == -9223372036854775807L ? 0 : S.k(this.f30795j, j10, true, true); iK < this.f30789d.size(); iK++) {
            m(this.f30789d.get(iK));
        }
    }

    private void m(b bVar) {
        C1774a.j(this.f30792g);
        int length = bVar.f30798u.length;
        this.f30790e.R(bVar.f30798u);
        this.f30792g.b(this.f30790e, length);
        this.f30792g.a(bVar.f30797q, 1, length, 0, null);
    }

    @Override // G1.InterfaceC0715p
    public void b(r rVar) {
        C1774a.h(this.f30794i == 0);
        O oE = rVar.e(0, 3);
        this.f30792g = oE;
        oE.f(this.f30788c);
        rVar.g();
        rVar.o(new E(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f30794i = 1;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        int i10 = this.f30794i;
        C1774a.h((i10 == 0 || i10 == 5) ? false : true);
        this.f30796k = j11;
        if (this.f30794i == 2) {
            this.f30794i = 1;
        }
        if (this.f30794i == 4) {
            this.f30794i = 3;
        }
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) throws J {
        int i11 = this.f30794i;
        C1774a.h((i11 == 0 || i11 == 5) ? false : true);
        if (this.f30794i == 1) {
            int iD = interfaceC0716q.getLength() != -1 ? f.d(interfaceC0716q.getLength()) : 1024;
            if (iD > this.f30791f.length) {
                this.f30791f = new byte[iD];
            }
            this.f30793h = 0;
            this.f30794i = 2;
        }
        if (this.f30794i == 2 && j(interfaceC0716q)) {
            f();
            this.f30794i = 4;
        }
        if (this.f30794i == 3 && k(interfaceC0716q)) {
            l();
            this.f30794i = 4;
        }
        return this.f30794i == 4 ? -1 : 0;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        return true;
    }

    @Override // G1.InterfaceC0715p
    public void release() {
        if (this.f30794i == 5) {
            return;
        }
        this.f30786a.reset();
        this.f30794i = 5;
    }
}
