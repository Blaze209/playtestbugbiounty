package p249q;

import A.r1;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;

/* JADX INFO: compiled from: TemplateTypeUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class g2 {

    /* JADX INFO: compiled from: TemplateTypeUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44388a;

        static {
            int[] iArr = new int[r1.b.values().length];
            f44388a = iArr;
            try {
                iArr[r1.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44388a[r1.b.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44388a[r1.b.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44388a[r1.b.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44388a[r1.b.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int a(r1.b bVar, int i10) {
        int i11 = a.f44388a[bVar.ordinal()];
        if (i11 != 1) {
            return (i11 == 2 && b.b(PreviewUnderExposureQuirk.class) == null) ? 3 : 1;
        }
        return i10 == 2 ? 5 : 2;
    }

    public static int b(r1.b bVar, int i10) {
        int i11 = a.f44388a[bVar.ordinal()];
        if (i11 != 1) {
            return (i11 == 2 && b.b(PreviewUnderExposureQuirk.class) == null) ? 3 : 1;
        }
        return i10 == 2 ? 5 : 1;
    }
}
