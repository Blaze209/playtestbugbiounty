package Qd;

import Md.Q0;

/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: compiled from: TypeSystemContext.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7620a;

        static {
            int[] iArr = new int[Q0.values().length];
            try {
                iArr[Q0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Q0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7620a = iArr;
        }
    }

    public static final t a(Q0 q10) {
        kotlin.jvm.internal.l.g(q10, "<this>");
        int i10 = a.f7620a[q10.ordinal()];
        if (i10 == 1) {
            return t.INV;
        }
        if (i10 == 2) {
            return t.IN;
        }
        if (i10 == 3) {
            return t.OUT;
        }
        throw new p262qc.l();
    }
}
