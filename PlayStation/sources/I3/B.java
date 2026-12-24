package I3;

import android.graphics.PointF;

/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: classes.dex */
public class B implements N<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f3638a = new B();

    private B() {
    }

    @Override // I3.N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(J3.c cVar, float f10) {
        J3.c.b bVarJ0 = cVar.j0();
        if (bVarJ0 == J3.c.b.BEGIN_ARRAY) {
            return s.e(cVar, f10);
        }
        if (bVarJ0 == J3.c.b.BEGIN_OBJECT) {
            return s.e(cVar, f10);
        }
        if (bVarJ0 == J3.c.b.NUMBER) {
            PointF pointF = new PointF(((float) cVar.S()) * f10, ((float) cVar.S()) * f10);
            while (cVar.D()) {
                cVar.L0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarJ0);
    }
}
