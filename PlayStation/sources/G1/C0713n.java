package G1;

/* JADX INFO: renamed from: G1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DolbyVisionConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0713n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2875c;

    private C0713n(int i10, int i11, String str) {
        this.f2873a = i10;
        this.f2874b = i11;
        this.f2875c = str;
    }

    public static C0713n a(p037c1.C c10) {
        String str;
        c10.V(2);
        int iH = c10.H();
        int i10 = iH >> 1;
        int iH2 = ((c10.H() >> 3) & 31) | ((iH & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7) {
            str = "dvhe";
        } else if (i10 == 8) {
            str = "hev1";
        } else {
            if (i10 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i10);
        sb2.append(iH2 >= 10 ? "." : ".0");
        sb2.append(iH2);
        return new C0713n(i10, iH2, sb2.toString());
    }
}
