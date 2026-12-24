package p183l8;

import L7.g;
import M7.C0852b;
import M7.C0860j;
import M7.F;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.c;
import p168k8.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends c<e> implements f {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f39069f0 = 0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final boolean f39070b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final C0852b f39071c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final Bundle f39072d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final Integer f39073e0;

    public a(Context context, Looper looper, boolean z10, C0852b c0852b, Bundle bundle, g.a aVar, g.b bVar) {
        super(context, looper, 44, c0852b, aVar, bVar);
        this.f39070b0 = true;
        this.f39071c0 = c0852b;
        this.f39072d0 = bundle;
        this.f39073e0 = c0852b.i();
    }

    public static Bundle k0(C0852b c0852b) {
        c0852b.h();
        Integer numI = c0852b.i();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c0852b.a());
        if (numI != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numI.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String D() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    protected final String E() {
        return "com.google.android.gms.signin.service.START";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p168k8.f
    public final void b(d dVar) {
        C0860j.m(dVar, "Expecting a valid ISignInCallbacks");
        try {
            Account accountC = this.f39071c0.c();
            ((e) C()).E4(new h(1, new F(accountC, ((Integer) C0860j.l(this.f39073e0)).intValue(), "<<default account>>".equals(accountC.name) ? com.google.android.gms.auth.api.signin.internal.c.b(x()).c() : null)), dVar);
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                dVar.n3(new j(1, new com.google.android.gms.common.a(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }

    @Override // p168k8.f
    public final void c() {
        m(new com.google.android.gms.common.internal.a.d());
    }

    @Override // com.google.android.gms.common.internal.a
    protected final /* synthetic */ IInterface e(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new e(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final int p() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a, L7.a.f
    public final boolean s() {
        return this.f39070b0;
    }

    @Override // com.google.android.gms.common.internal.a
    protected final Bundle z() {
        if (!x().getPackageName().equals(this.f39071c0.f())) {
            this.f39072d0.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f39071c0.f());
        }
        return this.f39072d0;
    }
}
