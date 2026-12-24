package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.facebook.soloader.InterfaceC2010g;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class LocalExifThumbnailProducer implements v0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f23851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O4.i f23852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f23853c;

    @InterfaceC2010g
    private class Api24Utils {
        ExifInterface a(FileDescriptor fileDescriptor) {
            return new ExifInterface(fileDescriptor);
        }

        private Api24Utils() {
        }
    }

    class a extends n0<O5.j> {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ U5.b f23855y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1882n interfaceC1882n, h0 h0Var, f0 f0Var, String str, U5.b bVar) {
            super(interfaceC1882n, h0Var, f0Var, str);
            this.f23855y = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // J4.h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(O5.j jVar) {
            O5.j.p(jVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.n0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map<String, String> i(O5.j jVar) {
            return L4.g.of("createdThumbnail", Boolean.toString(jVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // J4.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public O5.j c() {
            ExifInterface exifInterfaceG = LocalExifThumbnailProducer.this.g(this.f23855y.v());
            if (exifInterfaceG == null || !exifInterfaceG.hasThumbnail()) {
                return null;
            }
            return LocalExifThumbnailProducer.this.e(LocalExifThumbnailProducer.this.f23852b.b((byte[]) L4.k.g(exifInterfaceG.getThumbnail())), exifInterfaceG);
        }
    }

    class b extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f23857a;

        b(n0 n0Var) {
            this.f23857a = n0Var;
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            this.f23857a.a();
        }
    }

    public LocalExifThumbnailProducer(Executor executor, O4.i iVar, ContentResolver contentResolver) {
        this.f23851a = executor;
        this.f23852b = iVar;
        this.f23853c = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public O5.j e(O4.h hVar, ExifInterface exifInterface) {
        Pair<Integer, Integer> pairD = Z5.c.d(new O4.j(hVar));
        int iH = h(exifInterface);
        int iIntValue = pairD != null ? ((Integer) pairD.first).intValue() : -1;
        int iIntValue2 = pairD != null ? ((Integer) pairD.second).intValue() : -1;
        P4.a aVarT0 = P4.a.T0(hVar);
        try {
            O5.j jVar = new O5.j((P4.a<O4.h>) aVarT0);
            P4.a.i0(aVarT0);
            jVar.K1(B5.b.JPEG);
            jVar.L1(iH);
            jVar.O1(iIntValue);
            jVar.J1(iIntValue2);
            return jVar;
        } catch (Throwable th) {
            P4.a.i0(aVarT0);
            throw th;
        }
    }

    private int h(ExifInterface exifInterface) {
        return Z5.f.a(Integer.parseInt((String) L4.k.g(exifInterface.getAttribute("Orientation"))));
    }

    @Override // com.facebook.imagepipeline.producers.v0
    public boolean a(J5.f fVar) {
        return w0.b(512, 512, fVar);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        h0 h0VarJ0 = f0Var.j0();
        U5.b bVarP = f0Var.p();
        f0Var.D("local", "exif");
        a aVar = new a(interfaceC1882n, h0VarJ0, f0Var, "LocalExifThumbnailProducer", bVarP);
        f0Var.t(new b(aVar));
        this.f23851a.execute(aVar);
    }

    boolean f(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canRead();
    }

    ExifInterface g(Uri uri) {
        String strE = T4.f.e(this.f23853c, uri);
        if (strE == null) {
            return null;
        }
        try {
            if (f(strE)) {
                return new ExifInterface(strE);
            }
            AssetFileDescriptor assetFileDescriptorA = T4.f.a(this.f23853c, uri);
            if (assetFileDescriptorA != null) {
                ExifInterface exifInterfaceA = new Api24Utils().a(assetFileDescriptorA.getFileDescriptor());
                assetFileDescriptorA.close();
                return exifInterfaceA;
            }
            return null;
        } catch (IOException unused) {
        } catch (StackOverflowError unused2) {
            M4.a.i(LocalExifThumbnailProducer.class, "StackOverflowError in ExifInterface constructor");
        }
    }
}
