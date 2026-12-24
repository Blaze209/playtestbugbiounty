package p358x3;

import D3.g;
import J3.c;
import K3.d;
import K3.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import ze.InterfaceC3375g;
import ze.L;
import ze.w;

/* JADX INFO: renamed from: x3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class C3305u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, W<C3296k>> f49472a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<X> f49473b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f49474c = {80, 75, 3, 4};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f49475d = {31, -117, 8};

    public static W<C3296k> A(Context context, String str) {
        return B(context, str, "url_" + str);
    }

    public static W<C3296k> B(final Context context, final String str, final String str2) {
        return j(str2, new Callable() { // from class: x3.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3305u.Q(context, str, str2);
            }
        }, null);
    }

    public static W<C3296k> C(final Context context, final ZipInputStream zipInputStream, final String str) {
        return j(str, new Callable() { // from class: x3.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3305u.E(context, zipInputStream, str);
            }
        }, new Runnable() { // from class: x3.q
            @Override // java.lang.Runnable
            public final void run() {
                j.c(zipInputStream);
            }
        });
    }

    public static W<C3296k> D(ZipInputStream zipInputStream, String str) {
        return C(null, zipInputStream, str);
    }

    public static U<C3296k> E(Context context, ZipInputStream zipInputStream, String str) {
        return F(context, zipInputStream, str, true);
    }

    public static U<C3296k> F(Context context, ZipInputStream zipInputStream, String str, boolean z10) {
        try {
            return G(context, zipInputStream, str);
        } finally {
            if (z10) {
                j.c(zipInputStream);
            }
        }
    }

    private static U<C3296k> G(Context context, ZipInputStream zipInputStream, String str) {
        C3296k c3296kA;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c3296kA = null;
        } else {
            try {
                c3296kA = g.b().a(str);
            } catch (IOException e10) {
                return new U<>((Throwable) e10);
            }
        }
        if (c3296kA != null) {
            return new U<>(c3296kA);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C3296k c3296kB = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                c3296kB = u(c.i0(w.d(w.l(zipInputStream))), null, false).b();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new U<>((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i10 = zipInputStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i10);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    d.d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    d.c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c3296kB == null) {
            return new U<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            O oK = k(c3296kB, (String) entry.getKey());
            if (oK != null) {
                oK.g(j.m((Bitmap) entry.getValue(), oK.f(), oK.d()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z10 = false;
            for (D3.c cVar : c3296kB.g().values()) {
                if (cVar.a().equals(entry2.getKey())) {
                    cVar.e((Typeface) entry2.getValue());
                    z10 = true;
                }
            }
            if (!z10) {
                d.c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator<Map.Entry<String, O>> it = c3296kB.j().entrySet().iterator();
            while (it.hasNext()) {
                O value = it.next().getValue();
                if (value == null) {
                    return null;
                }
                String strC = value.c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strC.startsWith("data:") && strC.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strC.substring(strC.indexOf(44) + 1), 0);
                        value.g(j.m(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), value.f(), value.d()));
                    } catch (IllegalArgumentException e11) {
                        d.d("data URL did not have correct base64 format.", e11);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            g.b().c(str, c3296kB);
        }
        return new U<>(c3296kB);
    }

    private static Boolean H(InterfaceC3375g interfaceC3375g) {
        return T(interfaceC3375g, f49475d);
    }

    private static boolean I(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Boolean J(InterfaceC3375g interfaceC3375g) {
        return T(interfaceC3375g, f49474c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K(String str, AtomicBoolean atomicBoolean, C3296k c3296k) {
        Map<String, W<C3296k>> map = f49472a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            U(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map<String, W<C3296k>> map = f49472a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            U(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ U P(WeakReference weakReference, Context context, int i10, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return z(context, i10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ U Q(Context context, String str, String str2) {
        U<C3296k> uC = C3290e.k(context).c(context, str, str2);
        if (str2 != null && uC.b() != null) {
            g.b().c(str2, uC.b());
        }
        return uC;
    }

    private static Boolean T(InterfaceC3375g interfaceC3375g, byte[] bArr) {
        try {
            InterfaceC3375g interfaceC3375gPeek = interfaceC3375g.peek();
            for (byte b10 : bArr) {
                if (interfaceC3375gPeek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            interfaceC3375gPeek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            d.b("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    private static void U(boolean z10) {
        ArrayList arrayList = new ArrayList(f49473b);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((X) arrayList.get(i10)).a(z10);
        }
    }

    private static String V(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(I(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    private static W<C3296k> j(final String str, Callable<U<C3296k>> callable, Runnable runnable) {
        C3296k c3296kA = str == null ? null : g.b().a(str);
        W<C3296k> w10 = c3296kA != null ? new W<>(c3296kA) : null;
        if (str != null) {
            Map<String, W<C3296k>> map = f49472a;
            if (map.containsKey(str)) {
                w10 = map.get(str);
            }
        }
        if (w10 != null) {
            if (runnable != null) {
                runnable.run();
            }
            return w10;
        }
        W<C3296k> w11 = new W<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            w11.d(new P() { // from class: x3.r
                @Override // p358x3.P
                public final void onResult(Object obj) {
                    C3305u.K(str, atomicBoolean, (C3296k) obj);
                }
            });
            w11.c(new P() { // from class: x3.s
                @Override // p358x3.P
                public final void onResult(Object obj) {
                    C3305u.L(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, W<C3296k>> map2 = f49472a;
                map2.put(str, w11);
                if (map2.size() == 1) {
                    U(false);
                }
            }
        }
        return w11;
    }

    private static O k(C3296k c3296k, String str) {
        for (O o10 : c3296k.j().values()) {
            if (o10.c().equals(str)) {
                return o10;
            }
        }
        return null;
    }

    public static W<C3296k> l(Context context, String str) {
        return m(context, str, "asset_" + str);
    }

    public static W<C3296k> m(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return j(str2, new Callable() { // from class: x3.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3305u.o(applicationContext, str, str2);
            }
        }, null);
    }

    public static U<C3296k> n(Context context, String str) {
        return o(context, str, "asset_" + str);
    }

    public static U<C3296k> o(Context context, String str, String str2) {
        C3296k c3296kA = str2 == null ? null : g.b().a(str2);
        if (c3296kA != null) {
            return new U<>(c3296kA);
        }
        try {
            InterfaceC3375g interfaceC3375gD = w.d(w.l(context.getAssets().open(str)));
            if (J(interfaceC3375gD).booleanValue()) {
                return E(context, new ZipInputStream(interfaceC3375gD.H1()), str2);
            }
            return H(interfaceC3375gD).booleanValue() ? q(new GZIPInputStream(interfaceC3375gD.H1()), str2) : s(c.i0(interfaceC3375gD), str2);
        } catch (IOException e10) {
            return new U<>((Throwable) e10);
        }
    }

    public static W<C3296k> p(final InputStream inputStream, final String str) {
        return j(str, new Callable() { // from class: x3.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3305u.q(inputStream, str);
            }
        }, new Runnable() { // from class: x3.n
            @Override // java.lang.Runnable
            public final void run() {
                j.c(inputStream);
            }
        });
    }

    public static U<C3296k> q(InputStream inputStream, String str) {
        return r(inputStream, str, true);
    }

    public static U<C3296k> r(InputStream inputStream, String str, boolean z10) {
        return v(w.l(inputStream), str, z10);
    }

    public static U<C3296k> s(c cVar, String str) {
        return t(cVar, str, true);
    }

    public static U<C3296k> t(c cVar, String str, boolean z10) {
        return u(cVar, str, z10);
    }

    private static U<C3296k> u(c cVar, String str, boolean z10) {
        try {
            C3296k c3296kA = str == null ? null : g.b().a(str);
            if (c3296kA != null) {
                return new U<>(c3296kA);
            }
            C3296k c3296kA2 = I3.w.a(cVar);
            if (str != null) {
                g.b().c(str, c3296kA2);
            }
            return new U<>(c3296kA2);
        } catch (Exception e10) {
            return new U<>((Throwable) e10);
        } finally {
            if (z10) {
                j.c(cVar);
            }
        }
    }

    public static U<C3296k> v(L l10, String str, boolean z10) {
        return u(c.i0(w.d(l10)), str, z10);
    }

    public static W<C3296k> w(Context context, int i10) {
        return x(context, i10, V(context, i10));
    }

    public static W<C3296k> x(Context context, final int i10, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return j(str, new Callable() { // from class: x3.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3305u.P(weakReference, applicationContext, i10, str);
            }
        }, null);
    }

    public static U<C3296k> y(Context context, int i10) {
        return z(context, i10, V(context, i10));
    }

    public static U<C3296k> z(Context context, int i10, String str) {
        C3296k c3296kA = str == null ? null : g.b().a(str);
        if (c3296kA != null) {
            return new U<>(c3296kA);
        }
        try {
            InterfaceC3375g interfaceC3375gD = w.d(w.l(context.getResources().openRawResource(i10)));
            if (J(interfaceC3375gD).booleanValue()) {
                return E(context, new ZipInputStream(interfaceC3375gD.H1()), str);
            }
            if (!H(interfaceC3375gD).booleanValue()) {
                return s(c.i0(interfaceC3375gD), str);
            }
            try {
                return q(new GZIPInputStream(interfaceC3375gD.H1()), str);
            } catch (IOException e10) {
                return new U<>((Throwable) e10);
            }
        } catch (Resources.NotFoundException e11) {
            return new U<>((Throwable) e11);
        }
    }
}
