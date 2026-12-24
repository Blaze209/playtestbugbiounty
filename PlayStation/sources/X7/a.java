package X7;

import android.app.Activity;
import p044c8.C1796b;
import p044c8.C1798c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L7.a.g f10717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L7.a f10718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1796b f10719c;

    static {
        L7.a.g gVar = new L7.a.g();
        f10717a = gVar;
        f10718b = new L7.a("Fido.U2F_ZERO_PARTY_API", new C1798c(), gVar);
        f10719c = new C1796b();
    }

    public static com.google.android.gms.fido.fido2.a a(Activity activity) {
        return new com.google.android.gms.fido.fido2.a(activity);
    }
}
