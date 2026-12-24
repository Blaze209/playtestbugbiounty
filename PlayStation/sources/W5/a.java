package W5;

import O5.j;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DownsampleUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"LW5/a;", "", "<init>", "()V", "LJ5/g;", "rotationOptions", "LJ5/f;", "resizeOptions", "LO5/j;", "encodedImage", "", "maxBitmapDimension", "b", "(LJ5/g;LJ5/f;LO5/j;I)I", "pixelSize", "maxBitmapSizeInBytes", "c", "(LO5/j;II)I", "", "a", "(LJ5/g;LJ5/f;LO5/j;)F", "ratio", "e", "(F)I", "f", "d", "(LJ5/g;LO5/j;)I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10277a = new a();

    private a() {
    }

    public static final float a(J5.g rotationOptions, J5.f resizeOptions, j encodedImage) {
        l.g(rotationOptions, "rotationOptions");
        l.g(encodedImage, "encodedImage");
        if (!j.T0(encodedImage)) {
            throw new IllegalStateException("Check failed.");
        }
        if (resizeOptions == null || resizeOptions.com.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String <= 0 || resizeOptions.com.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String <= 0 || encodedImage.getWidth() == 0 || encodedImage.getHeight() == 0) {
            return 1.0f;
        }
        int iD = f10277a.d(rotationOptions, encodedImage);
        boolean z10 = iD == 90 || iD == 270;
        int height = z10 ? encodedImage.getHeight() : encodedImage.getWidth();
        int width = z10 ? encodedImage.getWidth() : encodedImage.getHeight();
        float f10 = resizeOptions.com.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String / height;
        float f11 = resizeOptions.com.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String / width;
        float fC = Lc.g.c(f10, f11);
        M4.a.E("DownsampleUtil", "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Integer.valueOf(resizeOptions.com.swmansion.reanimated.layoutReanimation.Snapshot.WIDTH java.lang.String), Integer.valueOf(resizeOptions.com.swmansion.reanimated.layoutReanimation.Snapshot.HEIGHT java.lang.String), Integer.valueOf(height), Integer.valueOf(width), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(fC));
        return fC;
    }

    public static final int b(J5.g rotationOptions, J5.f resizeOptions, j encodedImage, int maxBitmapDimension) {
        l.g(rotationOptions, "rotationOptions");
        l.g(encodedImage, "encodedImage");
        if (!j.T0(encodedImage)) {
            return 1;
        }
        float fA = a(rotationOptions, resizeOptions, encodedImage);
        int iF = encodedImage.T() == B5.b.JPEG ? f(fA) : e(fA);
        int iMax = Math.max(encodedImage.getHeight(), encodedImage.getWidth());
        float f10 = resizeOptions != null ? resizeOptions.maxBitmapDimension : maxBitmapDimension;
        while (iMax / iF > f10) {
            iF = encodedImage.T() == B5.b.JPEG ? iF * 2 : iF + 1;
        }
        return iF;
    }

    public static final int c(j encodedImage, int pixelSize, int maxBitmapSizeInBytes) {
        l.g(encodedImage, "encodedImage");
        int iI0 = encodedImage.i0();
        while ((((encodedImage.getWidth() * encodedImage.getHeight()) * pixelSize) / iI0) / iI0 > maxBitmapSizeInBytes) {
            iI0 *= 2;
        }
        return iI0;
    }

    private final int d(J5.g rotationOptions, j encodedImage) {
        if (!rotationOptions.j()) {
            return 0;
        }
        int iZ = encodedImage.Z();
        if (iZ == 0 || iZ == 90 || iZ == 180 || iZ == 270) {
            return iZ;
        }
        throw new IllegalStateException("Check failed.");
    }

    public static final int e(float ratio) {
        if (ratio > 0.6666667f) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            double d10 = i10;
            if ((1.0d / d10) + ((1.0d / (Math.pow(d10, 2.0d) - d10)) * ((double) 0.33333334f)) <= ratio) {
                return i10 - 1;
            }
            i10++;
        }
    }

    public static final int f(float ratio) {
        if (ratio > 0.6666667f) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            int i11 = i10 * 2;
            double d10 = 1.0d / ((double) i11);
            if (d10 + (((double) 0.33333334f) * d10) <= ratio) {
                return i10;
            }
            i10 = i11;
        }
    }
}
