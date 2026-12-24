package M3;

import android.content.Context;

/* JADX INFO: compiled from: InstallReferrerClient.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: compiled from: InstallReferrerClient.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5867a;

        private b(Context context) {
            this.f5867a = context;
        }

        public a a() {
            Context context = this.f5867a;
            if (context != null) {
                return new M3.b(context);
            }
            throw new IllegalArgumentException("Please provide a valid Context.");
        }
    }

    public static b c(Context context) {
        return new b(context);
    }

    public abstract void a();

    public abstract d b();

    public abstract void d(c cVar);
}
