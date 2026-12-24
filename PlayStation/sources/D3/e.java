package D3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: KeyPath.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f1587c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f1588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f1589b;

    public e(String... strArr) {
        this.f1588a = Arrays.asList(strArr);
    }

    private boolean b() {
        List<String> list = this.f1588a;
        return list.get(list.size() - 1).equals("**");
    }

    private boolean f(String str) {
        return "__container".equals(str);
    }

    public e a(String str) {
        e eVar = new e(this);
        eVar.f1588a.add(str);
        return eVar;
    }

    public boolean c(String str, int i10) {
        if (i10 >= this.f1588a.size()) {
            return false;
        }
        boolean z10 = i10 == this.f1588a.size() - 1;
        String str2 = this.f1588a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.f1588a.size() + (-2) && b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && this.f1588a.get(i10 + 1).equals(str)) {
            return i10 == this.f1588a.size() + (-2) || (i10 == this.f1588a.size() + (-3) && b());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f1588a.size() - 1) {
            return false;
        }
        return this.f1588a.get(i11).equals(str);
    }

    public f d() {
        return this.f1589b;
    }

    public int e(String str, int i10) {
        if (f(str)) {
            return 0;
        }
        if (this.f1588a.get(i10).equals("**")) {
            return (i10 != this.f1588a.size() - 1 && this.f1588a.get(i10 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.f1588a.equals(eVar.f1588a)) {
            return false;
        }
        f fVar = this.f1589b;
        f fVar2 = eVar.f1589b;
        if (fVar != null) {
            return fVar.equals(fVar2);
        }
        return fVar2 == null;
    }

    public boolean g(String str, int i10) {
        if (f(str)) {
            return true;
        }
        if (i10 >= this.f1588a.size()) {
            return false;
        }
        return this.f1588a.get(i10).equals(str) || this.f1588a.get(i10).equals("**") || this.f1588a.get(i10).equals("*");
    }

    public boolean h(String str, int i10) {
        return "__container".equals(str) || i10 < this.f1588a.size() - 1 || this.f1588a.get(i10).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f1588a.hashCode() * 31;
        f fVar = this.f1589b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public e i(f fVar) {
        e eVar = new e(this);
        eVar.f1589b = fVar;
        return eVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f1588a);
        sb2.append(",resolved=");
        sb2.append(this.f1589b != null);
        sb2.append('}');
        return sb2.toString();
    }

    private e(e eVar) {
        this.f1588a = new ArrayList(eVar.f1588a);
        this.f1589b = eVar.f1589b;
    }
}
