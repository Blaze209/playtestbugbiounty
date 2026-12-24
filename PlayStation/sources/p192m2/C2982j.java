package p192m2;

import T8.AbstractC1093y;
import Z0.C1276u;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p037c1.C;
import p037c1.C1779f;

/* JADX INFO: renamed from: m2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultTsPayloadReaderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2982j implements K.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<C1276u> f39953b;

    public C2982j(int i10) {
        this(i10, AbstractC1093y.z());
    }

    private F c(K.b bVar) {
        return new F(e(bVar));
    }

    private M d(K.b bVar) {
        return new M(e(bVar));
    }

    private List<C1276u> e(K.b bVar) {
        String str;
        int i10;
        if (f(32)) {
            return this.f39953b;
        }
        C c10 = new C(bVar.f39873e);
        List<C1276u> arrayList = this.f39953b;
        while (c10.a() > 0) {
            int iH = c10.H();
            int iF = c10.f() + c10.H();
            if (iH == 134) {
                arrayList = new ArrayList<>();
                int iH2 = c10.H() & 31;
                for (int i11 = 0; i11 < iH2; i11++) {
                    String strE = c10.E(3);
                    int iH3 = c10.H();
                    boolean z10 = (iH3 & 128) != 0;
                    if (z10) {
                        i10 = iH3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bH = (byte) c10.H();
                    c10.V(1);
                    arrayList.add(new C1276u.b().o0(str).e0(strE).L(i10).b0(z10 ? C1779f.b((bH & 64) != 0) : null).K());
                }
            }
            c10.U(iF);
        }
        return arrayList;
    }

    private boolean f(int i10) {
        return (i10 & this.f39952a) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0057  */
    @Override // m2.K.c
    public K a(int i10, K.b bVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new y(new t(bVar.f39870b, bVar.a()));
            }
            if (i10 == 21) {
                return new y(new r());
            }
            if (i10 == 27) {
                if (f(4)) {
                    return null;
                }
                return new y(new p(c(bVar), f(1), f(8)));
            }
            if (i10 == 36) {
                return new y(new q(c(bVar)));
            }
            if (i10 == 45) {
                return new y(new u());
            }
            if (i10 == 89) {
                return new y(new C2984l(bVar.f39872d));
            }
            if (i10 == 172) {
                return new y(new C2978f(bVar.f39870b, bVar.a()));
            }
            if (i10 == 257) {
                return new E(new x("application/vnd.dvb.ait"));
            }
            if (i10 != 138) {
                if (i10 == 139) {
                    return new y(new C2983k(bVar.f39870b, bVar.a(), 5408));
                }
                switch (i10) {
                    case 15:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new C2981i(false, bVar.f39870b, bVar.a()));
                    case 16:
                        return new y(new o(d(bVar)));
                    case 17:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new s(bVar.f39870b, bVar.a()));
                    default:
                        switch (i10) {
                            case 128:
                                break;
                            case 129:
                                return new y(new C2975c(bVar.f39870b, bVar.a()));
                            case 130:
                                if (!f(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 134:
                                        if (f(16)) {
                                            return null;
                                        }
                                        return new E(new x("application/x-scte35"));
                                    case 135:
                                        return new y(new C2975c(bVar.f39870b, bVar.a()));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new y(new C2983k(bVar.f39870b, bVar.a(), 4096));
        }
        return new y(new n(d(bVar)));
    }

    @Override // m2.K.c
    public SparseArray<K> b() {
        return new SparseArray<>();
    }

    public C2982j(int i10, List<C1276u> list) {
        this.f39952a = i10;
        this.f39953b = list;
    }
}
