package F2;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: WebSettingsAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebSettingsBoundaryInterface f2262a;

    public o(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f2262a = webSettingsBoundaryInterface;
    }

    public void a(int i10) {
        this.f2262a.setForceDark(i10);
    }

    public void b(int i10) {
        this.f2262a.setForceDarkBehavior(i10);
    }

    public void c(boolean z10) {
        this.f2262a.setPaymentRequestEnabled(z10);
    }
}
