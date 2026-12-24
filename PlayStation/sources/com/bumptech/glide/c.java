package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p056d4.s;
import p056d4.t;
import p056d4.v;
import p056d4.x;
import p104g4.B;
import p104g4.C2334a;
import p104g4.C2335b;
import p104g4.C2336c;
import p104g4.D;
import p104g4.n;
import p104g4.q;
import p104g4.u;
import p104g4.w;
import p104g4.y;
import p104g4.z;
import p194m4.p;

/* JADX INFO: compiled from: Glide.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static volatile c f23244E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static volatile boolean f23245F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p194m4.d f23246A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final a f23248C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Z3.k f23250q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p007a4.d f23251u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p024b4.h f23252v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final e f23253w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final j f23254x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p007a4.b f23255y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p f23256z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final List<l> f23247B = new ArrayList();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private g f23249D = g.NORMAL;

    /* JADX INFO: compiled from: Glide.java */
    public interface a {
        com.bumptech.glide.request.h b();
    }

    c(Context context, Z3.k kVar, p024b4.h hVar, p007a4.d dVar, p007a4.b bVar, p pVar, p194m4.d dVar2, int i10, a aVar, Map<Class<?>, m<?, ?>> map, List<com.bumptech.glide.request.g<Object>> list, f fVar) {
        X3.k gVar;
        X3.k zVar;
        j jVar;
        this.f23250q = kVar;
        this.f23251u = dVar;
        this.f23255y = bVar;
        this.f23252v = hVar;
        this.f23256z = pVar;
        this.f23246A = dVar2;
        this.f23248C = aVar;
        Resources resources = context.getResources();
        j jVar2 = new j();
        this.f23254x = jVar2;
        jVar2.q(new p104g4.l());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 27) {
            jVar2.q(new q());
        }
        List<ImageHeaderParser> listG = jVar2.g();
        p164k4.a aVar2 = new p164k4.a(context, listG, dVar, bVar);
        X3.k<ParcelFileDescriptor, Bitmap> kVarH = D.h(dVar);
        n nVar = new n(jVar2.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (!fVar.a(d.b.class) || i11 < 28) {
            gVar = new p104g4.g(nVar);
            zVar = new z(nVar, bVar);
        } else {
            zVar = new u();
            gVar = new p104g4.h();
        }
        p134i4.e eVar = new p134i4.e(context);
        s.c cVar = new s.c(resources);
        s.d dVar3 = new s.d(resources);
        s.b bVar2 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        C2336c c2336c = new C2336c(bVar);
        p179l4.a aVar4 = new p179l4.a();
        p179l4.d dVar4 = new p179l4.d();
        ContentResolver contentResolver = context.getContentResolver();
        jVar2.a(ByteBuffer.class, new p056d4.c()).a(InputStream.class, new t(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, gVar).e("Bitmap", InputStream.class, Bitmap.class, zVar);
        if (ParcelFileDescriptorRewinder.c()) {
            jVar2.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new w(nVar));
        }
        jVar2.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, kVarH).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, D.c(dVar)).d(Bitmap.class, Bitmap.class, v.a.c()).e("Bitmap", Bitmap.class, Bitmap.class, new B()).b(Bitmap.class, c2336c).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C2334a(resources, gVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C2334a(resources, zVar)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C2334a(resources, kVarH)).b(BitmapDrawable.class, new C2335b(dVar, c2336c)).e("Gif", InputStream.class, p164k4.c.class, new p164k4.j(listG, aVar2, bVar)).e("Gif", ByteBuffer.class, p164k4.c.class, aVar2).b(p164k4.c.class, new p164k4.d()).d(V3.a.class, V3.a.class, v.a.c()).e("Bitmap", V3.a.class, Bitmap.class, new p164k4.h(dVar)).c(Uri.class, Drawable.class, eVar).c(Uri.class, Bitmap.class, new y(eVar, dVar)).r(new p119h4.a.C0411a()).d(File.class, ByteBuffer.class, new d4.d.b()).d(File.class, InputStream.class, new d4.f.e()).c(File.class, File.class, new p149j4.a()).d(File.class, ParcelFileDescriptor.class, new d4.f.b()).d(File.class, File.class, v.a.c()).r(new com.bumptech.glide.load.data.k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            jVar = jVar2;
            jVar.r(new ParcelFileDescriptorRewinder.a());
        } else {
            jVar = jVar2;
        }
        Class cls = Integer.TYPE;
        jVar.d(cls, InputStream.class, cVar).d(cls, ParcelFileDescriptor.class, bVar2).d(Integer.class, InputStream.class, cVar).d(Integer.class, ParcelFileDescriptor.class, bVar2).d(Integer.class, Uri.class, dVar3).d(cls, AssetFileDescriptor.class, aVar3).d(Integer.class, AssetFileDescriptor.class, aVar3).d(cls, Uri.class, dVar3).d(String.class, InputStream.class, new d4.e.c()).d(Uri.class, InputStream.class, new d4.e.c()).d(String.class, InputStream.class, new d4.u.c()).d(String.class, ParcelFileDescriptor.class, new d4.u.b()).d(String.class, AssetFileDescriptor.class, new d4.u.a()).d(Uri.class, InputStream.class, new d4.a.c(context.getAssets())).d(Uri.class, ParcelFileDescriptor.class, new d4.a.b(context.getAssets())).d(Uri.class, InputStream.class, new e4.b.a(context)).d(Uri.class, InputStream.class, new e4.c.a(context));
        if (i11 >= 29) {
            jVar.d(Uri.class, InputStream.class, new e4.d.c(context));
            jVar.d(Uri.class, ParcelFileDescriptor.class, new e4.d.b(context));
        }
        jVar.d(Uri.class, InputStream.class, new d4.w.d(contentResolver)).d(Uri.class, ParcelFileDescriptor.class, new d4.w.b(contentResolver)).d(Uri.class, AssetFileDescriptor.class, new d4.w.a(contentResolver)).d(Uri.class, InputStream.class, new x.a()).d(URL.class, InputStream.class, new e4.g.a()).d(Uri.class, File.class, new d4.k.a(context)).d(p056d4.g.class, InputStream.class, new p072e4.a.C0388a()).d(byte[].class, ByteBuffer.class, new d4.b.a()).d(byte[].class, InputStream.class, new d4.b.d()).d(Uri.class, Uri.class, v.a.c()).d(Drawable.class, Drawable.class, v.a.c()).c(Drawable.class, Drawable.class, new p134i4.f()).s(Bitmap.class, BitmapDrawable.class, new p179l4.b(resources)).s(Bitmap.class, byte[].class, aVar4).s(Drawable.class, byte[].class, new p179l4.c(dVar, aVar4, dVar4)).s(p164k4.c.class, byte[].class, dVar4);
        X3.k<ByteBuffer, Bitmap> kVarD = D.d(dVar);
        jVar.c(ByteBuffer.class, Bitmap.class, kVarD);
        jVar.c(ByteBuffer.class, BitmapDrawable.class, new C2334a(resources, kVarD));
        this.f23253w = new e(context, bVar, jVar, new p239p4.g(), aVar, map, list, kVar, fVar, i10);
    }

    public static l A(Activity activity) {
        return p(activity).i(activity);
    }

    @Deprecated
    public static l B(Fragment fragment) {
        return p(fragment.getActivity()).j(fragment);
    }

    public static l C(Context context) {
        return p(context).k(context);
    }

    public static l D(View view) {
        return p(view.getContext()).l(view);
    }

    public static l E(androidx.fragment.app.i iVar) {
        return p(iVar.F()).m(iVar);
    }

    public static l F(androidx.fragment.app.j jVar) {
        return p(jVar).n(jVar);
    }

    private static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f23245F) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        f23245F = true;
        s(context, generatedAppGlideModule);
        f23245F = false;
    }

    public static void d() {
        p104g4.s.b().j();
    }

    public static c e(Context context) {
        if (f23244E == null) {
            GeneratedAppGlideModule generatedAppGlideModuleF = f(context.getApplicationContext());
            synchronized (c.class) {
                try {
                    if (f23244E == null) {
                        a(context, generatedAppGlideModuleF);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f23244E;
    }

    private static GeneratedAppGlideModule f(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e10) {
            x(e10);
            return null;
        } catch (InstantiationException e11) {
            x(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            x(e12);
            return null;
        } catch (InvocationTargetException e13) {
            x(e13);
            return null;
        }
    }

    public static File l(Context context) {
        return m(context, "image_manager_disk_cache");
    }

    public static File m(Context context, String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            if (Log.isLoggable("Glide", 6)) {
                Log.e("Glide", "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    private static p p(Context context) {
        p284s4.j.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return e(context).o();
    }

    public static void q(Context context, d dVar) {
        GeneratedAppGlideModule generatedAppGlideModuleF = f(context);
        synchronized (c.class) {
            try {
                if (f23244E != null) {
                    w();
                }
                t(context, dVar, generatedAppGlideModuleF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public static synchronized void r(c cVar) {
        try {
            if (f23244E != null) {
                w();
            }
            f23244E = cVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void s(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        t(context, new d(), generatedAppGlideModule);
    }

    private static void t(Context context, d dVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<p209n4.b> listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.isManifestParsingEnabled()) {
            listEmptyList = new p209n4.d(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.a().isEmpty()) {
            Set<Class<?>> setA = generatedAppGlideModule.a();
            Iterator<p209n4.b> it = listEmptyList.iterator();
            while (it.hasNext()) {
                p209n4.b next = it.next();
                if (setA.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<p209n4.b> it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.b() : null);
        Iterator<p209n4.b> it3 = listEmptyList.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.applyOptions(applicationContext, dVar);
        }
        c cVarA = dVar.a(applicationContext);
        for (p209n4.b bVar : listEmptyList) {
            try {
                bVar.b(applicationContext, cVarA, cVarA.f23254x);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar.getClass().getName(), e10);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.registerComponents(applicationContext, cVarA, cVarA.f23254x);
        }
        applicationContext.registerComponentCallbacks(cVarA);
        f23244E = cVarA;
    }

    public static void w() {
        synchronized (c.class) {
            try {
                if (f23244E != null) {
                    f23244E.j().getApplicationContext().unregisterComponentCallbacks(f23244E);
                    f23244E.f23250q.m();
                }
                f23244E = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void x(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public void b() {
        p284s4.k.a();
        this.f23250q.e();
    }

    public void c() {
        p284s4.k.b();
        this.f23252v.b();
        this.f23251u.b();
        this.f23255y.b();
    }

    public p007a4.b g() {
        return this.f23255y;
    }

    public p007a4.d h() {
        return this.f23251u;
    }

    p194m4.d i() {
        return this.f23246A;
    }

    public Context j() {
        return this.f23253w.getBaseContext();
    }

    e k() {
        return this.f23253w;
    }

    public j n() {
        return this.f23254x;
    }

    public p o() {
        return this.f23256z;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        y(i10);
    }

    void u(l lVar) {
        synchronized (this.f23247B) {
            try {
                if (this.f23247B.contains(lVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f23247B.add(lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean v(p239p4.j<?> jVar) {
        synchronized (this.f23247B) {
            try {
                Iterator<l> it = this.f23247B.iterator();
                while (it.hasNext()) {
                    if (it.next().untrack(jVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void y(int i10) {
        p284s4.k.b();
        synchronized (this.f23247B) {
            try {
                Iterator<l> it = this.f23247B.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f23252v.a(i10);
        this.f23251u.a(i10);
        this.f23255y.a(i10);
    }

    void z(l lVar) {
        synchronized (this.f23247B) {
            try {
                if (!this.f23247B.contains(lVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f23247B.remove(lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
