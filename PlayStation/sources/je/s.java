package je;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import android.net.Uri;
import app.notifee.core.Logger;
import com.google.common.util.concurrent.x;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Map<String, Integer> f37759a;

    public class a extends com.facebook.imagepipeline.datasource.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f37760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f37761b;

        public a(x xVar, String str) {
            this.f37760a = xVar;
            this.f37761b = str;
        }

        @Override // com.facebook.datasource.b
        public void onFailureImpl(com.facebook.datasource.c<P4.a<O5.e>> cVar) {
            Logger.e("ResourceUtils", "Failed to load an image: " + this.f37761b, cVar.c());
            this.f37760a.E(null);
        }

        @Override // com.facebook.imagepipeline.datasource.b
        public void onNewResultImpl(Bitmap bitmap) {
            this.f37760a.E(bitmap);
        }
    }

    public static int a(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        String strReplace = str.toLowerCase().replace("-", "_");
        String str3 = strReplace + "_" + str2;
        synchronized (s.class) {
            try {
                if (c().containsKey(str3)) {
                    return c().get(str3).intValue();
                }
                Context context = f.f37745a;
                int identifier = context.getResources().getIdentifier(strReplace, str2, context.getPackageName());
                c().put(str3, Integer.valueOf(identifier));
                return identifier;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static com.google.common.util.concurrent.q<Bitmap> b(String str) {
        Uri uriD;
        String string;
        x xVarI = x.I();
        if (str.contains("/")) {
            try {
                Uri uriD2 = Uri.parse(str);
                if (uriD2.getScheme() == null) {
                    uriD2 = d(str);
                }
                uriD = uriD2;
            } catch (Exception unused) {
                uriD = d(str);
            }
        } else {
            int iA = a(str, "mipmap");
            if (iA == 0) {
                iA = a(str, "drawable");
            }
            if (iA == 0) {
                string = null;
            } else {
                string = iA > 0 ? new Uri.Builder().scheme("res").path(String.valueOf(iA)).build().toString() : Uri.EMPTY.toString();
            }
            if (string == null) {
                xVarI.E(null);
                return xVarI;
            }
            try {
                uriD = Uri.parse(string);
                if (uriD.getScheme() == null) {
                    uriD = d(string);
                }
            } catch (Exception unused2) {
                uriD = d(string);
            }
        }
        U5.b bVarA = U5.c.x(uriD).a();
        if (!Z4.d.c()) {
            Logger.w("ResourceUtils", "Fresco initializing natively by Notifee");
            Z4.d.d(f.f37745a);
        }
        Z4.d.a().k(bVarA, f.f37745a).f(new a(xVarI, str), J4.a.b());
        return xVarI;
    }

    public static Map<String, Integer> c() {
        if (f37759a == null) {
            synchronized (s.class) {
                try {
                    if (f37759a == null) {
                        f37759a = new HashMap();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f37759a;
    }

    public static Uri d(String str) {
        int iA = a(str, "drawable");
        return iA > 0 ? new Uri.Builder().scheme("res").path(String.valueOf(iA)).build() : Uri.EMPTY;
    }

    public static Uri e(String str) {
        Context context = f.f37745a;
        if (str == null) {
            return null;
        }
        if (str.contains("://")) {
            return Uri.parse(str);
        }
        if (str.equalsIgnoreCase("default")) {
            return RingtoneManager.getDefaultUri(2);
        }
        int iA = a(str, "raw");
        if (iA == 0 && str.contains(".")) {
            iA = a(str.substring(0, str.lastIndexOf(46)), "raw");
        }
        if (iA == 0) {
            return null;
        }
        return Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
    }
}
