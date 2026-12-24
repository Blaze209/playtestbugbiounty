package androidx.media3.session.legacy;

import android.media.VolumeProvider;
import android.os.Build;

/* JADX INFO: compiled from: VolumeProviderCompat.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f19627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VolumeProvider f19628f;

    /* JADX INFO: compiled from: VolumeProviderCompat.java */
    class a extends VolumeProvider {
        a(int i10, int i11, int i12, String str) {
            super(i10, i11, i12, str);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i10) {
            t.this.e(i10);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i10) {
            t.this.f(i10);
        }
    }

    /* JADX INFO: compiled from: VolumeProviderCompat.java */
    class b extends VolumeProvider {
        b(int i10, int i11, int i12) {
            super(i10, i11, i12);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i10) {
            t.this.e(i10);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i10) {
            t.this.f(i10);
        }
    }

    /* JADX INFO: compiled from: VolumeProviderCompat.java */
    private static class c {
        static void a(VolumeProvider volumeProvider, int i10) {
            volumeProvider.setCurrentVolume(i10);
        }
    }

    /* JADX INFO: compiled from: VolumeProviderCompat.java */
    public static abstract class d {
        public abstract void a(t tVar);
    }

    public t(int i10, int i11, int i12, String str) {
        this.f19623a = i10;
        this.f19624b = i11;
        this.f19626d = i12;
        this.f19625c = str;
    }

    public final int a() {
        return this.f19626d;
    }

    public final int b() {
        return this.f19624b;
    }

    public final int c() {
        return this.f19623a;
    }

    public Object d() {
        if (this.f19628f == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f19628f = new a(this.f19623a, this.f19624b, this.f19626d, this.f19625c);
            } else {
                this.f19628f = new b(this.f19623a, this.f19624b, this.f19626d);
            }
        }
        return this.f19628f;
    }

    public abstract void e(int i10);

    public abstract void f(int i10);

    public final void h(int i10) {
        this.f19626d = i10;
        c.a((VolumeProvider) d(), i10);
    }

    public void g(d dVar) {
    }
}
