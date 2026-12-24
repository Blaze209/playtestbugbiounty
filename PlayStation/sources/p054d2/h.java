package p054d2;

import java.util.List;
import p021b1.a;
import p037c1.InterfaceC1782i;

/* JADX INFO: compiled from: LegacySubtitleUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private static int a(j jVar, long j10) {
        if (j10 == -9223372036854775807L) {
            return 0;
        }
        int iB = jVar.b(j10);
        if (iB == -1) {
            iB = jVar.f();
        }
        return (iB <= 0 || jVar.d(iB + (-1)) != j10) ? iB : iB - 1;
    }

    private static void b(j jVar, int i10, InterfaceC1782i<d> interfaceC1782i) {
        long jD = jVar.d(i10);
        List<a> listE = jVar.e(jD);
        if (listE.isEmpty()) {
            return;
        }
        if (i10 == jVar.f() - 1) {
            throw new IllegalStateException();
        }
        long jD2 = jVar.d(i10 + 1) - jVar.d(i10);
        if (jD2 > 0) {
            interfaceC1782i.accept(new d(listE, jD, jD2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    public static void c(j jVar, r.b bVar, InterfaceC1782i<d> interfaceC1782i) {
        boolean z10;
        int iA = a(jVar, bVar.f30805a);
        if (bVar.f30805a == -9223372036854775807L || iA >= jVar.f()) {
            z10 = false;
        } else {
            List<a> listE = jVar.e(bVar.f30805a);
            long jD = jVar.d(iA);
            if (listE.isEmpty()) {
                z10 = false;
            } else {
                long j10 = bVar.f30805a;
                if (j10 < jD) {
                    interfaceC1782i.accept(new d(listE, j10, jD - j10));
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        for (int i10 = iA; i10 < jVar.f(); i10++) {
            b(jVar, i10, interfaceC1782i);
        }
        if (bVar.f30806b) {
            if (z10) {
                iA--;
            }
            for (int i11 = 0; i11 < iA; i11++) {
                b(jVar, i11, interfaceC1782i);
            }
            if (z10) {
                interfaceC1782i.accept(new d(jVar.e(bVar.f30805a), jVar.d(iA), bVar.f30805a - jVar.d(iA)));
            }
        }
    }
}
