package E1;

import android.view.Surface;

/* JADX INFO: compiled from: MediaCodecVideoDecoderException.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends p281s1.l {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f1878w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f1879x;

    public j(Throwable th, p281s1.m mVar, Surface surface) {
        super(th, mVar);
        this.f1878w = System.identityHashCode(surface);
        this.f1879x = surface == null || surface.isValid();
    }
}
