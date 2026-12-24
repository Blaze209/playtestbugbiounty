package p052d0;

import android.util.Range;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.compat.quirk.a;
import java.util.HashSet;
import java.util.Set;
import p020b0.r0;
import p340w0.f;
import p354x.C3236g0;

/* JADX INFO: compiled from: VideoEncoderInfoWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f30709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Range<Integer> f30710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Range<Integer> f30711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<Size> f30712d;

    private e(r0 r0Var) {
        HashSet hashSet = new HashSet();
        this.f30712d = hashSet;
        this.f30709a = r0Var;
        int iB = r0Var.b();
        this.f30710b = Range.create(Integer.valueOf(iB), Integer.valueOf(((int) Math.ceil(4096.0d / ((double) iB))) * iB));
        int iG = r0Var.g();
        this.f30711c = Range.create(Integer.valueOf(iG), Integer.valueOf(((int) Math.ceil(2160.0d / ((double) iG))) * iG));
        hashSet.addAll(MediaCodecInfoReportIncorrectInfoQuirk.g());
    }

    private void k(Size size) {
        this.f30712d.add(size);
    }

    public static r0 l(r0 r0Var, Size size) {
        if (!(r0Var instanceof e)) {
            if (a.b(MediaCodecInfoReportIncorrectInfoQuirk.class) != null) {
                r0Var = new e(r0Var);
            } else if (size != null && !r0Var.a(size.getWidth(), size.getHeight())) {
                C3236g0.l("VideoEncoderInfoWrapper", String.format("Detected that the device does not support a size %s that should be valid in widths/heights = %s/%s", size, r0Var.h(), r0Var.j()));
                r0Var = new e(r0Var);
            }
        }
        if (size != null && (r0Var instanceof e)) {
            ((e) r0Var).k(size);
        }
        return r0Var;
    }

    @Override // p020b0.r0
    public int b() {
        return this.f30709a.b();
    }

    @Override // p020b0.r0
    public Range<Integer> c() {
        return this.f30709a.c();
    }

    @Override // p020b0.r0
    public boolean d() {
        return this.f30709a.d();
    }

    @Override // p020b0.r0
    public Range<Integer> e(int i10) {
        f.b(this.f30711c.contains(Integer.valueOf(i10)) && i10 % this.f30709a.g() == 0, "Not supported height: " + i10 + " which is not in " + this.f30711c + " or can not be divided by alignment " + this.f30709a.g());
        return this.f30710b;
    }

    @Override // p020b0.r0
    public Range<Integer> f(int i10) {
        f.b(this.f30710b.contains(Integer.valueOf(i10)) && i10 % this.f30709a.b() == 0, "Not supported width: " + i10 + " which is not in " + this.f30710b + " or can not be divided by alignment " + this.f30709a.b());
        return this.f30711c;
    }

    @Override // p020b0.r0
    public int g() {
        return this.f30709a.g();
    }

    @Override // p020b0.r0
    public Range<Integer> h() {
        return this.f30710b;
    }

    @Override // p020b0.r0
    public boolean i(int i10, int i11) {
        if (this.f30709a.i(i10, i11)) {
            return true;
        }
        for (Size size : this.f30712d) {
            if (size.getWidth() == i10 && size.getHeight() == i11) {
                return true;
            }
        }
        return this.f30710b.contains(Integer.valueOf(i10)) && this.f30711c.contains(Integer.valueOf(i11)) && i10 % this.f30709a.b() == 0 && i11 % this.f30709a.g() == 0;
    }

    @Override // p020b0.r0
    public Range<Integer> j() {
        return this.f30711c;
    }
}
