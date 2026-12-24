package D3;

/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1594c;

    public h(String str, float f10, float f11) {
        this.f1592a = str;
        this.f1594c = f11;
        this.f1593b = f10;
    }

    public boolean a(String str) {
        if (this.f1592a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f1592a.endsWith("\r")) {
            String str2 = this.f1592a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
