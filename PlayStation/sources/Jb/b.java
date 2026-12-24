package Jb;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: OAuthClientInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4462a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4463b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4464c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f4465d = null;

    public b(String str, String str2, String str3, String str4) {
        h(str, str2, str3, str4);
    }

    public String a() {
        return this.f4462a;
    }

    public String b() {
        return this.f4463b;
    }

    public Uri c() {
        return Uri.parse(d());
    }

    public String d() {
        return this.f4464c;
    }

    public String e() {
        return this.f4465d;
    }

    public boolean f() {
        return (TextUtils.isEmpty(this.f4462a) || TextUtils.isEmpty(this.f4465d) || TextUtils.isEmpty(this.f4463b) || TextUtils.isEmpty(this.f4464c)) ? false : true;
    }

    public boolean g() {
        return (TextUtils.isEmpty(this.f4462a) || TextUtils.isEmpty(this.f4465d) || TextUtils.isEmpty(this.f4464c)) ? false : true;
    }

    public void h(String str, String str2, String str3, String str4) {
        i(str);
        j(str2);
        k(str3);
        l(str4);
    }

    public void i(String str) {
        this.f4462a = str;
    }

    public void j(String str) {
        this.f4463b = str;
    }

    public void k(String str) {
        this.f4464c = str;
    }

    public void l(String str) {
        this.f4465d = str;
    }
}
