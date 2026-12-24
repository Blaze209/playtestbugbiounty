package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LocalVideoThumbnailProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class U implements e0<P4.a<O5.e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f23879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f23880b;

    /* JADX INFO: compiled from: LocalVideoThumbnailProducer.java */
    class a extends n0<P4.a<O5.e>> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ U5.b f23881A;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ h0 f23883y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ f0 f23884z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1882n interfaceC1882n, h0 h0Var, f0 f0Var, String str, h0 h0Var2, f0 f0Var2, U5.b bVar) {
            super(interfaceC1882n, h0Var, f0Var, str);
            this.f23883y = h0Var2;
            this.f23884z = f0Var2;
            this.f23881A = bVar;
        }

        @Override // com.facebook.imagepipeline.producers.n0, J4.h
        protected void e(Exception exc) {
            super.e(exc);
            this.f23883y.c(this.f23884z, "VideoThumbnailProducer", false);
            this.f23884z.D("local", "video");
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
        public P4.a<O5.e> c() throws Throwable {
            String strI;
            try {
                strI = U.this.i(this.f23881A);
            } catch (IllegalArgumentException unused) {
                strI = null;
            }
            Bitmap bitmapCreateVideoThumbnail = strI != null ? ThumbnailUtils.createVideoThumbnail(strI, U.g(this.f23881A)) : null;
            if (bitmapCreateVideoThumbnail == null) {
                bitmapCreateVideoThumbnail = U.h(U.this.f23880b, this.f23881A.v());
            }
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            O5.f fVarR0 = O5.f.r0(bitmapCreateVideoThumbnail, H5.f.b(), O5.n.f6611d, 0);
            this.f23884z.e0("image_format", "thumbnail");
            fVarR0.I(this.f23884z.getExtras());
            return P4.a.T0(fVarR0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.n0, J4.h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(P4.a<O5.e> aVar) {
            super.f(aVar);
            this.f23883y.c(this.f23884z, "VideoThumbnailProducer", aVar != null);
            this.f23884z.D("local", "video");
        }
    }

    /* JADX INFO: compiled from: LocalVideoThumbnailProducer.java */
    class b extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f23885a;

        b(n0 n0Var) {
            this.f23885a = n0Var;
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            this.f23885a.a();
        }
    }

    public U(Executor executor, ContentResolver contentResolver) {
        this.f23879a = executor;
        this.f23880b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(U5.b bVar) {
        return (bVar.n() > 96 || bVar.m() > 96) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap h(ContentResolver contentResolver, Uri uri) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            L4.k.g(parcelFileDescriptorOpenFileDescriptor);
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(-1L);
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
                return frameAtTime;
            } catch (FileNotFoundException unused2) {
                if (mediaMetadataRetriever != null) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                if (mediaMetadataRetriever2 != null) {
                    try {
                        mediaMetadataRetriever2.release();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused5) {
            mediaMetadataRetriever = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i(U5.b bVar) {
        return T4.f.e(this.f23880b, bVar.v());
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<P4.a<O5.e>> interfaceC1882n, f0 f0Var) {
        h0 h0VarJ0 = f0Var.j0();
        U5.b bVarP = f0Var.p();
        f0Var.D("local", "video");
        a aVar = new a(interfaceC1882n, h0VarJ0, f0Var, "VideoThumbnailProducer", h0VarJ0, f0Var, bVarP);
        f0Var.t(new b(aVar));
        this.f23879a.execute(aVar);
    }
}
