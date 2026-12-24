package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends e.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f16620k = new a();

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class a {
        public Typeface a(Context context, v0.g.b bVar) {
            return p325v0.g.a(context, null, new v0.g.b[]{bVar});
        }

        public v0.g.a b(Context context, p325v0.e eVar) {
            return p325v0.g.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    static class b implements e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f16621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p325v0.e f16622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f16623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f16624d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f16625e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f16626f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f16627g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        e.h f16628h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f16629i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f16630j;

        b(Context context, p325v0.e eVar, a aVar) {
            p340w0.f.h(context, "Context cannot be null");
            p340w0.f.h(eVar, "FontRequest cannot be null");
            this.f16621a = context.getApplicationContext();
            this.f16622b = eVar;
            this.f16623c = aVar;
        }

        private void b() {
            synchronized (this.f16624d) {
                try {
                    this.f16628h = null;
                    ContentObserver contentObserver = this.f16629i;
                    if (contentObserver != null) {
                        this.f16623c.c(this.f16621a, contentObserver);
                        this.f16629i = null;
                    }
                    Handler handler = this.f16625e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f16630j);
                    }
                    this.f16625e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f16627g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f16626f = null;
                    this.f16627g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private v0.g.b e() {
            try {
                v0.g.a aVarB = this.f16623c.b(this.f16621a, this.f16622b);
                if (aVarB.c() == 0) {
                    v0.g.b[] bVarArrB = aVarB.b();
                    if (bVarArrB == null || bVarArrB.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrB[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.c() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.e.g
        public void a(e.h hVar) {
            p340w0.f.h(hVar, "LoaderCallback cannot be null");
            synchronized (this.f16624d) {
                this.f16628h = hVar;
            }
            d();
        }

        void c() {
            synchronized (this.f16624d) {
                try {
                    if (this.f16628h == null) {
                        return;
                    }
                    try {
                        v0.g.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f16624d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            androidx.core.os.l.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f16623c.a(this.f16621a, bVarE);
                            ByteBuffer byteBufferE = androidx.core.graphics.m.e(this.f16621a, null, bVarE.d());
                            if (byteBufferE == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n nVarB = n.b(typefaceA, byteBufferE);
                            androidx.core.os.l.b();
                            synchronized (this.f16624d) {
                                try {
                                    e.h hVar = this.f16628h;
                                    if (hVar != null) {
                                        hVar.b(nVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            androidx.core.os.l.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f16624d) {
                            try {
                                e.h hVar2 = this.f16628h;
                                if (hVar2 != null) {
                                    hVar2.a(th3);
                                }
                                b();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }

        void d() {
            synchronized (this.f16624d) {
                try {
                    if (this.f16628h == null) {
                        return;
                    }
                    if (this.f16626f == null) {
                        ThreadPoolExecutor threadPoolExecutorC = androidx.emoji2.text.b.c("emojiCompat");
                        this.f16627g = threadPoolExecutorC;
                        this.f16626f = threadPoolExecutorC;
                    }
                    this.f16626f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f16631q.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f16624d) {
                this.f16626f = executor;
            }
        }
    }

    public k(Context context, p325v0.e eVar) {
        super(new b(context, eVar, f16620k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
