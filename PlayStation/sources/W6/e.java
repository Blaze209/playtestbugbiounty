package W6;

import com.facebook.soloader.E;

/* JADX INFO: compiled from: CompositeRecoveryStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h[] f10296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10297b = 0;

    public e(h... hVarArr) {
        this.f10296a = hVarArr;
    }

    @Override // W6.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, E[] eArr) {
        int i10;
        h[] hVarArr;
        do {
            i10 = this.f10297b;
            hVarArr = this.f10296a;
            if (i10 >= hVarArr.length) {
                return false;
            }
            this.f10297b = i10 + 1;
        } while (!hVarArr[i10].a(unsatisfiedLinkError, eArr));
        return true;
    }
}
