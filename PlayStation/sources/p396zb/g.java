package p396zb;

import Kb.d;
import Ob.o;
import Ob.p;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: IntentResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.a<g> f50767b = new a();

    @Override // p396zb.h
    public Bundle d() {
        Bundle bundleD = super.d();
        bundleD.putBoolean("booleanResult", false);
        try {
            bundleD.putParcelable("intent", p());
        } catch (d e10) {
            o.r("IntentRsp", "toResultBundle", e10);
            bundleD.putInt("9qz", e10.b());
        }
        return bundleD;
    }

    public void f(Uri uri) {
        if (uri != null) {
            e("MK6", uri.toString());
        } else {
            e("MK6", null);
        }
    }

    public void g(String str) {
        e("xxm", str);
    }

    public void h(int i10) {
        e("kOA", Integer.valueOf(i10));
    }

    public void i(Uri uri) {
        if (uri != null) {
            e("dQV", uri.toString());
        } else {
            e("dQV", null);
        }
    }

    public void j(String str) {
        e("CSz", str);
    }

    public String k() {
        return (String) b("xxm", null);
    }

    public Integer l() {
        return (Integer) b("kOA", null);
    }

    public String m() {
        return (String) b("CSz", null);
    }

    public String n() {
        return (String) b("MK6", null);
    }

    public String o() {
        return (String) b("dQV", null);
    }

    public Intent p() throws d {
        Intent intent = new Intent(m() + ".ACTION_SSO_SERVICE_WEBVIEW");
        HashMap map = new HashMap();
        String strO = o();
        if (!TextUtils.isEmpty(strO)) {
            map.put("3jt", strO);
        }
        String strN = n();
        if (!TextUtils.isEmpty(strN)) {
            map.put("nzD", strN);
        }
        String strK = k();
        if (!TextUtils.isEmpty(strK)) {
            map.put("1tq", strK);
        }
        Integer numL = l();
        if (numL != null) {
            map.put("Z3v", numL.toString());
        }
        try {
            intent.putExtra("jZj", p.b(map));
            j.b(strN, intent);
            return intent;
        } catch (IOException e10) {
            o.r("IntentRsp", "toResultBundle: serialization", e10);
            throw new d(-2146303996, e10);
        }
    }
}
