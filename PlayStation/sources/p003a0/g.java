package p003a0;

import U.AbstractC1096a;
import X.AbstractC1187a;
import android.util.Range;
import p340w0.h;
import p354x.C3236g0;

/* JADX INFO: compiled from: AudioSettingsDefaultResolver.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements h<AbstractC1187a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1096a f12976a;

    public g(AbstractC1096a abstractC1096a) {
        this.f12976a = abstractC1096a;
    }

    @Override // p340w0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC1187a get() {
        int i10;
        int iF = b.f(this.f12976a);
        int iG = b.g(this.f12976a);
        int iC = this.f12976a.c();
        if (iC == -1) {
            C3236g0.a("DefAudioResolver", "Using fallback AUDIO channel count: 1");
            iC = 1;
        } else {
            C3236g0.a("DefAudioResolver", "Using supplied AUDIO channel count: " + iC);
        }
        Range<Integer> rangeD = this.f12976a.d();
        if (AbstractC1096a.f9190b.equals(rangeD)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Using fallback AUDIO sample rate: ");
            i10 = 44100;
            sb2.append(44100);
            sb2.append("Hz");
            C3236g0.a("DefAudioResolver", sb2.toString());
        } else {
            i10 = b.i(rangeD, iC, iG, ((Integer) rangeD.getUpper()).intValue());
            C3236g0.a("DefAudioResolver", "Using AUDIO sample rate resolved from AudioSpec: " + i10 + "Hz");
        }
        return AbstractC1187a.a().d(iF).c(iG).e(iC).f(i10).b();
    }
}
