package com.google.android.gms.auth.api.signin.internal;

import M7.C0860j;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2036s;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final O7.a f26457v = new O7.a("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f26458q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C2036s f26459u = new C2036s(null);

    public e(String str) {
        this.f26458q = C0860j.f(str);
    }

    public static L7.i a(String str) {
        if (str == null) {
            return L7.j.a(new Status(4), null);
        }
        e eVar = new e(str);
        new Thread(eVar).start();
        return eVar.f26459u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Status status = Status.f26483A;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f26458q).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f26489y;
            } else {
                f26457v.b("Unable to revoke access!", new Object[0]);
            }
            f26457v.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e10) {
            f26457v.b("IOException when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        } catch (Exception e11) {
            f26457v.b("Exception when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        }
        this.f26459u.g(status);
    }
}
