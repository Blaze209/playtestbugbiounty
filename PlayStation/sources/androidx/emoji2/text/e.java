package androidx.emoji2.text;

import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: EmojiCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f16566n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f16567o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile e f16568p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<f> f16570b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f16572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final g f16573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i f16574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f16575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f16576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int[] f16577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f16578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f16579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f16580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d f16581m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f16569a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f16571c = 3;

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile j f16582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile n f16583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f16584c;

        /* JADX INFO: renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmojiCompat.java */
        class C0217a extends h {
            C0217a() {
            }

            @Override // androidx.emoji2.text.e.h
            public void a(Throwable th) {
                a.this.f16584c.n(th);
            }

            @Override // androidx.emoji2.text.e.h
            public void b(n nVar) {
                a.this.c(nVar);
            }
        }

        a(e eVar) {
            this.f16584c = eVar;
        }

        void b() {
            try {
                this.f16584c.f16573e.a(new C0217a());
            } catch (Throwable th) {
                this.f16584c.n(th);
            }
        }

        void c(n nVar) {
            if (nVar == null) {
                this.f16584c.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f16583b = nVar;
            n nVar2 = this.f16583b;
            i iVar = this.f16584c.f16574f;
            d dVar = this.f16584c.f16581m;
            e eVar = this.f16584c;
            this.f16582a = new j(nVar2, iVar, dVar, eVar.f16576h, eVar.f16577i, androidx.emoji2.text.i.a());
            this.f16584c.o();
        }

        CharSequence d(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f16582a.h(charSequence, i10, i11, i12, z10);
        }

        void e(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f16583b.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f16584c.f16575g);
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f16586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i f16587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f16588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f16589d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f16590e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Set<f> f16591f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f16592g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f16593h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f16594i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        d f16595j = new androidx.emoji2.text.d();

        protected b(g gVar) {
            p340w0.f.h(gVar, "metadataLoader cannot be null.");
            this.f16586a = gVar;
        }

        protected final g a() {
            return this.f16586a;
        }

        public b b(int i10) {
            this.f16594i = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static class c implements i {
        @Override // androidx.emoji2.text.e.i
        public M0.c a(o oVar) {
            return new M0.e(oVar);
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface d {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: EmojiCompat.java */
    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        AbstractC0218e f16596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Executor f16597b;

        f(Executor executor, AbstractC0218e abstractC0218e) {
            this.f16596a = abstractC0218e;
            this.f16597b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(Throwable th) {
            this.f16596a.a(th);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            this.f16596a.b();
        }

        void c(final Throwable th) {
            this.f16597b.execute(new Runnable() { // from class: androidx.emoji2.text.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16599q.e(th);
                }
            });
        }

        void d() {
            this.f16597b.execute(new Runnable() { // from class: androidx.emoji2.text.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16598q.f();
                }
            });
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface g {
        void a(h hVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class h {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface i {
        M0.c a(o oVar);
    }

    private e(b bVar) {
        this.f16575g = bVar.f16588c;
        this.f16576h = bVar.f16589d;
        this.f16577i = bVar.f16590e;
        this.f16578j = bVar.f16592g;
        this.f16579k = bVar.f16593h;
        this.f16573e = bVar.f16586a;
        this.f16580l = bVar.f16594i;
        this.f16581m = bVar.f16595j;
        p145j0.b bVar2 = new p145j0.b();
        this.f16570b = bVar2;
        i iVar = bVar.f16587b;
        this.f16574f = iVar == null ? new c() : iVar;
        Set<f> set = bVar.f16591f;
        if (set != null && !set.isEmpty()) {
            bVar2.addAll(bVar.f16591f);
        }
        this.f16572d = new a(this);
        m();
    }

    public static e c() {
        e eVar;
        synchronized (f16566n) {
            eVar = f16568p;
            p340w0.f.j(eVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean f(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return j.b(inputConnection, editable, i10, i11, z10);
    }

    public static boolean g(Editable editable, int i10, KeyEvent keyEvent) {
        return j.c(editable, i10, keyEvent);
    }

    public static e h(b bVar) {
        e eVar = f16568p;
        if (eVar == null) {
            synchronized (f16566n) {
                try {
                    eVar = f16568p;
                    if (eVar == null) {
                        eVar = new e(bVar);
                        f16568p = eVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return eVar;
    }

    public static boolean i() {
        return f16568p != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.f16569a.writeLock().lock();
        try {
            if (this.f16580l == 0) {
                this.f16571c = 0;
            }
            this.f16569a.writeLock().unlock();
            if (e() == 0) {
                this.f16572d.b();
            }
        } catch (Throwable th) {
            this.f16569a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f16579k;
    }

    public int e() {
        this.f16569a.readLock().lock();
        try {
            return this.f16571c;
        } finally {
            this.f16569a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f16578j;
    }

    public void l() {
        p340w0.f.j(this.f16580l == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f16569a.writeLock().lock();
        try {
            if (this.f16571c == 0) {
                this.f16569a.writeLock().unlock();
                return;
            }
            this.f16571c = 0;
            this.f16569a.writeLock().unlock();
            this.f16572d.b();
        } catch (Throwable th) {
            this.f16569a.writeLock().unlock();
            throw th;
        }
    }

    void n(Throwable th) {
        Set<f> set = this.f16570b;
        ArrayList arrayList = new ArrayList(set.size());
        this.f16569a.writeLock().lock();
        try {
            this.f16571c = 2;
            arrayList.addAll(set);
            set.clear();
            this.f16569a.writeLock().unlock();
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((f) arrayList.get(i10)).c(th);
            }
        } catch (Throwable th2) {
            this.f16569a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        Set<f> set = this.f16570b;
        ArrayList arrayList = new ArrayList(set.size());
        this.f16569a.writeLock().lock();
        try {
            this.f16571c = 1;
            arrayList.addAll(set);
            set.clear();
            this.f16569a.writeLock().unlock();
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((f) arrayList.get(i10)).d();
            }
        } catch (Throwable th) {
            this.f16569a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence p(CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11) {
        return r(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12) {
        return s(charSequence, i10, i11, i12, 0);
    }

    public CharSequence s(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        p340w0.f.j(k(), "Not initialized yet");
        p340w0.f.e(i10, "start cannot be negative");
        p340w0.f.e(i11, "end cannot be negative");
        p340w0.f.e(i12, "maxEmojiCount cannot be negative");
        p340w0.f.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        p340w0.f.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        p340w0.f.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f16575g : false;
        } else {
            z10 = true;
        }
        return this.f16572d.d(charSequence, i10, i11, i12, z10);
    }

    public void t(AbstractC0218e abstractC0218e) {
        u(androidx.emoji2.text.b.f(), abstractC0218e);
    }

    public void u(Executor executor, AbstractC0218e abstractC0218e) {
        p340w0.f.h(abstractC0218e, "initCallback cannot be null");
        p340w0.f.h(executor, "executor cannot be null");
        f fVar = new f(executor, abstractC0218e);
        this.f16569a.writeLock().lock();
        try {
            if (this.f16571c == 1) {
                fVar.d();
            } else if (this.f16571c == 2) {
                fVar.c(new IllegalStateException("Initialization failed prior to registering this callback, please add an initialization callback to the EmojiCompat.Config instead to see the cause."));
            } else {
                this.f16570b.add(fVar);
            }
        } finally {
            this.f16569a.writeLock().unlock();
        }
    }

    public void v(AbstractC0218e abstractC0218e) {
        p340w0.f.h(abstractC0218e, "initCallback cannot be null");
        this.f16569a.writeLock().lock();
        try {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f16570b) {
                if (fVar.f16596a == abstractC0218e) {
                    arrayList.add(fVar);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f16570b.remove((f) it.next());
            }
        } finally {
            this.f16569a.writeLock().unlock();
        }
    }

    public void w(EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f16572d.e(editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class AbstractC0218e {
        public void b() {
        }

        public void a(Throwable th) {
        }
    }
}
