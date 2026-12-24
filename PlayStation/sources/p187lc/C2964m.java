package p187lc;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: lc.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchPreinstall.java */
/* JADX INFO: loaded from: classes2.dex */
class C2964m {

    /* JADX INFO: renamed from: lc.m$a */
    /* JADX INFO: compiled from: BranchPreinstall.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f39467q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ C2955d f39468u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f39469v;

        a(String str, C2955d c2955d, Context context) {
            this.f39467q = str;
            this.f39468u = c2955d;
            this.f39469v = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                StringBuilder sb2 = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(this.f39467q)));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb2.append(line);
                    }
                }
                bufferedReader.close();
                JSONObject jSONObject = new JSONObject(sb2.toString().trim());
                if (TextUtils.isEmpty(jSONObject.toString())) {
                    throw new FileNotFoundException();
                }
                C2964m.b(jSONObject, this.f39468u, this.f39469v);
            } catch (FileNotFoundException e10) {
                C2961j.a(e10.getMessage());
            } catch (IOException e11) {
                C2961j.a(e11.getMessage());
            } catch (JSONException e12) {
                C2961j.a(e12.getMessage());
            }
        }
    }

    private static String a() {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "io.branch.preinstall.apps.path");
        } catch (Exception unused) {
            return null;
        }
    }

    public static void b(JSONObject jSONObject, C2955d c2955d, Context context) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                if (next.equals("apps") && (jSONObject.get(next) instanceof JSONObject) && jSONObject.getJSONObject(next).get(N.v(context)) != null) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next).getJSONObject(N.v(context));
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        x xVar = x.campaign;
                        if (next2.equals(xVar.d()) && TextUtils.isEmpty(A.C(context).z(xVar.d()))) {
                            c2955d.K0(jSONObject2.get(next2).toString());
                        } else {
                            x xVar2 = x.partner;
                            if (next2.equals(xVar2.d()) && TextUtils.isEmpty(A.C(context).z(xVar2.d()))) {
                                c2955d.L0(jSONObject2.get(next2).toString());
                            } else {
                                c2955d.M0(next2, jSONObject2.get(next2).toString());
                            }
                        }
                    }
                }
            } catch (JSONException e10) {
                C2961j.a(e10.getMessage());
            }
        }
    }

    public static void c(C2955d c2955d, Context context) {
        if (c2955d != null) {
            String strA = a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            d(strA, c2955d, context);
        }
    }

    private static void d(String str, C2955d c2955d, Context context) {
        new Thread(new a(str, c2955d, context)).start();
    }

    public static void e(Context context, HashMap<String, String> map) {
        C2955d c2955dV = C2955d.V();
        A aC = A.C(context);
        if (TextUtils.isEmpty(aC.z(x.partner.d())) && TextUtils.isEmpty(aC.z(x.campaign.d()))) {
            v vVar = v.UTMCampaign;
            if (!TextUtils.isEmpty(map.get(vVar.d()))) {
                c2955dV.K0(map.get(vVar.d()));
            }
            v vVar2 = v.UTMMedium;
            if (TextUtils.isEmpty(map.get(vVar2.d()))) {
                return;
            }
            c2955dV.L0(map.get(vVar2.d()));
        }
    }
}
