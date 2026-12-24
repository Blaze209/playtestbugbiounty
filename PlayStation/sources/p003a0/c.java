package p003a0;

import A.InterfaceC0628m0;
import A.j1;
import U.AbstractC1096a;
import X.AbstractC1187a;
import p020b0.AbstractC1711a;
import p340w0.h;
import p354x.C3236g0;

/* JADX INFO: compiled from: AudioEncoderConfigAudioProfileResolver.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h<AbstractC1711a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j1 f12964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC1096a f12966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC1187a f12967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0628m0.a f12968f;

    public c(String str, int i10, j1 j1Var, AbstractC1096a abstractC1096a, AbstractC1187a abstractC1187a, InterfaceC0628m0.a aVar) {
        this.f12963a = str;
        this.f12965c = i10;
        this.f12964b = j1Var;
        this.f12966d = abstractC1096a;
        this.f12967e = abstractC1187a;
        this.f12968f = aVar;
    }

    @Override // p340w0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC1711a get() {
        C3236g0.a("AudioEncAdPrflRslvr", "Using resolved AUDIO bitrate from AudioProfile");
        return AbstractC1711a.d().f(this.f12963a).g(this.f12965c).e(this.f12964b).d(this.f12967e.e()).h(this.f12967e.f()).c(b.h(this.f12968f.b(), this.f12967e.e(), this.f12968f.c(), this.f12967e.f(), this.f12968f.g(), this.f12966d.b())).b();
    }
}
