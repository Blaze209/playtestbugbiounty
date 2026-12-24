package androidx.media3.session;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.Arrays;
import p037c1.C1774a;
import p037c1.InterfaceC1776c;

/* JADX INFO: renamed from: androidx.media3.session.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheBitmapLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1475a implements InterfaceC1776c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1776c f19029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0235a f19030b;

    public C1475a(InterfaceC1776c interfaceC1776c) {
        this.f19029a = interfaceC1776c;
    }

    @Override // p037c1.InterfaceC1776c
    public com.google.common.util.concurrent.q<Bitmap> a(Uri uri) {
        C0235a c0235a = this.f19030b;
        if (c0235a != null && c0235a.b(uri)) {
            return this.f19030b.a();
        }
        com.google.common.util.concurrent.q<Bitmap> qVarA = this.f19029a.a(uri);
        this.f19030b = new C0235a(uri, qVarA);
        return qVarA;
    }

    @Override // p037c1.InterfaceC1776c
    public com.google.common.util.concurrent.q<Bitmap> b(byte[] bArr) {
        C0235a c0235a = this.f19030b;
        if (c0235a != null && c0235a.c(bArr)) {
            return this.f19030b.a();
        }
        com.google.common.util.concurrent.q<Bitmap> qVarB = this.f19029a.b(bArr);
        this.f19030b = new C0235a(bArr, qVarB);
        return qVarB;
    }

    /* JADX INFO: renamed from: androidx.media3.session.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheBitmapLoader.java */
    private static class C0235a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f19031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f19032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.common.util.concurrent.q<Bitmap> f19033c;

        public C0235a(byte[] bArr, com.google.common.util.concurrent.q<Bitmap> qVar) {
            this.f19031a = bArr;
            this.f19032b = null;
            this.f19033c = qVar;
        }

        public com.google.common.util.concurrent.q<Bitmap> a() {
            return (com.google.common.util.concurrent.q) C1774a.j(this.f19033c);
        }

        public boolean b(Uri uri) {
            Uri uri2 = this.f19032b;
            return uri2 != null && uri2.equals(uri);
        }

        public boolean c(byte[] bArr) {
            byte[] bArr2 = this.f19031a;
            return bArr2 != null && Arrays.equals(bArr2, bArr);
        }

        public C0235a(Uri uri, com.google.common.util.concurrent.q<Bitmap> qVar) {
            this.f19031a = null;
            this.f19032b = uri;
            this.f19033c = qVar;
        }
    }
}
