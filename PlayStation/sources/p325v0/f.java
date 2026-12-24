package p325v0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.core.graphics.g;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p145j0.j;
import p145j0.k;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j<String, Typeface> f47729a = new j<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f47730b = h.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f47731c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final k<String, ArrayList<p340w0.a<e>>> f47732d = new k<>();

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f47733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f47734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p325v0.e f47735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f47736d;

        a(String str, Context context, p325v0.e eVar, int i10) {
            this.f47733a = str;
            this.f47734b = context;
            this.f47735c = eVar;
            this.f47736d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return f.c(this.f47733a, this.f47734b, this.f47735c, this.f47736d);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class b implements p340w0.a<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p325v0.a f47737a;

        b(p325v0.a aVar) {
            this.f47737a = aVar;
        }

        @Override // p340w0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f47737a.b(eVar);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class c implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f47738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f47739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p325v0.e f47740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f47741d;

        c(String str, Context context, p325v0.e eVar, int i10) {
            this.f47738a = str;
            this.f47739b = context;
            this.f47740c = eVar;
            this.f47741d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return f.c(this.f47738a, this.f47739b, this.f47740c, this.f47741d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class d implements p340w0.a<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f47742a;

        d(String str) {
            this.f47742a = str;
        }

        @Override // p340w0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (f.f47731c) {
                try {
                    k<String, ArrayList<p340w0.a<e>>> kVar = f.f47732d;
                    ArrayList<p340w0.a<e>> arrayList = kVar.get(this.f47742a);
                    if (arrayList == null) {
                        return;
                    }
                    kVar.remove(this.f47742a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        arrayList.get(i10).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(p325v0.e eVar, int i10) {
        return eVar.d() + "-" + i10;
    }

    @SuppressLint({"WrongConstant"})
    private static int b(g.a aVar) {
        int i10 = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        g.b[] bVarArrB = aVar.b();
        if (bVarArrB != null && bVarArrB.length != 0) {
            i10 = 0;
            for (g.b bVar : bVarArrB) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i10;
    }

    static e c(String str, Context context, p325v0.e eVar, int i10) {
        j<String, Typeface> jVar = f47729a;
        Typeface typefaceC = jVar.c(str);
        if (typefaceC != null) {
            return new e(typefaceC);
        }
        try {
            g.a aVarE = p325v0.d.e(context, eVar, null);
            int iB = b(aVarE);
            if (iB != 0) {
                return new e(iB);
            }
            Typeface typefaceB = g.b(context, null, aVarE.b(), i10);
            if (typefaceB == null) {
                return new e(-3);
            }
            jVar.d(str, typefaceB);
            return new e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    static Typeface d(Context context, p325v0.e eVar, int i10, Executor executor, p325v0.a aVar) {
        String strA = a(eVar, i10);
        Typeface typefaceC = f47729a.c(strA);
        if (typefaceC != null) {
            aVar.b(new e(typefaceC));
            return typefaceC;
        }
        b bVar = new b(aVar);
        synchronized (f47731c) {
            try {
                k<String, ArrayList<p340w0.a<e>>> kVar = f47732d;
                ArrayList<p340w0.a<e>> arrayList = kVar.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<p340w0.a<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                kVar.put(strA, arrayList2);
                c cVar = new c(strA, context, eVar, i10);
                if (executor == null) {
                    executor = f47730b;
                }
                h.b(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, p325v0.e eVar, p325v0.a aVar, int i10, int i11) {
        String strA = a(eVar, i10);
        Typeface typefaceC = f47729a.c(strA);
        if (typefaceC != null) {
            aVar.b(new e(typefaceC));
            return typefaceC;
        }
        if (i11 == -1) {
            e eVarC = c(strA, context, eVar, i10);
            aVar.b(eVarC);
            return eVarC.f47743a;
        }
        try {
            e eVar2 = (e) h.c(f47730b, new a(strA, context, eVar, i10), i11);
            aVar.b(eVar2);
            return eVar2.f47743a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f47743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f47744b;

        e(int i10) {
            this.f47743a = null;
            this.f47744b = i10;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.f47744b == 0;
        }

        @SuppressLint({"WrongConstant"})
        e(Typeface typeface) {
            this.f47743a = typeface;
            this.f47744b = 0;
        }
    }
}
