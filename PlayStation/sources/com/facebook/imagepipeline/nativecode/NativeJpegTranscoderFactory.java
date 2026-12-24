package com.facebook.imagepipeline.nativecode;

/* JADX INFO: loaded from: classes2.dex */
@L4.d
public class NativeJpegTranscoderFactory implements W5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23773c;

    @L4.d
    public NativeJpegTranscoderFactory(int i10, boolean z10, boolean z11) {
        this.f23771a = i10;
        this.f23772b = z10;
        this.f23773c = z11;
    }

    @Override // W5.d
    @L4.d
    public W5.c createImageTranscoder(B5.c cVar, boolean z10) {
        if (cVar != B5.b.JPEG) {
            return null;
        }
        return new NativeJpegTranscoder(z10, this.f23771a, this.f23772b, this.f23773c);
    }
}
