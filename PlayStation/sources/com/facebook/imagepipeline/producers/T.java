package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.CancellationSignal;
import android.util.Size;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LocalThumbnailBitmapSdk29Producer.java */
/* JADX INFO: loaded from: classes2.dex */
public class T implements e0<P4.a<O5.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f23870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f23871b;

    /* JADX INFO: compiled from: LocalThumbnailBitmapSdk29Producer.java */
    class a extends n0<P4.a<O5.e>> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ U5.b f23872A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f23873B;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ h0 f23875y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ f0 f23876z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1882n interfaceC1882n, h0 h0Var, f0 f0Var, String str, h0 h0Var2, f0 f0Var2, U5.b bVar, CancellationSignal cancellationSignal) {
            super(interfaceC1882n, h0Var, f0Var, str);
            this.f23875y = h0Var2;
            this.f23876z = f0Var2;
            this.f23872A = bVar;
            this.f23873B = cancellationSignal;
        }

        @Override // com.facebook.imagepipeline.producers.n0, J4.h
        protected void d() {
            super.d();
            this.f23873B.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.n0, J4.h
        protected void e(Exception exc) {
            super.e(exc);
            this.f23875y.c(this.f23876z, "LocalThumbnailBitmapSdk29Producer", false);
            this.f23876z.D("local", "thumbnail_bitmap");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // J4.h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(P4.a<O5.e> aVar) {
            P4.a.i0(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.n0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map<String, String> i(P4.a<O5.e> aVar) {
            return L4.g.of("createdThumbnail", String.valueOf(aVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // J4.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public P4.a<O5.e> c() throws IOException {
            String strE;
            Bitmap bitmapLoadThumbnail;
            Size size = new Size(this.f23872A.n(), this.f23872A.m());
            try {
                strE = T.this.e(this.f23872A);
            } catch (IllegalArgumentException unused) {
                strE = null;
            }
            if (strE != null) {
                bitmapLoadThumbnail = N4.a.c(N4.a.b(strE)) ? ThumbnailUtils.createVideoThumbnail(new File(strE), size, this.f23873B) : ThumbnailUtils.createImageThumbnail(new File(strE), size, this.f23873B);
            } else {
                bitmapLoadThumbnail = null;
            }
            if (bitmapLoadThumbnail == null) {
                bitmapLoadThumbnail = T.this.f23871b.loadThumbnail(this.f23872A.v(), size, this.f23873B);
            }
            if (bitmapLoadThumbnail == null) {
                return null;
            }
            O5.f fVarR0 = O5.f.r0(bitmapLoadThumbnail, H5.f.b(), O5.n.f6611d, 0);
            this.f23876z.e0("image_format", "thumbnail");
            fVarR0.I(this.f23876z.getExtras());
            return P4.a.T0(fVarR0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.n0, J4.h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(P4.a<O5.e> aVar) {
            super.f(aVar);
            this.f23875y.c(this.f23876z, "LocalThumbnailBitmapSdk29Producer", aVar != null);
            this.f23876z.D("local", "thumbnail_bitmap");
        }
    }

    /* JADX INFO: compiled from: LocalThumbnailBitmapSdk29Producer.java */
    class b extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f23877a;

        b(n0 n0Var) {
            this.f23877a = n0Var;
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            this.f23877a.a();
        }
    }

    public T(Executor executor, ContentResolver contentResolver) {
        this.f23870a = executor;
        this.f23871b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(U5.b bVar) {
        return T4.f.e(this.f23871b, bVar.v());
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, f0 f0Var) {
        h0 h0VarJ0 = f0Var.j0();
        U5.b bVarP = f0Var.p();
        f0Var.D("local", "thumbnail_bitmap");
        a aVar = new a(interfaceC1882n, h0VarJ0, f0Var, "LocalThumbnailBitmapSdk29Producer", h0VarJ0, f0Var, bVarP, new CancellationSignal());
        f0Var.t(new b(aVar));
        this.f23870a.execute(aVar);
    }
}
