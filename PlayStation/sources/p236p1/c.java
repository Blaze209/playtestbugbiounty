package p236p1;

import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import T8.AbstractC1093y;
import W8.f;
import Z0.C1273q;
import Z0.C1276u;
import Z0.H;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p005a2.h;
import p037c1.C1774a;
import p037c1.I;
import p054d2.g;
import p054d2.r;
import p161k1.B1;
import p192m2.C2974b;
import p192m2.C2977e;
import p192m2.C2980h;
import p192m2.C2982j;
import p192m2.J;

/* JADX INFO: compiled from: DefaultHlsExtractorFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f42254f = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r.a f42256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f42257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f42258e;

    public c() {
        this(0, true);
    }

    private static void e(int i10, List<Integer> list) {
        if (f.i(f42254f, i10) == -1 || list.contains(Integer.valueOf(i10))) {
            return;
        }
        list.add(Integer.valueOf(i10));
    }

    @SuppressLint({"SwitchIntDef"})
    private InterfaceC0715p g(int i10, C1276u c1276u, List<C1276u> list, I i11) {
        if (i10 == 0) {
            return new C2974b();
        }
        if (i10 == 1) {
            return new C2977e();
        }
        if (i10 == 2) {
            return new C2980h();
        }
        if (i10 == 7) {
            return new Z1.f(0, 0L);
        }
        if (i10 == 8) {
            return h(this.f42256c, this.f42257d, i11, c1276u, list);
        }
        if (i10 == 11) {
            return i(this.f42255b, this.f42258e, c1276u, list, i11, this.f42256c, this.f42257d);
        }
        if (i10 != 13) {
            return null;
        }
        return new k(c1276u.f12327d, i11, this.f42256c, this.f42257d);
    }

    private static h h(r.a aVar, boolean z10, I i10, C1276u c1276u, List<C1276u> list) {
        int i11 = k(c1276u) ? 4 : 0;
        if (!z10) {
            aVar = r.a.f30803a;
            i11 |= 32;
        }
        r.a aVar2 = aVar;
        int i12 = i11;
        if (list == null) {
            list = AbstractC1093y.z();
        }
        return new h(aVar2, i12, i10, null, list, null);
    }

    private static J i(int i10, boolean z10, C1276u c1276u, List<C1276u> list, I i11, r.a aVar, boolean z11) {
        int i12;
        int i13 = i10 | 16;
        if (list != null) {
            i13 = i10 | 48;
        } else {
            list = z10 ? Collections.singletonList(new C1276u.b().o0("application/cea-608").K()) : Collections.emptyList();
        }
        String str = c1276u.f12333j;
        if (!TextUtils.isEmpty(str)) {
            if (!Z0.I.b(str, "audio/mp4a-latm")) {
                i13 |= 2;
            }
            if (!Z0.I.b(str, "video/avc")) {
                i13 |= 4;
            }
        }
        if (z11) {
            i12 = 0;
        } else {
            aVar = r.a.f30803a;
            i12 = 1;
        }
        return new J(2, i12, aVar, i11, new C2982j(i13, list), 112800);
    }

    private static boolean k(C1276u c1276u) {
        H h10 = c1276u.f12334k;
        if (h10 == null) {
            return false;
        }
        for (int i10 = 0; i10 < h10.i(); i10++) {
            H.b bVarG = h10.g(i10);
            if (bVarG instanceof h) {
                return !((h) bVarG).f42263v.isEmpty();
            }
        }
        return false;
    }

    private static boolean m(InterfaceC0715p interfaceC0715p, InterfaceC0716q interfaceC0716q) {
        try {
            return interfaceC0715p.h(interfaceC0716q);
        } catch (EOFException unused) {
            return false;
        } finally {
            interfaceC0716q.i();
        }
    }

    @Override // p236p1.e
    public C1276u c(C1276u c1276u) {
        String str;
        if (!this.f42257d || !this.f42256c.b(c1276u)) {
            return c1276u;
        }
        C1276u.b bVarS = c1276u.a().o0("application/x-media3-cues").S(this.f42256c.c(c1276u));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c1276u.f12337n);
        if (c1276u.f12333j != null) {
            str = " " + c1276u.f12333j;
        } else {
            str = "";
        }
        sb2.append(str);
        return bVarS.O(sb2.toString()).s0(Long.MAX_VALUE).K();
    }

    @Override // p236p1.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a d(Uri uri, C1276u c1276u, List<C1276u> list, I i10, Map<String, List<String>> map, InterfaceC0716q interfaceC0716q, B1 b10) {
        int iA = C1273q.a(c1276u.f12337n);
        int iB = C1273q.b(map);
        int iC = C1273q.c(uri);
        int[] iArr = f42254f;
        ArrayList arrayList = new ArrayList(iArr.length);
        e(iA, arrayList);
        e(iB, arrayList);
        e(iC, arrayList);
        for (int i11 : iArr) {
            e(i11, arrayList);
        }
        interfaceC0716q.i();
        InterfaceC0715p interfaceC0715p = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            int iIntValue = ((Integer) arrayList.get(i12)).intValue();
            InterfaceC0715p interfaceC0715p2 = (InterfaceC0715p) C1774a.f(g(iIntValue, c1276u, list, i10));
            if (m(interfaceC0715p2, interfaceC0716q)) {
                return new a(interfaceC0715p2, c1276u, i10, this.f42256c, this.f42257d);
            }
            if (interfaceC0715p == null && (iIntValue == iA || iIntValue == iB || iIntValue == iC || iIntValue == 11)) {
                interfaceC0715p = interfaceC0715p2;
            }
        }
        return new a((InterfaceC0715p) C1774a.f(interfaceC0715p), c1276u, i10, this.f42256c, this.f42257d);
    }

    @Override // p236p1.e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c b(boolean z10) {
        this.f42257d = z10;
        return this;
    }

    @Override // p236p1.e
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public c a(r.a aVar) {
        this.f42256c = aVar;
        return this;
    }

    public c(int i10, boolean z10) {
        this.f42255b = i10;
        this.f42258e = z10;
        this.f42256c = new g();
    }
}
