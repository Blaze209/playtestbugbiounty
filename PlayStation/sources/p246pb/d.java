package p246pb;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import p079eb.p;

/* JADX INFO: compiled from: RefreshTokenStorage.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f43271c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f43272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f43273b;

    /* JADX INFO: compiled from: RefreshTokenStorage.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f43274a;

        static {
            int[] iArr = new int[p.values().length];
            f43274a = iArr;
            try {
                iArr[p.WEB_BROWSER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43274a[p.INAPP_WEBVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43274a[p.SSO_SERVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d(Context context, p pVar) {
        this.f43272a = context;
        this.f43273b = pVar;
    }

    public static String a(Context context, p pVar, String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (f43271c) {
            try {
                SharedPreferences sharedPreferencesN = n(context);
                if (!pVar.equals(o(sharedPreferencesN.getString("CuK", pVar.name())))) {
                    m(context);
                    return null;
                }
                String string = sharedPreferencesN.getString("TUH", null);
                String string2 = sharedPreferencesN.getString("DBy", null);
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    if (str.equals(string) && str2.equals(string2)) {
                        String string3 = sharedPreferencesN.getString(c(str3, str4, str5), null);
                        if (TextUtils.isEmpty(string3)) {
                            return null;
                        }
                        p246pb.a aVarA = b.a(context, sharedPreferencesN.getInt("HL2", -1));
                        if (aVarA == null) {
                            m(context);
                            return null;
                        }
                        String strA = aVarA.a(string3);
                        aVarA.b();
                        return strA;
                    }
                    return null;
                }
                m(context);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String b(p pVar) {
        int i10 = a.f43274a[pVar.ordinal()];
        if (i10 == 1) {
            return "LjN";
        }
        if (i10 == 2) {
            return "pTc";
        }
        if (i10 != 3) {
            return null;
        }
        return "mni";
    }

    private static String c(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static boolean f(Context context) {
        boolean zM;
        synchronized (f43271c) {
            zM = m(context);
        }
        return zM;
    }

    public static boolean g(Context context, p pVar, String str, String str2, String str3, String str4, String str5, String str6) {
        p246pb.a aVarA;
        boolean zCommit;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str6) || (aVarA = b.a(context, 1)) == null) {
            return false;
        }
        String strD = aVarA.d(str6);
        aVarA.b();
        String strC = c(str3, str4, str5);
        synchronized (f43271c) {
            SharedPreferences.Editor editorEdit = n(context).edit();
            editorEdit.putString("TUH", str);
            editorEdit.putString("DBy", str2);
            editorEdit.putString("CuK", b(pVar));
            editorEdit.putString(strC, strD);
            editorEdit.putInt("HL2", aVarA.c());
            zCommit = editorEdit.commit();
        }
        return zCommit;
    }

    public static boolean h(Context context, String str) {
        synchronized (f43271c) {
            try {
                SharedPreferences sharedPreferencesN = n(context);
                if (sharedPreferencesN == null) {
                    return false;
                }
                if (!TextUtils.isEmpty(str)) {
                    String string = sharedPreferencesN.getString("TUH", null);
                    if (!TextUtils.isEmpty(string) && string.equals(str)) {
                        return false;
                    }
                }
                return m(context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String k(Context context, String str) {
        synchronized (f43271c) {
            try {
                SharedPreferences sharedPreferencesN = n(context);
                String str2 = null;
                String string = sharedPreferencesN.getString("TUH", null);
                if (TextUtils.isEmpty(string)) {
                    m(context);
                    return null;
                }
                if (string.equals(str)) {
                    String string2 = sharedPreferencesN.getString("DBy", null);
                    if (TextUtils.isEmpty(string2)) {
                        m(context);
                        return null;
                    }
                    str2 = string2;
                }
                return str2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean m(Context context) {
        SharedPreferences sharedPreferencesN = n(context);
        if (sharedPreferencesN == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesN.edit();
        editorEdit.clear();
        return editorEdit.commit();
    }

    private static SharedPreferences n(Context context) {
        return Mb.a.f(context, "rxc", 0);
    }

    private static p o(String str) {
        if ("LjN".equals(str)) {
            return p.WEB_BROWSER;
        }
        if ("pTc".equals(str)) {
            return p.INAPP_WEBVIEW;
        }
        if ("mni".equals(str)) {
            return p.SSO_SERVICE;
        }
        return null;
    }

    public String d(String str, String str2, String str3, String str4, String str5) {
        return a(this.f43272a, this.f43273b, str, str2, str3, str4, str5);
    }

    public boolean e() {
        return f(this.f43272a);
    }

    public boolean i(String str) {
        return h(this.f43272a, str);
    }

    public boolean j(String str, String str2, String str3, String str4, String str5, String str6) {
        return g(this.f43272a, this.f43273b, str, str2, str3, str4, str5, str6);
    }

    public String l(String str) {
        return k(this.f43272a, str);
    }
}
