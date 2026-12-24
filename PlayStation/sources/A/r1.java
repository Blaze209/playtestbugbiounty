package A;

import android.content.Context;

/* JADX INFO: compiled from: UseCaseConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r1 f333a = new a();

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    class a implements r1 {
        a() {
        }

        @Override // A.r1
        public Z a(b bVar, int i10) {
            return null;
        }
    }

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public interface c {
        r1 a(Context context);
    }

    Z a(b bVar, int i10);
}
