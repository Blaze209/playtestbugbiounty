package p221o1;

import T8.A;
import U8.a;
import Z0.C1265i;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p037c1.C1774a;
import p037c1.S;
import p085f1.F;
import p085f1.InterfaceC2176g;
import p085f1.m;
import p085f1.o;
import p085f1.y;

/* JADX INFO: compiled from: HttpMediaDrmCallback.java */
/* JADX INFO: loaded from: classes.dex */
public final class J implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2176g.a f41522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f41524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, String> f41525d;

    public J(String str, InterfaceC2176g.a aVar) {
        this(str, false, aVar);
    }

    private static byte[] c(InterfaceC2176g.a aVar, String str, byte[] bArr, Map<String, String> map) throws M {
        F f10 = new F(aVar.a());
        o oVarA = new o.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i10 = 0;
        o oVarA2 = oVarA;
        while (true) {
            try {
                m mVar = new m(f10, oVarA2);
                try {
                    byte[] bArrB = a.b(mVar);
                    S.p(mVar);
                    return bArrB;
                } catch (y e10) {
                    try {
                        String strD = d(e10, i10);
                        if (strD == null) {
                            throw e10;
                        }
                        i10++;
                        oVarA2 = oVarA2.a().j(strD).a();
                        S.p(mVar);
                    } catch (Throwable th) {
                        S.p(mVar);
                        throw th;
                    }
                }
            } catch (Exception e11) {
                throw new M(oVarA, (Uri) C1774a.f(f10.p()), f10.h(), f10.o(), e11);
            }
        }
    }

    private static String d(y yVar, int i10) {
        Map<String, List<String>> map;
        List<String> list;
        int i11 = yVar.f32477w;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = yVar.f32479y) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // p221o1.L
    public byte[] a(UUID uuid, A.a aVar) throws M {
        String str;
        String strB = aVar.b();
        if (this.f41524c || TextUtils.isEmpty(strB)) {
            strB = this.f41523b;
        }
        if (TextUtils.isEmpty(strB)) {
            o.b bVar = new o.b();
            Uri uri = Uri.EMPTY;
            throw new M(bVar.i(uri).a(), uri, A.k(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C1265i.f12220e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C1265i.f12218c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f41525d) {
            map.putAll(this.f41525d);
        }
        return c(this.f41522a, strB, aVar.a(), map);
    }

    @Override // p221o1.L
    public byte[] b(UUID uuid, A.d dVar) {
        return c(this.f41522a, dVar.b() + "&signedRequest=" + S.L(dVar.a()), null, Collections.emptyMap());
    }

    public void e(String str, String str2) {
        C1774a.f(str);
        C1774a.f(str2);
        synchronized (this.f41525d) {
            this.f41525d.put(str, str2);
        }
    }

    public J(String str, boolean z10, InterfaceC2176g.a aVar) {
        C1774a.a((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f41522a = aVar;
        this.f41523b = str;
        this.f41524c = z10;
        this.f41525d = new HashMap();
    }
}
