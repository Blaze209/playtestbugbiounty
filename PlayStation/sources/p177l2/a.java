package p177l2;

import java.util.ArrayList;
import java.util.Collections;
import p037c1.C;
import p037c1.C1774a;
import p037c1.InterfaceC1782i;
import p037c1.S;
import p054d2.d;
import p054d2.r;

/* JADX INFO: compiled from: Mp4WebvttParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f38987a = new C();

    private static p021b1.a d(C c10, int i10) {
        CharSequence charSequenceQ = null;
        b1.a.b bVarO = null;
        while (i10 > 0) {
            C1774a.b(i10 >= 8, "Incomplete vtt cue box header found.");
            int iQ = c10.q();
            int iQ2 = c10.q();
            int i11 = iQ - 8;
            String strM = S.M(c10.e(), c10.f(), i11);
            c10.V(i11);
            i10 = (i10 - 8) - i11;
            if (iQ2 == 1937011815) {
                bVarO = e.o(strM);
            } else if (iQ2 == 1885436268) {
                charSequenceQ = e.q(null, strM.trim(), Collections.emptyList());
            }
        }
        if (charSequenceQ == null) {
            charSequenceQ = "";
        }
        return bVarO != null ? bVarO.o(charSequenceQ).a() : e.l(charSequenceQ);
    }

    @Override // p054d2.r
    public void b(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1782i<d> interfaceC1782i) {
        this.f38987a.S(bArr, i11 + i10);
        this.f38987a.U(i10);
        ArrayList arrayList = new ArrayList();
        while (this.f38987a.a() > 0) {
            C1774a.b(this.f38987a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iQ = this.f38987a.q();
            if (this.f38987a.q() == 1987343459) {
                arrayList.add(d(this.f38987a, iQ - 8));
            } else {
                this.f38987a.V(iQ - 8);
            }
        }
        interfaceC1782i.accept(new d(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p054d2.r
    public int c() {
        return 2;
    }
}
