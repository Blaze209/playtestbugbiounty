package Lb;

import android.net.Uri;

/* JADX INFO: compiled from: VersaOAuthUriBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends Jb.i {
    public g(Uri uri) {
        super(uri);
    }

    public g i(String str) {
        return (g) b("auth_ver", str);
    }

    public g j(String str) {
        return (g) b("cid", str);
    }

    public g k(String str) {
        return (g) b("duid", str);
    }

    public g l(String str) {
        return (g) b("prompt", str);
    }

    public g m(String str) {
        return (g) b("service_entity", str);
    }
}
