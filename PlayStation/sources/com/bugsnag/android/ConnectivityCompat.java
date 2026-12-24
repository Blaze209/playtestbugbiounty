package com.bugsnag.android;

import android.content.Context;
import android.net.ConnectivityManager;
import app.notifee.core.event.BlockStateEvent;
import p262qc.E;

/* JADX INFO: compiled from: ConnectivityCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/bugsnag/android/ConnectivityCompat;", "Lcom/bugsnag/android/Connectivity;", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "", "", "Lqc/E;", "Lcom/bugsnag/android/NetworkChangeCallback;", "callback", "<init>", "(Landroid/content/Context;LFc/o;)V", "registerForNetworkChanges", "()V", "hasNetworkConnection", "()Z", "unregisterForNetworkChanges", "retrieveNetworkAccessState", "()Ljava/lang/String;", "Landroid/net/ConnectivityManager;", "cm", "Landroid/net/ConnectivityManager;", "connectivity", "Lcom/bugsnag/android/Connectivity;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class ConnectivityCompat implements Connectivity {
    private final ConnectivityManager cm;
    private final Connectivity connectivity;

    public ConnectivityCompat(Context context, Fc.o<? super Boolean, ? super String, E> oVar) {
        ConnectivityManager connectivityManagerFrom = ContextExtensionsKt.getConnectivityManagerFrom(context);
        this.cm = connectivityManagerFrom;
        this.connectivity = connectivityManagerFrom == null ? UnknownConnectivity.INSTANCE : new ConnectivityApi24(connectivityManagerFrom, oVar);
    }

    @Override // com.bugsnag.android.Connectivity
    public boolean hasNetworkConnection() {
        Object objB;
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            objB = p262qc.o.b(Boolean.valueOf(this.connectivity.hasNetworkConnection()));
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        if (p262qc.o.d(objB) != null) {
            objB = Boolean.TRUE;
        }
        return ((Boolean) objB).booleanValue();
    }

    @Override // com.bugsnag.android.Connectivity
    public void registerForNetworkChanges() {
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            this.connectivity.registerForNetworkChanges();
            p262qc.o.b(E.f45250a);
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            p262qc.o.b(p262qc.p.a(th));
        }
    }

    @Override // com.bugsnag.android.Connectivity
    public String retrieveNetworkAccessState() {
        Object objB;
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            objB = p262qc.o.b(this.connectivity.retrieveNetworkAccessState());
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            objB = p262qc.o.b(p262qc.p.a(th));
        }
        if (p262qc.o.d(objB) != null) {
            objB = "unknown";
        }
        return (String) objB;
    }

    @Override // com.bugsnag.android.Connectivity
    public void unregisterForNetworkChanges() {
        try {
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            this.connectivity.unregisterForNetworkChanges();
            p262qc.o.b(E.f45250a);
        } catch (Throwable th) {
            p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
            p262qc.o.b(p262qc.p.a(th));
        }
    }
}
