package F2;

import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: WebkitToCompatConverter.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f2341a;

    public v(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f2341a = webkitToCompatConverterBoundaryInterface;
    }

    public o a(WebSettings webSettings) {
        return new o((WebSettingsBoundaryInterface) Ce.a.a(WebSettingsBoundaryInterface.class, this.f2341a.convertSettings(webSettings)));
    }
}
