package p247pc;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import p187lc.C2955d;
import p187lc.C2961j;
import p187lc.v;

/* JADX INFO: compiled from: DeepLinkRoutingValidator.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference<Activity> f43275a;

    /* JADX INFO: renamed from: pc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeepLinkRoutingValidator.java */
    class RunnableC0486a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ JSONObject f43276q;

        RunnableC0486a(JSONObject jSONObject) {
            this.f43276q = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f(a.e(this.f43276q, ""));
        }
    }

    /* JADX INFO: compiled from: DeepLinkRoutingValidator.java */
    class c implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ JSONObject f43277q;

        c(JSONObject jSONObject) {
            this.f43277q = jSONObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            a.f(a.e(this.f43277q, "r"));
        }
    }

    /* JADX INFO: compiled from: DeepLinkRoutingValidator.java */
    class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ JSONObject f43278q;

        d(JSONObject jSONObject) {
            this.f43278q = jSONObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            a.f(a.e(this.f43278q, "g"));
        }
    }

    private static void c() {
        if (f43275a.get() != null) {
            new AlertDialog.Builder(f43275a.get(), R.style.Theme.Material.Dialog.Alert).setTitle("Branch Deeplink Routing Support").setMessage("Bummer. It seems like +clicked_branch_link is false - we didn't deep link.  Double check that the link you're clicking has the same branch_key that is being used in your Manifest file. Return to Chrome when you're ready to test again.").setNeutralButton("Got it", new e()).setCancelable(false).setIcon(R.drawable.sym_def_app_icon).show();
        }
    }

    private static String d() {
        if (C2955d.V() == null || C2955d.V().X() == null) {
            return "";
        }
        return C2955d.V().X().optString("~" + v.ReferringLink.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(JSONObject jSONObject, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = "";
        try {
            str7 = jSONObject.getString("~" + v.ReferringLink.d()).split("\\?")[0];
        } catch (Exception unused) {
            C2961j.i("Failed to get referring link");
        }
        String string = str7 + "?validate=true";
        if (!TextUtils.isEmpty(str)) {
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                if (jSONObject.getString("ct").equals("t1")) {
                    str2 = "&t1=" + str;
                } else {
                    str2 = "&t1=" + jSONObject.getString("t1");
                }
                sb2.append(str2);
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string2);
                if (jSONObject.getString("ct").equals("t2")) {
                    str3 = "&t2=" + str;
                } else {
                    str3 = "&t2=" + jSONObject.getString("t2");
                }
                sb3.append(str3);
                String string3 = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string3);
                if (jSONObject.getString("ct").equals("t3")) {
                    str4 = "&t3=" + str;
                } else {
                    str4 = "&t3=" + jSONObject.getString("t3");
                }
                sb4.append(str4);
                String string4 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string4);
                if (jSONObject.getString("ct").equals("t4")) {
                    str5 = "&t4=" + str;
                } else {
                    str5 = "&t4=" + jSONObject.getString("t4");
                }
                sb5.append(str5);
                String string5 = sb5.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string5);
                if (jSONObject.getString("ct").equals("t5")) {
                    str6 = "&t5=" + str;
                } else {
                    str6 = "&t5=" + jSONObject.getString("t5");
                }
                sb6.append(str6);
                string = sb6.toString();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return string + "&os=android";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(String str) {
        if (f43275a.get() != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str).buildUpon().appendQueryParameter("$uri_redirect_mode", "2").build());
            intent.addFlags(268435456);
            intent.setPackage("com.android.chrome");
            f43275a.get().getPackageManager().queryIntentActivities(intent, 0);
            try {
                f43275a.get().startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                intent.setPackage(null);
                f43275a.get().startActivity(intent);
            }
        }
    }

    public static void g(WeakReference<Activity> weakReference) {
        f43275a = weakReference;
        if (TextUtils.isEmpty(d()) || weakReference == null) {
            return;
        }
        JSONObject jSONObjectX = C2955d.V().X();
        if (jSONObjectX.optInt("_branch_validate") != 60514) {
            if (jSONObjectX.optBoolean("bnc_validate")) {
                new Handler().postDelayed(new RunnableC0486a(jSONObjectX), 500L);
            }
        } else if (jSONObjectX.optBoolean(v.Clicked_Branch_Link.d())) {
            h(jSONObjectX);
        } else {
            c();
        }
    }

    private static void h(JSONObject jSONObject) {
        if (f43275a.get() != null) {
            new AlertDialog.Builder(f43275a.get(), R.style.Theme.Material.Dialog.Alert).setTitle("Branch Deeplinking Routing").setMessage("Good news - we got link data. Now a question for you, astute developer: did the app deep link to the specific piece of content you expected to see?").setPositiveButton("Yes", new d(jSONObject)).setNegativeButton("No", new c(jSONObject)).setNeutralButton(R.string.cancel, new b()).setCancelable(false).setIcon(R.drawable.sym_def_app_icon).show();
        }
    }

    /* JADX INFO: compiled from: DeepLinkRoutingValidator.java */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    /* JADX INFO: compiled from: DeepLinkRoutingValidator.java */
    class e implements DialogInterface.OnClickListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }
}
