package com.dylanvann.fastimage;

import android.content.Context;
import com.bumptech.glide.j;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import ke.B;
import ke.D;
import ke.E;
import ke.v;
import ke.x;
import p056d4.g;
import ze.AbstractC3383o;
import ze.C3373e;
import ze.InterfaceC3375g;
import ze.L;
import ze.w;

/* JADX INFO: loaded from: classes.dex */
public class FastImageOkHttpProgressGlideModule extends p209n4.c {
    private static final b progressListener = new b();

    class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f23425a;

        a(d dVar) {
            this.f23425a = dVar;
        }

        @Override // ke.v
        public D a(v.a aVar) throws IOException {
            B bP = aVar.p();
            try {
                D dA = aVar.a(bP);
                return dA.m0().b(new c(bP.getUrl().getUrl(), dA.getBody(), this.f23425a)).c();
            } catch (Throwable th) {
                throw new IOException(th);
            }
        }
    }

    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, FastImageProgressListener> f23426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, Long> f23427b;

        private boolean d(String str, long j10, long j11, float f10) {
            if (f10 != 0.0f && j10 != 0 && j11 != j10) {
                long j12 = (long) (((j10 * 100.0f) / j11) / f10);
                Long l10 = this.f23427b.get(str);
                if (l10 != null && j12 == l10.longValue()) {
                    return false;
                }
                this.f23427b.put(str, Long.valueOf(j12));
            }
            return true;
        }

        @Override // com.dylanvann.fastimage.FastImageOkHttpProgressGlideModule.d
        public void a(String str, long j10, long j11) {
            FastImageProgressListener fastImageProgressListener = this.f23426a.get(str);
            if (fastImageProgressListener == null) {
                return;
            }
            if (j11 <= j10) {
                c(str);
            }
            if (d(str, j10, j11, fastImageProgressListener.getGranularityPercentage())) {
                fastImageProgressListener.onProgress(str, j10, j11);
            }
        }

        void b(String str, FastImageProgressListener fastImageProgressListener) {
            this.f23426a.put(str, fastImageProgressListener);
        }

        void c(String str) {
            this.f23426a.remove(str);
            this.f23427b.remove(str);
        }

        private b() {
            this.f23426a = new WeakHashMap();
            this.f23427b = new HashMap();
        }
    }

    private static class c extends E {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final String f23428u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final E f23429v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final d f23430w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private InterfaceC3375g f23431x;

        class a extends AbstractC3383o {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            long f23432u;

            a(L l10) {
                super(l10);
                this.f23432u = 0L;
            }

            @Override // ze.AbstractC3383o, ze.L
            public long x1(C3373e c3373e, long j10) {
                long jX1 = super.x1(c3373e, j10);
                long contentLength = c.this.f23429v.getContentLength();
                if (jX1 == -1) {
                    this.f23432u = contentLength;
                } else {
                    this.f23432u += jX1;
                }
                c.this.f23430w.a(c.this.f23428u, this.f23432u, contentLength);
                return jX1;
            }
        }

        c(String str, E e10, d dVar) {
            this.f23428u = str;
            this.f23429v = e10;
            this.f23430w = dVar;
        }

        private L e0(L l10) {
            return new a(l10);
        }

        @Override // ke.E
        /* JADX INFO: renamed from: A */
        public x getF38232u() {
            return this.f23429v.getF38232u();
        }

        @Override // ke.E
        /* JADX INFO: renamed from: t */
        public long getContentLength() {
            return this.f23429v.getContentLength();
        }

        @Override // ke.E
        /* JADX INFO: renamed from: z1 */
        public InterfaceC3375g getBodySource() {
            if (this.f23431x == null) {
                this.f23431x = w.d(e0(this.f23429v.getBodySource()));
            }
            return this.f23431x;
        }
    }

    private interface d {
        void a(String str, long j10, long j11);
    }

    private static v createInterceptor(d dVar) {
        return new a(dVar);
    }

    static void expect(String str, FastImageProgressListener fastImageProgressListener) {
        progressListener.b(str, fastImageProgressListener);
    }

    static void forget(String str) {
        progressListener.c(str);
    }

    @Override // p209n4.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, j jVar) {
        jVar.t(g.class, InputStream.class, new com.bumptech.glide.integration.okhttp3.b.a(com.facebook.react.modules.network.j.f().C().a(createInterceptor(progressListener)).c()));
    }
}
