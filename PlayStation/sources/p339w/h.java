package p339w;

import A.I;
import p249q.L0;
import p249q.Y;
import p340w0.f;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: Camera2CameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Y f47935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private L0 f47936b;

    public h(Y y10) {
        this.f47935a = y10;
    }

    public static h a(InterfaceC3250o interfaceC3250o) {
        if (interfaceC3250o instanceof L0) {
            return ((L0) interfaceC3250o).y();
        }
        I iH = ((I) interfaceC3250o).h();
        f.b(iH instanceof Y, "CameraInfo doesn't contain Camera2 implementation.");
        return ((Y) iH).y();
    }

    public String b() {
        L0 l10 = this.f47936b;
        return l10 != null ? l10.e() : this.f47935a.e();
    }
}
