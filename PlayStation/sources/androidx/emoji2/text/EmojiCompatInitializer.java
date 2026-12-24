package androidx.emoji2.text;

import android.content.Context;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1434d;
import androidx.p018lifecycle.InterfaceC1444n;
import androidx.p018lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements A2.a<Boolean> {

    class a implements InterfaceC1434d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AbstractC1440j f16556q;

        a(AbstractC1440j abstractC1440j) {
            this.f16556q = abstractC1440j;
        }

        @Override // androidx.p018lifecycle.InterfaceC1434d
        public void onResume(InterfaceC1444n interfaceC1444n) {
            EmojiCompatInitializer.this.e();
            this.f16556q.c(this);
        }
    }

    static class b extends e.b {
        protected b(Context context) {
            super(new c(context));
            b(1);
        }
    }

    static class c implements e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f16558a;

        class a extends e.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e.h f16559a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ThreadPoolExecutor f16560b;

            a(e.h hVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f16559a = hVar;
                this.f16560b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.e.h
            public void a(Throwable th) {
                try {
                    this.f16559a.a(th);
                } finally {
                    this.f16560b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.e.h
            public void b(n nVar) {
                try {
                    this.f16559a.b(nVar);
                } finally {
                    this.f16560b.shutdown();
                }
            }
        }

        c(Context context) {
            this.f16558a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.e.g
        public void a(final e.h hVar) {
            final ThreadPoolExecutor threadPoolExecutorC = androidx.emoji2.text.b.c("EmojiCompatInitializer");
            threadPoolExecutorC.execute(new Runnable() { // from class: androidx.emoji2.text.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16601q.d(hVar, threadPoolExecutorC);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void d(e.h hVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                k kVarA = androidx.emoji2.text.c.a(this.f16558a);
                if (kVarA == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                kVarA.c(threadPoolExecutor);
                kVarA.a().a(new a(hVar, threadPoolExecutor));
            } catch (Throwable th) {
                hVar.a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    static class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                androidx.core.os.l.a("EmojiCompat.EmojiCompatInitializer.run");
                if (e.i()) {
                    e.c().l();
                }
            } finally {
                androidx.core.os.l.b();
            }
        }
    }

    @Override // A2.a
    public List<Class<? extends A2.a<?>>> b() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // A2.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean a(Context context) {
        e.h(new b(context));
        d(context);
        return Boolean.TRUE;
    }

    void d(Context context) {
        AbstractC1440j abstractC1440jP = ((InterfaceC1444n) androidx.startup.a.e(context).f(ProcessLifecycleInitializer.class)).p();
        abstractC1440jP.a(new a(abstractC1440jP));
    }

    void e() {
        androidx.emoji2.text.b.e().postDelayed(new d(), 500L);
    }
}
