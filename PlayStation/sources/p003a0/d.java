package p003a0;

import A.j1;
import U.AbstractC1096a;
import X.AbstractC1187a;
import android.util.Range;
import p020b0.AbstractC1711a;
import p340w0.h;
import p354x.C3236g0;

/* JADX INFO: compiled from: AudioEncoderConfigDefaultResolver.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements h<AbstractC1711a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC1096a f12971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC1187a f12972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j1 f12973e;

    public d(String str, int i10, j1 j1Var, AbstractC1096a abstractC1096a, AbstractC1187a abstractC1187a) {
        this.f12969a = str;
        this.f12970b = i10;
        this.f12973e = j1Var;
        this.f12971c = abstractC1096a;
        this.f12972d = abstractC1187a;
    }

    @Override // p340w0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC1711a get() {
        Range<Integer> rangeB = this.f12971c.b();
        C3236g0.a("AudioEncCfgDefaultRslvr", "Using fallback AUDIO bitrate");
        return AbstractC1711a.d().f(this.f12969a).g(this.f12970b).e(this.f12973e).d(this.f12972d.e()).h(this.f12972d.f()).c(b.h(156000, this.f12972d.e(), 2, this.f12972d.f(), 48000, rangeB)).b();
    }
}
