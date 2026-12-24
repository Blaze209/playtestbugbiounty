package M7;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f5985a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.gms.common.e f5986b;

    public z(com.google.android.gms.common.e eVar) {
        C0860j.l(eVar);
        this.f5986b = eVar;
    }

    public final int a(Context context, int i10) {
        return this.f5985a.get(i10, -1);
    }

    @ResultIgnorabilityUnspecified
    public final int b(Context context, L7.a.f fVar) {
        C0860j.l(context);
        C0860j.l(fVar);
        int i10 = 0;
        if (!fVar.o()) {
            return 0;
        }
        int iP = fVar.p();
        int iA = a(context, iP);
        if (iA == -1) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f5985a.size()) {
                    i10 = -1;
                    break;
                }
                int iKeyAt = this.f5985a.keyAt(i11);
                if (iKeyAt > iP && this.f5985a.get(iKeyAt) == 0) {
                    break;
                }
                i11++;
            }
            iA = i10 == -1 ? this.f5986b.h(context, iP) : i10;
            this.f5985a.put(iP, iA);
        }
        return iA;
    }

    public final void c() {
        this.f5985a.clear();
    }
}
