package p027b7;

import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: APNGParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: compiled from: APNGParser.java */
    static class a extends IOException {
        a() {
            super("APNG Format error");
        }
    }

    public static boolean a(Reader reader) {
        p043c7.a aVar = reader instanceof p043c7.a ? (p043c7.a) reader : new p043c7.a(reader);
        try {
            if (!aVar.a("\u0089PNG") || !aVar.a("\r\n\u001a\n")) {
                throw new a();
            }
            while (aVar.available() > 0) {
                if (c(aVar) instanceof p027b7.a) {
                    return true;
                }
            }
            return false;
        } catch (IOException e10) {
            if (e10 instanceof a) {
                return false;
            }
            e10.printStackTrace();
            return false;
        }
    }

    public static List<e> b(p043c7.a aVar) throws a {
        if (!aVar.a("\u0089PNG") || !aVar.a("\r\n\u001a\n")) {
            throw new a();
        }
        ArrayList arrayList = new ArrayList();
        while (aVar.available() > 0) {
            arrayList.add(c(aVar));
        }
        return arrayList;
    }

    private static e c(p043c7.a aVar) throws IOException {
        e jVar;
        int iPosition = aVar.position();
        int iC = aVar.c();
        int iB = aVar.b();
        if (iB == p027b7.a.f21909g) {
            jVar = new p027b7.a();
        } else if (iB == f.f21932n) {
            jVar = new f();
        } else if (iB == g.f21942f) {
            jVar = new g();
        } else if (iB == h.f21944e) {
            jVar = new h();
        } else if (iB == i.f21945e) {
            jVar = new i();
        } else {
            jVar = iB == j.f21946h ? new j() : new e();
        }
        jVar.f21931d = iPosition;
        jVar.f21929b = iB;
        jVar.f21928a = iC;
        jVar.c(aVar);
        jVar.f21930c = aVar.c();
        return jVar;
    }
}
