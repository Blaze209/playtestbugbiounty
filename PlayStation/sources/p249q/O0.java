package p249q;

import A.G0;
import A.InterfaceC0643u0;
import A.L0;
import A.X;
import A.Z;
import A.Z0;
import A.q1;
import A.r1;
import android.content.Context;

/* JADX INFO: compiled from: Camera2UseCaseConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class O0 implements r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C3090j1 f44061b;

    public O0(Context context) {
        this.f44061b = C3090j1.c(context);
    }

    @Override // A.r1
    public Z a(r1.b bVar, int i10) {
        G0 g0F0 = G0.f0();
        Z0.b bVar2 = new Z0.b();
        bVar2.z(g2.b(bVar, i10));
        g0F0.W(q1.f316u, bVar2.o());
        g0F0.W(q1.f318w, N0.f44052a);
        X.a aVar = new X.a();
        aVar.v(g2.a(bVar, i10));
        g0F0.W(q1.f317v, aVar.h());
        g0F0.W(q1.f319x, bVar == r1.b.IMAGE_CAPTURE ? F1.f43990c : C3062a0.f44248a);
        if (bVar == r1.b.PREVIEW) {
            g0F0.W(InterfaceC0643u0.f384q, this.f44061b.f());
        }
        g0F0.W(InterfaceC0643u0.f379l, Integer.valueOf(this.f44061b.d(true).getRotation()));
        if (bVar == r1.b.VIDEO_CAPTURE || bVar == r1.b.STREAM_SHARING) {
            g0F0.W(q1.f310A, Boolean.TRUE);
        }
        return L0.d0(g0F0);
    }
}
