package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepName
public class SignInHubActivity extends androidx.fragment.app.j {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static boolean f26443Z = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f26444U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private SignInConfiguration f26445V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f26446W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f26447X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Intent f26448Y;

    private final void v0() {
        j0().c(0, null, new s(this, null));
        f26443Z = false;
    }

    private final void w0(int i10) {
        Status status = new Status(i10);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f26443Z = false;
    }

    private final void x0(String str) {
        Intent intent = new Intent(str);
        if (str.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent.setPackage("com.google.android.gms");
        } else {
            intent.setPackage(getPackageName());
        }
        intent.putExtra("config", this.f26445V);
        try {
            startActivityForResult(intent, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f26444U = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            w0(17);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.j, p002a.ActivityC1291j, android.app.Activity
    protected final void onActivityResult(int i10, int i11, Intent intent) {
        if (this.f26444U) {
            return;
        }
        setResult(0);
        if (i10 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && signInAccount.i() != null) {
                GoogleSignInAccount googleSignInAccountI = signInAccount.i();
                if (googleSignInAccountI == null) {
                    Log.e("AuthSignInClient", "Google account is null");
                    w0(12500);
                    return;
                }
                m.a(this).c(this.f26445V.i(), googleSignInAccountI);
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccountI);
                this.f26446W = true;
                this.f26447X = i11;
                this.f26448Y = intent;
                v0();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                w0(intExtra);
                return;
            }
        }
        w0(8);
    }

    @Override // androidx.fragment.app.j, p002a.ActivityC1291j, androidx.core.app.i, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            w0(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            w0(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f26445V = signInConfiguration;
        if (bundle == null) {
            if (f26443Z) {
                setResult(0);
                w0(12502);
                return;
            } else {
                f26443Z = true;
                x0(action);
                return;
            }
        }
        boolean z10 = bundle.getBoolean("signingInGoogleApiClients");
        this.f26446W = z10;
        if (z10) {
            this.f26447X = bundle.getInt("signInResultCode");
            Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
            if (intent2 != null) {
                this.f26448Y = intent2;
                v0();
            } else {
                Log.e("AuthSignInClient", "Sign in result data cannot be null");
                setResult(0);
                finish();
            }
        }
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f26443Z = false;
    }

    @Override // p002a.ActivityC1291j, androidx.core.app.i, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f26446W);
        if (this.f26446W) {
            bundle.putInt("signInResultCode", this.f26447X);
            bundle.putParcelable("signInResultData", this.f26448Y);
        }
    }
}
