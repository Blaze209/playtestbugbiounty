package com.google.android.gms.common.internal;

import M7.C0852b;
import M7.C0860j;
import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.InterfaceC2021f;
import com.google.android.gms.common.api.internal.InterfaceC2031m;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c<T extends IInterface> extends a<T> implements L7.a.f {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final C0852b f26772Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final Set f26773Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final Account f26774a0;

    @Deprecated
    protected c(Context context, Looper looper, int i10, C0852b c0852b, L7.g.a aVar, L7.g.b bVar) {
        this(context, looper, i10, c0852b, (InterfaceC2021f) aVar, (InterfaceC2031m) bVar);
    }

    private final Set j0(Set set) {
        Set<Scope> setI0 = i0(set);
        Iterator<Scope> it = setI0.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setI0;
    }

    @Override // com.google.android.gms.common.internal.a
    protected final Set<Scope> B() {
        return this.f26773Z;
    }

    @Override // L7.a.f
    public Set<Scope> h() {
        return s() ? this.f26773Z : Collections.emptySet();
    }

    protected final C0852b h0() {
        return this.f26772Y;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Account t() {
        return this.f26774a0;
    }

    @Override // com.google.android.gms.common.internal.a
    protected Executor v() {
        return null;
    }

    protected c(Context context, Looper looper, int i10, C0852b c0852b, InterfaceC2021f interfaceC2021f, InterfaceC2031m interfaceC2031m) {
        this(context, looper, d.b(context), com.google.android.gms.common.d.n(), i10, c0852b, (InterfaceC2021f) C0860j.l(interfaceC2021f), (InterfaceC2031m) C0860j.l(interfaceC2031m));
    }

    protected c(Context context, Looper looper, d dVar, com.google.android.gms.common.d dVar2, int i10, C0852b c0852b, InterfaceC2021f interfaceC2021f, InterfaceC2031m interfaceC2031m) {
        super(context, looper, dVar, dVar2, i10, interfaceC2021f == null ? null : new e(interfaceC2021f), interfaceC2031m == null ? null : new f(interfaceC2031m), c0852b.j());
        this.f26772Y = c0852b;
        this.f26774a0 = c0852b.a();
        this.f26773Z = j0(c0852b.d());
    }

    protected Set<Scope> i0(Set<Scope> set) {
        return set;
    }
}
