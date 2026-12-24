package p291sb;

import Db.b;
import Kb.a;
import Kb.d;
import Kb.f;
import Kb.g;
import Kb.h;
import Kb.i;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* JADX INFO: compiled from: ResultBundleUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public static Bundle a(int i10, IOException iOException) {
        int i11;
        Bundle bundle = new Bundle();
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
        bundle.putInt("9qz", b.c(i10, i11));
        return bundle;
    }

    public static Bundle b(int i10, Exception exc) {
        Bundle bundle = new Bundle();
        bundle.putInt("9qz", b.c(i10, 255));
        return bundle;
    }

    public static Bundle c(int i10, SSLException sSLException) {
        int i11;
        Bundle bundle = new Bundle();
        if (sSLException instanceof SSLProtocolException) {
            i11 = 36;
        } else if (sSLException instanceof SSLPeerUnverifiedException) {
            i11 = 35;
        } else if (sSLException instanceof SSLKeyException) {
            i11 = 34;
        } else {
            i11 = sSLException instanceof SSLHandshakeException ? 33 : 32;
        }
        bundle.putInt("9qz", b.c(i10, i11));
        return bundle;
    }

    private static Bundle d(a aVar) {
        Throwable cause = aVar.getCause();
        Bundle bundleF = cause instanceof f ? f((f) cause) : new Bundle();
        bundleF.putInt("9qz", b.c(-2146238464, aVar.a()));
        return bundleF;
    }

    private static Bundle e(d dVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("9qz", dVar.b());
        if (dVar.a() != null) {
            bundle.putString("mzX", dVar.a());
        }
        return bundle;
    }

    private static Bundle f(f fVar) {
        if (fVar instanceof i) {
            i iVar = (i) fVar;
            int iC = b.c(-2147287040, iVar.c());
            Bundle bundle = new Bundle();
            bundle.putInt("Lqz", iVar.c());
            bundle.putString("RhP", iVar.b());
            bundle.putString("pob", iVar.d());
            bundle.putInt("ndb", iVar.e());
            bundle.putInt("9qz", iC);
            return bundle;
        }
        if (!(fVar instanceof h)) {
            if (!(fVar instanceof g)) {
                return b(-2147418112, fVar);
            }
            Throwable cause = ((g) fVar).getCause();
            if (cause instanceof SSLException) {
                return c(-2147418112, (SSLException) cause);
            }
            return cause instanceof IOException ? a(-2147418112, (IOException) cause) : b(-2147418112, fVar);
        }
        h hVar = (h) fVar;
        int iC2 = b.c(-2147352576, hVar.d());
        Bundle bundle2 = new Bundle();
        bundle2.putInt("ndb", hVar.e());
        bundle2.putInt("9qz", iC2);
        if (!TextUtils.isEmpty(hVar.b())) {
            bundle2.putString("RhP", hVar.b());
        }
        if (TextUtils.isEmpty(hVar.c())) {
            return bundle2;
        }
        bundle2.putString("pob", hVar.c());
        return bundle2;
    }

    public static Bundle g(Bundle bundle) {
        if (!bundle.getBoolean("booleanResult")) {
            return j(bundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("booleanResult", true);
        bundle2.putString("authAccount", bundle.getString("authAccount"));
        bundle2.putString("authtoken", bundle.getString("authtoken"));
        bundle2.putString("pl1", bundle.getString("pl1"));
        if (bundle.containsKey("SRQ")) {
            bundle2.putLong("SRQ", bundle.getLong("SRQ"));
        }
        if (bundle.containsKey("V4e")) {
            bundle2.putString("V4e", bundle.getString("V4e"));
        }
        if (bundle.containsKey("dfg")) {
            bundle2.putString("dfg", bundle.getString("dfg"));
        }
        if (bundle.containsKey("XA2")) {
            bundle2.putBundle("XA2", bundle.getBundle("XA2"));
        }
        return bundle2;
    }

    public static Bundle h(Exception exc) throws Exception {
        Bundle bundleE;
        if (exc instanceof a) {
            bundleE = d((a) exc);
        } else if (exc instanceof f) {
            bundleE = f((f) exc);
        } else if (exc instanceof GeneralSecurityException) {
            bundleE = i((GeneralSecurityException) exc);
        } else {
            if (!(exc instanceof d)) {
                throw exc;
            }
            bundleE = e((d) exc);
        }
        bundleE.putBoolean("booleanResult", false);
        return bundleE;
    }

    public static Bundle i(GeneralSecurityException generalSecurityException) {
        Bundle bundle = new Bundle();
        bundle.putInt("9qz", b.c(-2146566144, generalSecurityException instanceof NoSuchAlgorithmException ? -2146566143 : -2146565889));
        return bundle;
    }

    private static Bundle j(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("booleanResult", bundle.getBoolean("booleanResult"));
        if (bundle.containsKey("errorCode")) {
            bundle2.putInt("errorCode", bundle.getInt("errorCode"));
        }
        if (bundle.containsKey("errorMessage")) {
            bundle2.putString("errorMessage", bundle.getString("errorMessage"));
        }
        if (bundle.containsKey("intent")) {
            bundle2.putParcelable("intent", bundle.getParcelable("intent"));
        }
        if (bundle.containsKey("9qz")) {
            bundle2.putInt("9qz", bundle.getInt("9qz"));
        }
        if (bundle.containsKey("RhP")) {
            bundle2.putString("RhP", bundle.getString("RhP"));
        }
        if (bundle.containsKey("pob")) {
            bundle2.putString("pob", bundle.getString("pob"));
        }
        if (bundle.containsKey("Lqz")) {
            bundle2.putInt("Lqz", bundle.getInt("Lqz"));
        }
        if (bundle.containsKey("ndb")) {
            bundle2.putInt("ndb", bundle.getInt("ndb"));
        }
        if (bundle.containsKey("mzX")) {
            bundle2.putString("mzX", bundle.getString("mzX"));
        }
        return bundle2;
    }
}
