package com.google.android.gms.dynamic;

import M7.C0860j;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class SupportFragmentWrapper extends IFragmentWrapper.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f26884q;

    private SupportFragmentWrapper(i iVar) {
        this.f26884q = iVar;
    }

    public static SupportFragmentWrapper h0(i iVar) {
        if (iVar != null) {
            return new SupportFragmentWrapper(iVar);
        }
        return null;
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void A1(Intent intent) {
        this.f26884q.f2(intent);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final String B3() {
        return this.f26884q.i0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean C4() {
        return this.f26884q.m0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void F1(Intent intent, int i10) {
        this.f26884q.startActivityForResult(intent, i10);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean H0() {
        return this.f26884q.z0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IFragmentWrapper H1() {
        return h0(this.f26884q.j0());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean J() {
        return this.f26884q.u0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean K3() {
        return this.f26884q.b0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper L0() {
        return ObjectWrapper.E4(this.f26884q.a0());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void M2(IObjectWrapper iObjectWrapper) {
        View view = (View) ObjectWrapper.o0(iObjectWrapper);
        C0860j.l(view);
        this.f26884q.L1(view);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void N0(boolean z10) {
        this.f26884q.Y1(z10);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void N3(boolean z10) {
        this.f26884q.e2(z10);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean R2() {
        return this.f26884q.s0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper Y1() {
        return ObjectWrapper.E4(this.f26884q.y());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void a3(IObjectWrapper iObjectWrapper) {
        View view = (View) ObjectWrapper.o0(iObjectWrapper);
        C0860j.l(view);
        this.f26884q.j2(view);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean b0() {
        return this.f26884q.t0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean b1() {
        return this.f26884q.A0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean c2() {
        return this.f26884q.w0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IFragmentWrapper e0() {
        return h0(this.f26884q.T());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final IObjectWrapper j1() {
        return ObjectWrapper.E4(this.f26884q.n0());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final Bundle k() {
        return this.f26884q.D();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void k1(boolean z10) {
        this.f26884q.c2(z10);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final int l() {
        return this.f26884q.l0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final void s0(boolean z10) {
        this.f26884q.X1(z10);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean x4() {
        return this.f26884q.C0();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final int zzb() {
        return this.f26884q.P();
    }
}
