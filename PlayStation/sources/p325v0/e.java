package p325v0;

import android.util.Base64;
import java.util.List;
import p340w0.f;

/* JADX INFO: compiled from: FontRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f47724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f47725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f47726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f47727e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f47728f;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f47723a = (String) f.g(str);
        this.f47724b = (String) f.g(str2);
        this.f47725c = (String) f.g(str3);
        this.f47726d = (List) f.g(list);
        this.f47728f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List<List<byte[]>> b() {
        return this.f47726d;
    }

    public int c() {
        return this.f47727e;
    }

    String d() {
        return this.f47728f;
    }

    public String e() {
        return this.f47723a;
    }

    public String f() {
        return this.f47724b;
    }

    public String g() {
        return this.f47725c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f47723a + ", mProviderPackage: " + this.f47724b + ", mQuery: " + this.f47725c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f47726d.size(); i10++) {
            sb2.append(" [");
            List<byte[]> list = this.f47726d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f47727e);
        return sb2.toString();
    }
}
