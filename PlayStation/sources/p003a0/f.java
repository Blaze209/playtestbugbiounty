package p003a0;

import A.InterfaceC0628m0;
import U.AbstractC1096a;
import X.AbstractC1187a;
import android.util.Range;
import p340w0.h;
import p354x.C3236g0;

/* JADX INFO: compiled from: AudioSettingsAudioProfileResolver.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements h<AbstractC1187a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1096a f12974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0628m0.a f12975b;

    public f(AbstractC1096a abstractC1096a, InterfaceC0628m0.a aVar) {
        this.f12974a = abstractC1096a;
        this.f12975b = aVar;
    }

    @Override // p340w0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC1187a get() {
        int iF = b.f(this.f12974a);
        int iG = b.g(this.f12974a);
        int iC = this.f12974a.c();
        Range<Integer> rangeD = this.f12974a.d();
        int iC2 = this.f12975b.c();
        if (iC == -1) {
            C3236g0.a("AudioSrcAdPrflRslvr", "Resolved AUDIO channel count from AudioProfile: " + iC2);
            iC = iC2;
        } else {
            C3236g0.a("AudioSrcAdPrflRslvr", "Media spec AUDIO channel count overrides AudioProfile [AudioProfile channel count: " + iC2 + ", Resolved Channel Count: " + iC + "]");
        }
        int iG2 = this.f12975b.g();
        int i10 = b.i(rangeD, iC, iG, iG2);
        C3236g0.a("AudioSrcAdPrflRslvr", "Using resolved AUDIO sample rate or nearest supported from AudioProfile: " + i10 + "Hz. [AudioProfile sample rate: " + iG2 + "Hz]");
        return AbstractC1187a.a().d(iF).c(iG).e(iC).f(i10).b();
    }
}
