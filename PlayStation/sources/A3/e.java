package A3;

import java.util.List;

/* JADX INFO: compiled from: GradientColorKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends g<F3.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final F3.d f484i;

    public e(List<L3.a<F3.d>> list) {
        super(list);
        int iMax = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            F3.d dVar = list.get(i10).f5562b;
            if (dVar != null) {
                iMax = Math.max(iMax, dVar.f());
            }
        }
        this.f484i = new F3.d(new float[iMax], new int[iMax]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // A3.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public F3.d i(L3.a<F3.d> aVar, float f10) {
        this.f484i.g(aVar.f5562b, aVar.f5563c, f10);
        return this.f484i;
    }
}
