package p030ba;

/* JADX INFO: compiled from: StatusLine.java */
/* JADX INFO: loaded from: classes2.dex */
public class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f22118d;

    M(String str) {
        String[] strArrSplit = str.split(" +", 3);
        if (strArrSplit.length < 2) {
            throw new IllegalArgumentException();
        }
        this.f22115a = strArrSplit[0];
        this.f22116b = Integer.parseInt(strArrSplit[1]);
        this.f22117c = strArrSplit.length == 3 ? strArrSplit[2] : null;
        this.f22118d = str;
    }

    public int a() {
        return this.f22116b;
    }

    public String toString() {
        return this.f22118d;
    }
}
