package A0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: InputContentInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f426a;

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f427a;

        a(Object obj) {
            this.f427a = (InputContentInfo) obj;
        }

        @Override // A0.d.b
        public Uri a() {
            return this.f427a.getLinkUri();
        }

        @Override // A0.d.b
        public Uri b() {
            return this.f427a.getContentUri();
        }

        @Override // A0.d.b
        public void c() {
            this.f427a.requestPermission();
        }

        @Override // A0.d.b
        public Object d() {
            return this.f427a;
        }

        @Override // A0.d.b
        public ClipDescription getDescription() {
            return this.f427a.getDescription();
        }
    }

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private interface b {
        Uri a();

        Uri b();

        void c();

        Object d();

        ClipDescription getDescription();
    }

    private d(b bVar) {
        this.f426a = bVar;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f426a.b();
    }

    public ClipDescription b() {
        return this.f426a.getDescription();
    }

    public Uri c() {
        return this.f426a.a();
    }

    public void d() {
        this.f426a.c();
    }

    public Object e() {
        return this.f426a.d();
    }
}
