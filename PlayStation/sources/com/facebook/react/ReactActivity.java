package com.facebook.react;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ReactActivity extends androidx.appcompat.app.c implements p331v6.a, p331v6.f {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final C1992v f24201W = H0();

    protected ReactActivity() {
    }

    protected C1992v H0() {
        return new C1992v(this, I0());
    }

    protected String I0() {
        return null;
    }

    @Override // p331v6.a
    public void d() {
        super.onBackPressed();
    }

    @Override // p331v6.f
    public void l(String[] strArr, int i10, p331v6.g gVar) {
        this.f24201W.D(strArr, i10, gVar);
    }

    @Override // androidx.fragment.app.j, p002a.ActivityC1291j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f24201W.p(i10, i11, intent);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    public void onBackPressed() {
        if (this.f24201W.q()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.c, p002a.ActivityC1291j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f24201W.r(configuration);
    }

    @Override // androidx.fragment.app.j, p002a.ActivityC1291j, androidx.core.app.i, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f24201W.s(bundle);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.j, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f24201W.t();
    }

    @Override // androidx.appcompat.app.c, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return this.f24201W.u(i10, keyEvent) || super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        return this.f24201W.v(i10, keyEvent) || super.onKeyLongPress(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        return this.f24201W.w(i10, keyEvent) || super.onKeyUp(i10, keyEvent);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (this.f24201W.x(intent)) {
            return;
        }
        super.onNewIntent(intent);
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f24201W.y();
    }

    @Override // androidx.fragment.app.j, p002a.ActivityC1291j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        this.f24201W.z(i10, strArr, iArr);
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f24201W.A();
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        this.f24201W.B();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        this.f24201W.C(z10);
    }
}
