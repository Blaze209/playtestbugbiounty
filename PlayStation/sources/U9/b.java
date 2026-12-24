package U9;

import com.facebook.react.uimanager.D0;

/* JADX INFO: compiled from: PortalOriginGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f9532q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f9533u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private T9.a f9534v;

    public b(D0 d10, T9.a aVar) {
        super(d10);
        this.f9534v = aVar;
    }

    public String getDestination() {
        return this.f9532q;
    }

    public void h() {
        a aVarA = this.f9534v.a(this.f9532q);
        if (aVarA != null) {
            aVarA.k();
            f(aVarA);
            aVarA.j(this);
        }
    }

    public void j(String str) {
        a aVar;
        if (str != null || (aVar = this.f9533u) == null || aVar.getLastOrigin() == null || getId() != this.f9533u.getLastOrigin().getId()) {
            return;
        }
        this.f9533u.k();
    }

    public void setDestination(String str) {
        j(str);
        this.f9534v.e(this);
        this.f9532q = str;
        this.f9534v.d(this);
        h();
    }

    public void setLastDestination(a aVar) {
        this.f9533u = aVar;
    }
}
