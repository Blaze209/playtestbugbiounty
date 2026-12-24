package p177l2;

import Z0.J;
import android.text.TextUtils;
import java.util.ArrayList;
import p037c1.C;
import p037c1.InterfaceC1782i;
import p054d2.d;
import p054d2.h;
import p054d2.r;

/* JADX INFO: compiled from: WebvttParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f39036a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f39037b = new b();

    private static int d(C c10) {
        int i10 = -1;
        int iF = 0;
        while (i10 == -1) {
            iF = c10.f();
            String strS = c10.s();
            if (strS == null) {
                i10 = 0;
            } else if ("STYLE".equals(strS)) {
                i10 = 2;
            } else {
                i10 = strS.startsWith("NOTE") ? 1 : 3;
            }
        }
        c10.U(iF);
        return i10;
    }

    private static void e(C c10) {
        while (!TextUtils.isEmpty(c10.s())) {
        }
    }

    @Override // p054d2.r
    public void b(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1782i<d> interfaceC1782i) {
        d dVarM;
        this.f39036a.S(bArr, i11 + i10);
        this.f39036a.U(i10);
        ArrayList arrayList = new ArrayList();
        try {
            h.e(this.f39036a);
            while (!TextUtils.isEmpty(this.f39036a.s())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iD = d(this.f39036a);
                if (iD == 0) {
                    h.c(new j(arrayList2), bVar, interfaceC1782i);
                    return;
                }
                if (iD == 1) {
                    e(this.f39036a);
                } else if (iD == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f39036a.s();
                    arrayList.addAll(this.f39037b.d(this.f39036a));
                } else if (iD == 3 && (dVarM = e.m(this.f39036a, arrayList)) != null) {
                    arrayList2.add(dVarM);
                }
            }
        } catch (J e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // p054d2.r
    public int c() {
        return 1;
    }
}
