package p212n7;

import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WebPParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: compiled from: WebPParser.java */
    static class a extends IOException {
        a() {
            super("WebP Format error");
        }
    }

    public static boolean a(Reader reader) {
        p227o7.a aVar = reader instanceof p227o7.a ? (p227o7.a) reader : new p227o7.a(reader);
        try {
            if (!aVar.f("RIFF")) {
                return false;
            }
            aVar.skip(4L);
            if (!aVar.f("WEBP")) {
                return false;
            }
            while (aVar.available() > 0) {
                e eVarC = c(aVar);
                if (eVarC instanceof k) {
                    return ((k) eVarC).e();
                }
            }
        } catch (IOException e10) {
            if (!(e10 instanceof a)) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static List<e> b(p227o7.a aVar) throws a {
        if (!aVar.f("RIFF")) {
            throw new a();
        }
        aVar.skip(4L);
        if (!aVar.f("WEBP")) {
            throw new a();
        }
        ArrayList arrayList = new ArrayList();
        while (aVar.available() > 0) {
            arrayList.add(c(aVar));
        }
        return arrayList;
    }

    static e c(p227o7.a aVar) {
        e fVar;
        int iPosition = aVar.position();
        int iB = aVar.b();
        int iE = aVar.e();
        if (k.f40738g == iB) {
            fVar = new k();
        } else if (b.f40711f == iB) {
            fVar = new b();
        } else if (c.f40714m == iB) {
            fVar = new c();
        } else if (p212n7.a.f40710d == iB) {
            fVar = new p212n7.a();
        } else if (i.f40736d == iB) {
            fVar = new i();
        } else if (j.f40737d == iB) {
            fVar = new j();
        } else if (g.f40735d == iB) {
            fVar = new g();
        } else if (n.f40750d == iB) {
            fVar = new n();
        } else {
            fVar = f.f40734d == iB ? new f() : new e();
        }
        fVar.f40731a = iB;
        fVar.f40732b = iE;
        fVar.f40733c = iPosition;
        fVar.c(aVar);
        return fVar;
    }
}
