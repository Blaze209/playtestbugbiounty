package U9;

import com.facebook.react.uimanager.D0;

/* JADX INFO: compiled from: PortalDestinationGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f9529q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f9530u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private T9.a f9531v;

    public a(D0 d10, T9.a aVar) {
        super(d10);
        this.f9531v = aVar;
    }

    private void h() {
        b bVarB = this.f9531v.b(this.f9529q);
        if (bVarB != null) {
            bVarB.f(this);
            j(bVarB);
        }
    }

    public b getLastOrigin() {
        return this.f9530u;
    }

    public String getName() {
        return this.f9529q;
    }

    public void j(b bVar) {
        this.f9530u = bVar;
        bVar.setLastDestination(this);
    }

    public void k() {
        b bVar = this.f9530u;
        if (bVar != null) {
            f(bVar);
            this.f9530u.setLastDestination(null);
            this.f9530u = null;
        }
    }

    public void setName(String str) {
        this.f9529q = str;
        this.f9531v.c(this);
        h();
    }
}
