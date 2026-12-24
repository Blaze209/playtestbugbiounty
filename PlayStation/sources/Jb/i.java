package Jb;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: OAuthUriBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri.Builder f4485a;

    public i(Uri uri) {
        this.f4485a = uri.buildUpon();
    }

    public i a(String str) {
        return b("client_id", str);
    }

    public i b(String str, String str2) {
        this.f4485a.appendQueryParameter(str, str2);
        return this;
    }

    public i c(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f4485a.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }

    public i d(String str) {
        return b("redirect_uri", str);
    }

    public i e(String str) {
        return b("response_type", str);
    }

    public i f(String str) {
        return b("scope", str);
    }

    public i g(String str) {
        return b("state", str);
    }

    public Uri h() {
        return this.f4485a.build();
    }
}
