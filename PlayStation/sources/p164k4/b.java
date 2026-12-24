package p164k4;

import V3.a;
import android.graphics.Bitmap;
import p007a4.d;

/* JADX INFO: compiled from: GifBitmapProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a.InterfaceC0139a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f38055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p007a4.b f38056b;

    public b(d dVar, p007a4.b bVar) {
        this.f38055a = dVar;
        this.f38056b = bVar;
    }

    @Override // V3.a.InterfaceC0139a
    public Bitmap a(int i10, int i11, Bitmap.Config config) {
        return this.f38055a.e(i10, i11, config);
    }

    @Override // V3.a.InterfaceC0139a
    public int[] b(int i10) {
        p007a4.b bVar = this.f38056b;
        return bVar == null ? new int[i10] : (int[]) bVar.e(i10, int[].class);
    }

    @Override // V3.a.InterfaceC0139a
    public void c(Bitmap bitmap) {
        this.f38055a.c(bitmap);
    }

    @Override // V3.a.InterfaceC0139a
    public void d(byte[] bArr) {
        p007a4.b bVar = this.f38056b;
        if (bVar == null) {
            return;
        }
        bVar.c(bArr);
    }

    @Override // V3.a.InterfaceC0139a
    public byte[] e(int i10) {
        p007a4.b bVar = this.f38056b;
        return bVar == null ? new byte[i10] : (byte[]) bVar.e(i10, byte[].class);
    }

    @Override // V3.a.InterfaceC0139a
    public void f(int[] iArr) {
        p007a4.b bVar = this.f38056b;
        if (bVar == null) {
            return;
        }
        bVar.c(iArr);
    }
}
