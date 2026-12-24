package p281s1;

import Z0.I;
import android.content.Context;
import p037c1.S;
import p037c1.r;

/* JADX INFO: renamed from: s1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultMediaCodecAdapterFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3195i implements j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f45984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45985b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f45986c = true;

    public C3195i(Context context) {
        this.f45984a = context;
    }

    private boolean c() {
        int i10 = S.f22447a;
        if (i10 >= 31) {
            return true;
        }
        Context context = this.f45984a;
        return context != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // s1.j.b
    public j a(j.a aVar) {
        int i10;
        if (S.f22447a < 23 || !((i10 = this.f45985b) == 1 || (i10 == 0 && c()))) {
            return new H.b().a(aVar);
        }
        int iK = I.k(aVar.f45989c.f12337n);
        r.g("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + S.A0(iK));
        C3188b.C0515b c0515b = new C3188b.C0515b(iK);
        c0515b.e(this.f45986c);
        return c0515b.a(aVar);
    }

    public C3195i b() {
        this.f45985b = 1;
        return this;
    }
}
