package p003a0;

import A.InterfaceC0628m0;
import A.j1;
import U.K0;
import android.util.Range;
import android.util.Size;
import java.util.Objects;
import p020b0.p0;
import p340w0.h;
import p354x.C;
import p354x.C3236g0;
import p354x.J0;

/* JADX INFO: compiled from: VideoEncoderConfigVideoProfileResolver.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements h<p0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j1 f13000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K0 f13001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f13002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0628m0.c f13003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C f13004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Range<Integer> f13005g;

    public m(String str, j1 j1Var, K0 k10, Size size, InterfaceC0628m0.c cVar, C c10, Range<Integer> range) {
        this.f12999a = str;
        this.f13000b = j1Var;
        this.f13001c = k10;
        this.f13002d = size;
        this.f13003e = cVar;
        this.f13004f = c10;
        this.f13005g = range;
    }

    private int b() {
        int iF = this.f13003e.f();
        Range<Integer> range = this.f13005g;
        Range<Integer> range2 = J0.f48461p;
        int iIntValue = !Objects.equals(range, range2) ? ((Integer) this.f13005g.clamp(Integer.valueOf(iF))).intValue() : iF;
        C3236g0.a("VidEncVdPrflRslvr", String.format("Resolved frame rate %dfps [Video profile frame rate: %dfps, Expected operating range: %s]", Integer.valueOf(iIntValue), Integer.valueOf(iF), Objects.equals(this.f13005g, range2) ? this.f13005g : "<UNSPECIFIED>"));
        return iIntValue;
    }

    @Override // p340w0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p0 get() {
        int iB = b();
        C3236g0.a("VidEncVdPrflRslvr", "Resolved VIDEO frame rate: " + iB + "fps");
        Range<Integer> rangeC = this.f13001c.c();
        C3236g0.a("VidEncVdPrflRslvr", "Using resolved VIDEO bitrate from EncoderProfiles");
        int iE = k.e(this.f13003e.c(), this.f13004f.a(), this.f13003e.b(), iB, this.f13003e.f(), this.f13002d.getWidth(), this.f13003e.k(), this.f13002d.getHeight(), this.f13003e.h(), rangeC);
        int iJ = this.f13003e.j();
        return p0.d().h(this.f12999a).g(this.f13000b).j(this.f13002d).b(iE).e(iB).i(iJ).d(k.b(this.f12999a, iJ)).a();
    }
}
