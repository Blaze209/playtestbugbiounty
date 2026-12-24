package androidx.media3.session.legacy;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: MediaSessionManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f19570b = Log.isLoggable("MediaSessionManager", 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f19571c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile m f19572d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f19573a;

    /* JADX INFO: compiled from: MediaSessionManager.java */
    interface a {
        boolean a(f fVar);
    }

    /* JADX INFO: compiled from: MediaSessionManager.java */
    private static class b extends d {
        b(Context context) {
            super(context);
            this.f19577a = context;
        }

        private boolean e(f fVar) {
            return b().checkPermission("android.permission.MEDIA_CONTENT_CONTROL", fVar.b(), fVar.a()) == 0;
        }

        @Override // androidx.media3.session.legacy.m.d, androidx.media3.session.legacy.m.a
        public boolean a(f fVar) {
            return e(fVar) || super.a(fVar);
        }
    }

    /* JADX INFO: compiled from: MediaSessionManager.java */
    private static final class c extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        MediaSessionManager f19574d;

        c(Context context) {
            super(context);
            this.f19574d = (MediaSessionManager) context.getSystemService("media_session");
        }

        @Override // androidx.media3.session.legacy.m.b, androidx.media3.session.legacy.m.d, androidx.media3.session.legacy.m.a
        public boolean a(f fVar) {
            return super.a(fVar);
        }

        /* JADX INFO: compiled from: MediaSessionManager.java */
        private static final class a extends d.a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final MediaSessionManager.RemoteUserInfo f19575d;

            a(String str, int i10, int i11) {
                super(str, i10, i11);
                this.f19575d = Y0.c.a(str, i10, i11);
            }

            static String c(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
                return remoteUserInfo.getPackageName();
            }

            a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
                super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
                this.f19575d = remoteUserInfo;
            }
        }
    }

    /* JADX INFO: compiled from: MediaSessionManager.java */
    private static class d implements a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final boolean f19576c = m.f19570b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f19577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ContentResolver f19578b;

        /* JADX INFO: compiled from: MediaSessionManager.java */
        static class a implements f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f19579a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f19580b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f19581c;

            a(String str, int i10, int i11) {
                this.f19579a = str;
                this.f19580b = i10;
                this.f19581c = i11;
            }

            @Override // androidx.media3.session.legacy.m.f
            public int a() {
                return this.f19581c;
            }

            @Override // androidx.media3.session.legacy.m.f
            public int b() {
                return this.f19580b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (this.f19580b < 0 || aVar.f19580b < 0) {
                    return TextUtils.equals(this.f19579a, aVar.f19579a) && this.f19581c == aVar.f19581c;
                }
                return TextUtils.equals(this.f19579a, aVar.f19579a) && this.f19580b == aVar.f19580b && this.f19581c == aVar.f19581c;
            }

            public int hashCode() {
                return p340w0.b.b(this.f19579a, Integer.valueOf(this.f19581c));
            }

            @Override // androidx.media3.session.legacy.m.f
            public String i() {
                return this.f19579a;
            }
        }

        d(Context context) {
            this.f19577a = context;
            this.f19578b = context.getContentResolver();
        }

        private boolean d(f fVar, String str) {
            if (fVar.b() < 0) {
                return this.f19577a.getPackageManager().checkPermission(str, fVar.i()) == 0;
            }
            return this.f19577a.checkPermission(str, fVar.b(), fVar.a()) == 0;
        }

        @Override // androidx.media3.session.legacy.m.a
        public boolean a(f fVar) {
            try {
                if (this.f19577a.getPackageManager().getApplicationInfo(fVar.i(), 0) == null) {
                    return false;
                }
                return d(fVar, "android.permission.STATUS_BAR_SERVICE") || d(fVar, "android.permission.MEDIA_CONTENT_CONTROL") || fVar.a() == 1000 || c(fVar);
            } catch (PackageManager.NameNotFoundException unused) {
                if (f19576c) {
                    Log.d("MediaSessionManager", "Package " + fVar.i() + " doesn't exist");
                }
                return false;
            }
        }

        public Context b() {
            return this.f19577a;
        }

        boolean c(f fVar) {
            String string = Settings.Secure.getString(this.f19578b, "enabled_notification_listeners");
            if (string != null) {
                for (String str : string.split(":")) {
                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                    if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(fVar.i())) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MediaSessionManager.java */
    interface f {
        int a();

        int b();

        String i();
    }

    private m(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f19573a = new c(context);
        } else {
            this.f19573a = new b(context);
        }
    }

    public static m a(Context context) {
        m mVar;
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        synchronized (f19571c) {
            try {
                if (f19572d == null) {
                    f19572d = new m(context.getApplicationContext());
                }
                mVar = f19572d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    public boolean b(e eVar) {
        if (eVar != null) {
            return this.f19573a.a(eVar.f19582a);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }

    /* JADX INFO: compiled from: MediaSessionManager.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f f19582a;

        public e(String str, int i10, int i11) {
            if (str == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.f19582a = new c.a(str, i10, i11);
            } else {
                this.f19582a = new d.a(str, i10, i11);
            }
        }

        public String a() {
            return this.f19582a.i();
        }

        public int b() {
            return this.f19582a.b();
        }

        public int c() {
            return this.f19582a.a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof e) {
                return this.f19582a.equals(((e) obj).f19582a);
            }
            return false;
        }

        public int hashCode() {
            return this.f19582a.hashCode();
        }

        public e(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            String strC = c.a.c(remoteUserInfo);
            if (strC != null) {
                if (!TextUtils.isEmpty(strC)) {
                    this.f19582a = new c.a(remoteUserInfo);
                    return;
                }
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            throw new NullPointerException("package shouldn't be null");
        }
    }
}
