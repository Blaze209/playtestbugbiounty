package p291sb;

import Ob.e;
import Ob.r;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Bundle;
import java.security.NoSuchAlgorithmException;
import java.util.Set;
import p079eb.i;
import p079eb.k;
import p079eb.n;
import p126hb.b;

/* JADX INFO: compiled from: SsoServiceInstallationStatusUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: compiled from: SsoServiceInstallationStatusUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f46234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f46235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f46236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public n f46237e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f46238f;
    }

    private static n a(a aVar) {
        if (aVar == null) {
            return n.NOT_INSTALLED;
        }
        int i10 = aVar.f46234b;
        if (i10 == 2) {
            return aVar.f46236d ? n.INSTALLED_AVAILABLE : n.INSTALLED_DISABLED;
        }
        if (i10 == 0) {
            return n.NOT_INSTALLED;
        }
        return i10 < 2 ? n.INSTALLED_UNSUPPORTED_OLD_VERSION : n.INSTALLED_UNSUPPORTED_NEW_VERSION;
    }

    public static a b(Context context) {
        k kVarC = b.c();
        return c(context, kVarC.c(), kVarC.g());
    }

    public static a c(Context context, String str, Set<String> set) {
        ApplicationInfo applicationInfoE;
        if (e.a(context) || (applicationInfoE = e(context, str, set)) == null) {
            return null;
        }
        a aVar = new a();
        aVar.f46235c = applicationInfoE.packageName;
        aVar.f46236d = applicationInfoE.enabled;
        Bundle bundle = applicationInfoE.metaData;
        if (bundle == null) {
            aVar.f46233a = -1;
            aVar.f46234b = -1;
        } else {
            aVar.f46233a = bundle.getInt("com.sony.snei.np.android.sso.service.version.capability", -1);
            aVar.f46234b = applicationInfoE.metaData.getInt("com.sony.snei.np.android.sso.service.version.protocol", -1);
        }
        aVar.f46237e = a(aVar);
        aVar.f46238f = d(aVar.f46233a);
        return aVar;
    }

    private static boolean d(int i10) {
        return i10 >= 3;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private static ApplicationInfo e(Context context, String str, Set<String> set) throws i {
        Signature signature;
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT < 28) {
                Signature[] signatureArr = packageManager.getPackageInfo(str, 64).signatures;
                if (signatureArr == null || signatureArr.length != 1) {
                    throw new i("Unknown APK signature", i.a.CompromisedAPK);
                }
                signature = signatureArr[0];
            } else {
                SigningInfo signingInfo = packageManager.getPackageInfo(str, 134217728).signingInfo;
                if (signingInfo == null) {
                    throw new i("Unknown APK signature", i.a.CompromisedAPK);
                }
                Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                if (signingCertificateHistory == null || signingCertificateHistory.length != 1) {
                    throw new i("Unknown APK signature", i.a.CompromisedAPK);
                }
                signature = signingCertificateHistory[0];
            }
            String strA = r.a(signature);
            if (set.contains(strA)) {
                return applicationInfo;
            }
            throw new i("Untrusted APK signature fingerprint:" + strA, i.a.CompromisedAPK);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        } catch (NoSuchAlgorithmException e10) {
            throw new i(e10, i.a.Unknown);
        }
    }
}
