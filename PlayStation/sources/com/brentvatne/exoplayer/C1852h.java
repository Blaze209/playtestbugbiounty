package com.brentvatne.exoplayer;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultReactExoplayerConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u0014\u001a\u00020\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\f\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/brentvatne/exoplayer/h;", "Lcom/brentvatne/exoplayer/s;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "minLoadRetryCount", "LC1/k;", "b", "(I)LC1/k;", "LC1/i;", "a", "LC1/i;", "bandWidthMeter", "", "Z", "d", "()Z", "(Z)V", "disableDisconnectError", "c", "()LC1/i;", "bandwidthMeter", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1852h implements InterfaceC1862s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private C1.i bandWidthMeter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean disableDisconnectError;

    public C1852h(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        C1.i iVarA = new C1.i.b(context).a();
        kotlin.jvm.internal.l.f(iVarA, "build(...)");
        this.bandWidthMeter = iVarA;
    }

    @Override // com.brentvatne.exoplayer.InterfaceC1862s
    public void a(boolean z10) {
        this.disableDisconnectError = z10;
    }

    @Override // com.brentvatne.exoplayer.InterfaceC1862s
    public C1.k b(int minLoadRetryCount) {
        return getDisableDisconnectError() ? new C1863t(minLoadRetryCount) : new C1.j(minLoadRetryCount);
    }

    @Override // com.brentvatne.exoplayer.InterfaceC1862s
    /* JADX INFO: renamed from: c, reason: from getter */
    public C1.i getBandWidthMeter() {
        return this.bandWidthMeter;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getDisableDisconnectError() {
        return this.disableDisconnectError;
    }
}
