package F9;

import G9.l;
import M7.C0858h;
import java.util.EnumMap;
import java.util.Map;
import p060d8.C2131y;
import p060d8.C2132z;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f2544d = new EnumMap(H9.a.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f2545e = new EnumMap(H9.a.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H9.a f2547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f2548c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C0858h.b(this.f2546a, bVar.f2546a) && C0858h.b(this.f2547b, bVar.f2547b) && C0858h.b(this.f2548c, bVar.f2548c);
    }

    public int hashCode() {
        return C0858h.c(this.f2546a, this.f2547b, this.f2548c);
    }

    public String toString() {
        C2131y c2131yA = C2132z.a("RemoteModel");
        c2131yA.a("modelName", this.f2546a);
        c2131yA.a("baseModel", this.f2547b);
        c2131yA.a("modelType", this.f2548c);
        return c2131yA.toString();
    }
}
