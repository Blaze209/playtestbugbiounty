package I3;

/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: classes.dex */
public class G implements N<L3.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f3643a = new G();

    private G() {
    }

    @Override // I3.N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public L3.d a(J3.c cVar, float f10) {
        boolean z10 = cVar.j0() == J3.c.b.BEGIN_ARRAY;
        if (z10) {
            cVar.c();
        }
        float fS = (float) cVar.S();
        float fS2 = (float) cVar.S();
        while (cVar.D()) {
            cVar.L0();
        }
        if (z10) {
            cVar.t();
        }
        return new L3.d((fS / 100.0f) * f10, (fS2 / 100.0f) * f10);
    }
}
