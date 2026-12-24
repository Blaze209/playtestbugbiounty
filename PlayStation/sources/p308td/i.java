package p308td;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p248pd.d;
import p248pd.n;
import p248pd.q;
import p248pd.u;
import p277rc.C3181o;
import p278rd.b;
import p278rd.c;
import p278rd.e;
import p278rd.f;
import p293sd.a;
import p353wd.g;

/* JADX INFO: compiled from: JvmProtoBufUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f46878a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f46879b;

    static {
        g gVarD = g.d();
        a.a(gVarD);
        l.f(gVarD, "apply(...)");
        f46879b = gVarD;
    }

    private i() {
    }

    public static /* synthetic */ d.a d(i iVar, n nVar, c cVar, p278rd.g gVar, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return iVar.c(nVar, cVar, gVar, z10);
    }

    public static final boolean f(n proto) {
        l.g(proto, "proto");
        b.C0512b c0512bA = c.f46856a.a();
        Object objW = proto.w(a.f46288e);
        l.f(objW, "getExtension(...)");
        Boolean boolD = c0512bA.d(((Number) objW).intValue());
        l.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    private final String g(q qVar, c cVar) {
        if (qVar.n0()) {
            return b.b(cVar.a(qVar.Y()));
        }
        return null;
    }

    public static final p262qc.n<f, p248pd.c> h(byte[] bytes, String[] strings) {
        l.g(bytes, "bytes");
        l.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new p262qc.n<>(f46878a.k(byteArrayInputStream, strings), p248pd.c.y1(byteArrayInputStream, f46879b));
    }

    public static final p262qc.n<f, p248pd.c> i(String[] data, String[] strings) {
        l.g(data, "data");
        l.g(strings, "strings");
        byte[] bArrE = a.e(data);
        l.f(bArrE, "decodeBytes(...)");
        return h(bArrE, strings);
    }

    public static final p262qc.n<f, p248pd.i> j(String[] data, String[] strings) {
        l.g(data, "data");
        l.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.e(data));
        return new p262qc.n<>(f46878a.k(byteArrayInputStream, strings), p248pd.i.G0(byteArrayInputStream, f46879b));
    }

    private final f k(InputStream inputStream, String[] strArr) {
        a.e eVarF = a.e.F(inputStream, f46879b);
        l.f(eVarF, "parseDelimitedFrom(...)");
        return new f(eVarF, strArr);
    }

    public static final p262qc.n<f, p248pd.l> l(byte[] bytes, String[] strings) {
        l.g(bytes, "bytes");
        l.g(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new p262qc.n<>(f46878a.k(byteArrayInputStream, strings), p248pd.l.f0(byteArrayInputStream, f46879b));
    }

    public static final p262qc.n<f, p248pd.l> m(String[] data, String[] strings) {
        l.g(data, "data");
        l.g(strings, "strings");
        byte[] bArrE = a.e(data);
        l.f(bArrE, "decodeBytes(...)");
        return l(bArrE, strings);
    }

    public final g a() {
        return f46879b;
    }

    public final d.b b(d proto, c nameResolver, p278rd.g typeTable) {
        String strP0;
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        wd.i.f<d, a.c> constructorSignature = a.f46284a;
        l.f(constructorSignature, "constructorSignature");
        a.c cVar = (a.c) e.a(proto, constructorSignature);
        String string = (cVar == null || !cVar.B()) ? "<init>" : nameResolver.getString(cVar.z());
        if (cVar == null || !cVar.A()) {
            List<u> listO = proto.O();
            l.f(listO, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(C3181o.w(listO, 10));
            for (u uVar : listO) {
                i iVar = f46878a;
                l.d(uVar);
                String strG = iVar.g(f.q(uVar, typeTable), nameResolver);
                if (strG == null) {
                    return null;
                }
                arrayList.add(strG);
            }
            strP0 = C3181o.p0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strP0 = nameResolver.getString(cVar.y());
        }
        return new d.b(string, strP0);
    }

    public final d.a c(n proto, c nameResolver, p278rd.g typeTable, boolean z10) {
        String strG;
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        wd.i.f<n, a.d> propertySignature = a.f46287d;
        l.f(propertySignature, "propertySignature");
        a.d dVar = (a.d) e.a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        a.b bVarC = dVar.H() ? dVar.C() : null;
        if (bVarC == null && z10) {
            return null;
        }
        int iE0 = (bVarC == null || !bVarC.B()) ? proto.e0() : bVarC.z();
        if (bVarC == null || !bVarC.A()) {
            strG = g(f.n(proto, typeTable), nameResolver);
            if (strG == null) {
                return null;
            }
        } else {
            strG = nameResolver.getString(bVarC.y());
        }
        return new d.a(nameResolver.getString(iE0), strG);
    }

    public final d.b e(p248pd.i proto, c nameResolver, p278rd.g typeTable) {
        String string;
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        wd.i.f<p248pd.i, a.c> methodSignature = a.f46285b;
        l.f(methodSignature, "methodSignature");
        a.c cVar = (a.c) e.a(proto, methodSignature);
        int iF0 = (cVar == null || !cVar.B()) ? proto.f0() : cVar.z();
        if (cVar == null || !cVar.A()) {
            List listP = C3181o.p(f.k(proto, typeTable));
            List<u> listR0 = proto.r0();
            l.f(listR0, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(C3181o.w(listR0, 10));
            for (u uVar : listR0) {
                l.d(uVar);
                arrayList.add(f.q(uVar, typeTable));
            }
            List listZ0 = C3181o.z0(listP, arrayList);
            ArrayList arrayList2 = new ArrayList(C3181o.w(listZ0, 10));
            Iterator it = listZ0.iterator();
            while (it.hasNext()) {
                String strG = f46878a.g((q) it.next(), nameResolver);
                if (strG == null) {
                    return null;
                }
                arrayList2.add(strG);
            }
            String strG2 = g(f.m(proto, typeTable), nameResolver);
            if (strG2 == null) {
                return null;
            }
            string = C3181o.p0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strG2;
        } else {
            string = nameResolver.getString(cVar.y());
        }
        return new d.b(nameResolver.getString(iF0), string);
    }
}
