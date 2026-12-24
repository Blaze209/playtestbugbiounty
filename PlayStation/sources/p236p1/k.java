package p236p1;

import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.O;
import Z0.C1276u;
import Z0.J;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037c1.C;
import p037c1.C1774a;
import p037c1.I;
import p054d2.r;
import p054d2.t;
import p177l2.h;

/* JADX INFO: compiled from: WebvttExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC0715p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f42271i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f42272j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f42274b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r.a f42276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f42277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private G1.r f42278f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f42280h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f42275c = new C();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f42279g = new byte[1024];

    public k(String str, I i10, r.a aVar, boolean z10) {
        this.f42273a = str;
        this.f42274b = i10;
        this.f42276d = aVar;
        this.f42277e = z10;
    }

    private O a(long j10) {
        O oE = this.f42278f.e(0, 3);
        oE.f(new C1276u.b().o0("text/vtt").e0(this.f42273a).s0(j10).K());
        this.f42278f.g();
        return oE;
    }

    private void e() throws J {
        C c10 = new C(this.f42279g);
        h.e(c10);
        long jH = 0;
        long jD = 0;
        for (String strS = c10.s(); !TextUtils.isEmpty(strS); strS = c10.s()) {
            if (strS.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f42271i.matcher(strS);
                if (!matcher.find()) {
                    throw J.a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strS, null);
                }
                Matcher matcher2 = f42272j.matcher(strS);
                if (!matcher2.find()) {
                    throw J.a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strS, null);
                }
                jD = h.d((String) C1774a.f(matcher.group(1)));
                jH = I.h(Long.parseLong((String) C1774a.f(matcher2.group(1))));
            }
        }
        Matcher matcherA = h.a(c10);
        if (matcherA == null) {
            a(0L);
            return;
        }
        long jD2 = h.d((String) C1774a.f(matcherA.group(1)));
        long jB = this.f42274b.b(I.l((jH + jD2) - jD));
        O oA = a(jB - jD2);
        this.f42275c.S(this.f42279g, this.f42280h);
        oA.b(this.f42275c, this.f42280h);
        oA.a(jB, 1, this.f42280h, 0, null);
    }

    @Override // G1.InterfaceC0715p
    public void b(G1.r rVar) {
        this.f42278f = this.f42277e ? new t(rVar, this.f42276d) : rVar;
        rVar.o(new G1.J.b(-9223372036854775807L));
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, G1.I i10) throws J {
        C1774a.f(this.f42278f);
        int length = (int) interfaceC0716q.getLength();
        int i11 = this.f42280h;
        byte[] bArr = this.f42279g;
        if (i11 == bArr.length) {
            this.f42279g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f42279g;
        int i12 = this.f42280h;
        int i13 = interfaceC0716q.read(bArr2, i12, bArr2.length - i12);
        if (i13 != -1) {
            int i14 = this.f42280h + i13;
            this.f42280h = i14;
            if (length == -1 || i14 != length) {
                return 0;
            }
        }
        e();
        return -1;
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        interfaceC0716q.d(this.f42279g, 0, 6, false);
        this.f42275c.S(this.f42279g, 6);
        if (h.b(this.f42275c)) {
            return true;
        }
        interfaceC0716q.d(this.f42279g, 6, 3, false);
        this.f42275c.S(this.f42279g, 9);
        return h.b(this.f42275c);
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }
}
