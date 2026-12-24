package android.support.v4.media.session;

import androidx.media.AudioAttributesCompat;

/* JADX INFO: compiled from: MediaControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioAttributesCompat f13650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13653e;

    a(int i10, int i11, int i12, int i13, int i14) {
        this(i10, new AudioAttributesCompat.a().b(i11).a(), i12, i13, i14);
    }

    a(int i10, AudioAttributesCompat audioAttributesCompat, int i11, int i12, int i13) {
        this.f13649a = i10;
        this.f13650b = audioAttributesCompat;
        this.f13651c = i11;
        this.f13652d = i12;
        this.f13653e = i13;
    }
}
