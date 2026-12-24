package p218nd;

import Id.InterfaceC0771x;
import Md.AbstractC0880f0;
import Md.U;
import Md.X;
import kotlin.jvm.internal.l;
import p158jd.k;
import p248pd.q;
import p293sd.a;

/* JADX INFO: compiled from: JavaFlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements InterfaceC0771x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f41007a = new p();

    private p() {
    }

    @Override // Id.InterfaceC0771x
    public U a(q proto, String flexibleId, AbstractC0880f0 lowerBound, AbstractC0880f0 upperBound) {
        l.g(proto, "proto");
        l.g(flexibleId, "flexibleId");
        l.g(lowerBound, "lowerBound");
        l.g(upperBound, "upperBound");
        if (l.c(flexibleId, "kotlin.jvm.PlatformType")) {
            return proto.z(a.f46290g) ? new k(lowerBound, upperBound) : X.e(lowerBound, upperBound);
        }
        return Od.l.d(Od.k.f6792c0, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
