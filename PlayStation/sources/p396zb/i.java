package p396zb;

import Db.b;
import Jb.h;
import Kb.a;
import Kb.d;
import Kb.f;
import Kb.g;
import Lb.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* JADX INFO: compiled from: ResponseFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UseSparseArrays"})
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<Integer, h.a<? extends h>> f50769a;

    static {
        HashMap<Integer, h.a<? extends h>> map = new HashMap<>();
        f50769a = map;
        map.put(1, e.f50765b);
        map.put(2, g.f50767b);
        map.put(3, c.f50763b);
        map.put(4, d.f50764b);
        map.put(100, f.f50766b);
    }

    public static b a(String str, HashMap<String, ArrayList<Object>> map) {
        b bVar = new b();
        bVar.c(0);
        bVar.f(str);
        if (map != null) {
            bVar.g(map);
        }
        return bVar;
    }

    public static c b(h hVar, c cVar, HashMap<String, ArrayList<Object>> map) {
        c cVar2 = new c();
        cVar2.c(0);
        cVar2.f(hVar);
        cVar2.o(cVar.f5643b);
        cVar2.k(cVar.f5642a);
        if (map != null) {
            cVar2.j(map);
        }
        return cVar2;
    }

    public static d c(String str, String str2, String str3, String str4) {
        d dVar = new d();
        dVar.c(0);
        dVar.f(str);
        dVar.i(str2);
        dVar.k(str3);
        dVar.g(str4);
        return dVar;
    }

    public static e d(String str) {
        e eVar = new e();
        eVar.c(0);
        eVar.f(str);
        return eVar;
    }

    public static f e(Context context, int i10) {
        f fVar = new f();
        n(context, fVar, i10);
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0015  */
    private static f f(Context context, int i10, IOException iOException) {
        int i11;
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2;
        } else if (iOException instanceof ConnectException) {
            i11 = 4;
        } else if (iOException instanceof NoRouteToHostException) {
            i11 = 5;
        } else if (iOException instanceof UnknownHostException) {
            i11 = 4;
        } else {
            i11 = 255;
        }
        return e(context, b.c(i10, i11));
    }

    private static f g(Context context, int i10, SSLException sSLException) {
        int i11;
        if (sSLException instanceof SSLProtocolException) {
            i11 = 36;
        } else if (sSLException instanceof SSLPeerUnverifiedException) {
            i11 = 35;
        } else if (sSLException instanceof SSLKeyException) {
            i11 = 34;
        } else {
            i11 = sSLException instanceof SSLHandshakeException ? 33 : 32;
        }
        return e(context, b.c(i10, i11));
    }

    private static f h(Context context, a aVar) {
        Throwable cause = aVar.getCause();
        f fVarJ = cause instanceof f ? j(context, (f) cause) : new f();
        n(context, fVarJ, b.c(-2146238464, aVar.a()));
        return fVarJ;
    }

    private static f i(Context context, d dVar) {
        return e(context, dVar.b());
    }

    private static f j(Context context, f fVar) {
        f fVar2 = new f();
        if (fVar instanceof Kb.i) {
            Kb.i iVar = (Kb.i) fVar;
            int iC = b.c(-2147287040, iVar.c());
            fVar2.f(Integer.valueOf(iVar.c()));
            fVar2.n(iVar.b());
            fVar2.p(iVar.d());
            fVar2.j(Integer.valueOf(iVar.e()));
            fVar2.g(iVar.a());
            n(context, fVar2, iC);
            return fVar2;
        }
        if (!(fVar instanceof Kb.h)) {
            if (fVar instanceof g) {
                Throwable cause = ((g) fVar).getCause();
                if (cause instanceof SSLException) {
                    return g(context, -2147418112, (SSLException) cause);
                }
                if (cause instanceof IOException) {
                    return f(context, -2147418112, (IOException) cause);
                }
            }
            return e(context, -1895825153);
        }
        Kb.h hVar = (Kb.h) fVar;
        int iC2 = b.c(-2147352576, hVar.d());
        fVar2.j(Integer.valueOf(hVar.e()));
        fVar2.n(hVar.b());
        fVar2.p(hVar.c());
        fVar2.g(hVar.a());
        n(context, fVar2, iC2);
        return fVar2;
    }

    public static f k(Context context, Throwable th) {
        if (th instanceof a) {
            return h(context, (a) th);
        }
        if (th instanceof f) {
            return j(context, (f) th);
        }
        return th instanceof d ? i(context, (d) th) : e(context, -1895825153);
    }

    public static g l(Bundle bundle, String str, Uri uri, Uri uri2) {
        g gVar = new g();
        gVar.j(str);
        gVar.i(uri);
        gVar.f(uri2);
        gVar.g(bundle.getString("androidPackageName"));
        gVar.h(p321ub.a.d(bundle));
        return gVar;
    }

    public static k m(String str, String str2) {
        k kVar = new k();
        kVar.c(0);
        kVar.g(str);
        kVar.f(str2);
        return kVar;
    }

    private static void n(Context context, f fVar, int i10) {
        fVar.c(i10);
        Db.c cVarF = Db.c.f(i10);
        fVar.i(cVarF.c());
        fVar.l(cVarF.d());
        if (context != null) {
            try {
                fVar.h(Ob.d.c(context));
            } catch (Exception unused) {
            }
        }
    }
}
