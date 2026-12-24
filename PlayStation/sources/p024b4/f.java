package p024b4;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f21879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f21880b;

        a(Context context, String str) {
            this.f21879a = context;
            this.f21880b = str;
        }

        @Override // b4.d.a
        public File a() {
            File cacheDir = this.f21879a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f21880b != null ? new File(cacheDir, this.f21880b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
