package G1;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtractorsFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f2892a = new u() { // from class: G1.t
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return u.b();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ InterfaceC0715p[] b() {
        return new InterfaceC0715p[0];
    }

    InterfaceC0715p[] d();

    default InterfaceC0715p[] f(Uri uri, Map<String, List<String>> map) {
        return d();
    }

    default u a(d2.r.a aVar) {
        return this;
    }

    @Deprecated
    default u e(boolean z10) {
        return this;
    }
}
