package p003a0;

import A.j1;
import U.K0;
import android.util.Range;
import android.util.Size;
import java.util.Objects;
import p020b0.p0;
import p036c0.b;
import p340w0.h;
import p354x.C;
import p354x.C3236g0;
import p354x.J0;

/* JADX INFO: compiled from: VideoEncoderConfigDefaultResolver.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements h<p0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Size f12991g = new Size(1280, 720);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Range<Integer> f12992h = new Range<>(1, 60);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j1 f12994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K0 f12995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f12996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C f12997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Range<Integer> f12998f;

    public l(String str, j1 j1Var, K0 k10, Size size, C c10, Range<Integer> range) {
        this.f12993a = str;
        this.f12994b = j1Var;
        this.f12995c = k10;
        this.f12996d = size;
        this.f12997e = c10;
        this.f12998f = range;
    }

    private int b() {
        Range<Integer> range = this.f12998f;
        Range<Integer> range2 = J0.f48461p;
        int iIntValue = !Objects.equals(range, range2) ? ((Integer) f12992h.clamp((Integer) this.f12998f.getUpper())).intValue() : 30;
        C3236g0.a("VidEncCfgDefaultRslvr", String.format("Default resolved frame rate: %dfps. [Expected operating range: %s]", Integer.valueOf(iIntValue), Objects.equals(this.f12998f, range2) ? this.f12998f : "<UNSPECIFIED>"));
        return iIntValue;
    }

    @Override // p340w0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p0 get() {
        int iB = b();
        C3236g0.a("VidEncCfgDefaultRslvr", "Resolved VIDEO frame rate: " + iB + "fps");
        Range<Integer> rangeC = this.f12995c.c();
        C3236g0.a("VidEncCfgDefaultRslvr", "Using fallback VIDEO bitrate");
        int iA = this.f12997e.a();
        int width = this.f12996d.getWidth();
        Size size = f12991g;
        int iE = k.e(14000000, iA, 8, iB, 30, width, size.getWidth(), this.f12996d.getHeight(), size.getHeight(), rangeC);
        int iA2 = b.a(this.f12993a, this.f12997e);
        return p0.d().h(this.f12993a).g(this.f12994b).j(this.f12996d).b(iE).e(iB).i(iA2).d(k.b(this.f12993a, iA2)).a();
    }
}
