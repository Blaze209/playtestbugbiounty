package p187lc;

import android.content.Context;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;

/* JADX INFO: renamed from: lc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppStoreReferrer.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2953b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f39365a = "bnc_no_value";

    public static String a() {
        return f39365a;
    }

    public static void b(Context context, String str, long j10, long j11, String str2, Boolean bool) {
        A aC = A.C(context);
        if (!TextUtils.isEmpty(str2)) {
            aC.r0(str2);
            if (str2.equals(v.Meta_Install_Referrer.d())) {
                aC.F0(bool.booleanValue());
            }
        }
        if (j10 > 0) {
            aC.I0("bnc_referrer_click_ts", j10);
        }
        if (j11 > 0) {
            aC.I0("bnc_install_begin_ts", j11);
        }
        if (str != null) {
            try {
                String strDecode = URLDecoder.decode(str, "UTF-8");
                HashMap map = new HashMap();
                String[] strArrSplit = strDecode.split("&");
                aC.q0(strDecode);
                for (String str3 : strArrSplit) {
                    if (!TextUtils.isEmpty(str3)) {
                        String[] strArrSplit2 = str3.split((str3.contains("=") || !str3.contains("-")) ? "=" : "-");
                        if (strArrSplit2.length > 1) {
                            map.put(URLDecoder.decode(strArrSplit2[0], "UTF-8"), URLDecoder.decode(strArrSplit2[1], "UTF-8"));
                        }
                    }
                }
                v vVar = v.LinkClickID;
                if (map.containsKey(vVar.d())) {
                    String str4 = (String) map.get(vVar.d());
                    f39365a = str4;
                    aC.H0(str4);
                }
                v vVar2 = v.IsFullAppConv;
                if (map.containsKey(vVar2.d())) {
                    v vVar3 = v.ReferringLink;
                    if (map.containsKey(vVar3.d())) {
                        aC.E0(Boolean.parseBoolean((String) map.get(vVar2.d())));
                        aC.p0((String) map.get(vVar3.d()));
                    }
                }
                v vVar4 = v.GoogleSearchInstallReferrer;
                if (map.containsKey(vVar4.d())) {
                    aC.y0((String) map.get(vVar4.d()));
                }
                if (map.containsValue(v.PlayAutoInstalls.d())) {
                    C2964m.e(context, map);
                }
            } catch (UnsupportedEncodingException e10) {
                C2961j.j("Caught UnsupportedEncodingException " + e10.getMessage());
            } catch (IllegalArgumentException e11) {
                C2961j.j("Caught IllegalArgumentException " + e11.getMessage());
            }
        }
    }
}
