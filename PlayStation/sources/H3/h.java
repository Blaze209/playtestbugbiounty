package H3;

import android.content.Context;
import android.util.Pair;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import p358x3.C3296k;
import p358x3.C3305u;
import p358x3.U;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f3501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f3502b;

    /* JADX INFO: compiled from: NetworkFetcher.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3503a;

        static {
            int[] iArr = new int[c.values().length];
            f3503a = iArr;
            try {
                iArr[c.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3503a[c.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public h(g gVar, f fVar) {
        this.f3501a = gVar;
        this.f3502b = fVar;
    }

    private C3296k a(Context context, String str, String str2) {
        g gVar;
        Pair<c, InputStream> pairA;
        U<C3296k> uE;
        if (str2 == null || (gVar = this.f3501a) == null || (pairA = gVar.a(str)) == null) {
            return null;
        }
        c cVar = (c) pairA.first;
        InputStream inputStream = (InputStream) pairA.second;
        int i10 = a.f3503a[cVar.ordinal()];
        if (i10 == 1) {
            uE = C3305u.E(context, new ZipInputStream(inputStream), str2);
        } else if (i10 != 2) {
            uE = C3305u.q(inputStream, str2);
        } else {
            try {
                uE = C3305u.q(new GZIPInputStream(inputStream), str2);
            } catch (IOException e10) {
                uE = new U<>(e10);
            }
        }
        if (uE.b() != null) {
            return uE.b();
        }
        return null;
    }

    private U<C3296k> b(Context context, String str, String str2) {
        K3.d.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                d dVarA = this.f3502b.a(str);
                if (!dVarA.h1()) {
                    U<C3296k> u10 = new U<>(new IllegalArgumentException(dVarA.C0()));
                    try {
                        dVarA.close();
                    } catch (IOException e10) {
                        K3.d.d("LottieFetchResult close failed ", e10);
                    }
                    return u10;
                }
                U<C3296k> uE = e(context, str, dVarA.J0(), dVarA.z0(), str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Completed fetch from network. Success: ");
                sb2.append(uE.b() != null);
                K3.d.a(sb2.toString());
                try {
                    dVarA.close();
                } catch (IOException e11) {
                    K3.d.d("LottieFetchResult close failed ", e11);
                }
                return uE;
            } catch (Exception e12) {
                U<C3296k> u11 = new U<>(e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        K3.d.d("LottieFetchResult close failed ", e13);
                    }
                }
                return u11;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e14) {
                    K3.d.d("LottieFetchResult close failed ", e14);
                }
            }
            throw th;
        }
    }

    private U<C3296k> d(String str, InputStream inputStream, String str2) {
        g gVar;
        return (str2 == null || (gVar = this.f3501a) == null) ? C3305u.q(new GZIPInputStream(inputStream), null) : C3305u.q(new GZIPInputStream(new FileInputStream(gVar.g(str, inputStream, c.GZIP))), str);
    }

    private U<C3296k> e(Context context, String str, InputStream inputStream, String str2, String str3) {
        U<C3296k> uG;
        c cVar;
        g gVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            K3.d.a("Handling zip response.");
            c cVar2 = c.ZIP;
            uG = g(context, str, inputStream, str3);
            cVar = cVar2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            K3.d.a("Handling gzip response.");
            cVar = c.GZIP;
            uG = d(str, inputStream, str3);
        } else {
            K3.d.a("Received json response.");
            cVar = c.JSON;
            uG = f(str, inputStream, str3);
        }
        if (str3 != null && uG.b() != null && (gVar = this.f3501a) != null) {
            gVar.f(str, cVar);
        }
        return uG;
    }

    private U<C3296k> f(String str, InputStream inputStream, String str2) {
        g gVar;
        return (str2 == null || (gVar = this.f3501a) == null) ? C3305u.q(inputStream, null) : C3305u.q(new FileInputStream(gVar.g(str, inputStream, c.JSON).getAbsolutePath()), str);
    }

    private U<C3296k> g(Context context, String str, InputStream inputStream, String str2) {
        g gVar;
        return (str2 == null || (gVar = this.f3501a) == null) ? C3305u.E(context, new ZipInputStream(inputStream), null) : C3305u.E(context, new ZipInputStream(new FileInputStream(gVar.g(str, inputStream, c.ZIP))), str);
    }

    public U<C3296k> c(Context context, String str, String str2) {
        C3296k c3296kA = a(context, str, str2);
        if (c3296kA != null) {
            return new U<>(c3296kA);
        }
        K3.d.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }
}
