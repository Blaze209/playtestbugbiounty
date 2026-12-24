package com.google.firebase.messaging;

import K7.C0795a;
import K7.C0797c;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import p213n8.AbstractC3022l;
import p213n8.C3025o;
import p213n8.InterfaceC3013c;

/* JADX INFO: compiled from: GmsRpc.java */
/* JADX INFO: loaded from: classes2.dex */
class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y8.e f28659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f28660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0797c f28661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p199m9.b<p334v9.i> f28662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p199m9.b<p169k9.j> f28663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p214n9.e f28664f;

    F(Y8.e eVar, K k10, p199m9.b<p334v9.i> bVar, p199m9.b<p169k9.j> bVar2, p214n9.e eVar2) {
        this(eVar, k10, new C0797c(eVar.l()), bVar, bVar2, eVar2);
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC3022l<String> d(AbstractC3022l<Bundle> abstractC3022l) {
        return abstractC3022l.h(new p267r2.b(), new InterfaceC3013c() { // from class: com.google.firebase.messaging.E
            @Override // p213n8.InterfaceC3013c
            public final Object a(AbstractC3022l abstractC3022l2) {
                return this.f28658a.j(abstractC3022l2);
            }
        });
    }

    private String e() {
        try {
            return b(MessageDigest.getInstance("SHA-1").digest(this.f28659a.p().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String h(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean i(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String j(AbstractC3022l abstractC3022l) {
        return h((Bundle) abstractC3022l.l(IOException.class));
    }

    private void k(String str, String str2, Bundle bundle) {
        k9.j.a aVarB;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f28659a.q().c());
        bundle.putString("gmsv", Integer.toString(this.f28660b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f28660b.a());
        bundle.putString("app_ver_name", this.f28660b.b());
        bundle.putString("firebase-app-name-hash", e());
        try {
            String strB = ((com.google.firebase.installations.g) C3025o.a(this.f28664f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException e10) {
            e = e10;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e11) {
            e = e11;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) C3025o.a(this.f28664f.getId()));
        bundle.putString("cliv", "fcm-24.0.1");
        p169k9.j jVar = this.f28663e.get();
        p334v9.i iVar = this.f28662d.get();
        if (jVar == null || iVar == null || (aVarB = jVar.b("fire-iid")) == k9.j.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.d()));
        bundle.putString("Firebase-Client", iVar.a());
    }

    private AbstractC3022l<Bundle> m(String str, String str2, Bundle bundle) {
        try {
            k(str, str2, bundle);
            return this.f28661c.c(bundle);
        } catch (InterruptedException | ExecutionException e10) {
            return C3025o.e(e10);
        }
    }

    AbstractC3022l<?> c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return d(m(K.c(this.f28659a), "*", bundle));
    }

    AbstractC3022l<C0795a> f() {
        return this.f28661c.a();
    }

    AbstractC3022l<String> g() {
        return d(m(K.c(this.f28659a), "*", new Bundle()));
    }

    AbstractC3022l<Void> l(boolean z10) {
        return this.f28661c.d(z10);
    }

    AbstractC3022l<?> n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(m(str, "/topics/" + str2, bundle));
    }

    AbstractC3022l<?> o(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return d(m(str, "/topics/" + str2, bundle));
    }

    F(Y8.e eVar, K k10, C0797c c0797c, p199m9.b<p334v9.i> bVar, p199m9.b<p169k9.j> bVar2, p214n9.e eVar2) {
        this.f28659a = eVar;
        this.f28660b = k10;
        this.f28661c = c0797c;
        this.f28662d = bVar;
        this.f28663e = bVar2;
        this.f28664f = eVar2;
    }
}
