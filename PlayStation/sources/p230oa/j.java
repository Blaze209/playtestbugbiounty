package p230oa;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p262qc.E;

/* JADX INFO: compiled from: WiredHeadsetReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Loa/j;", "Landroid/content/BroadcastReceiver;", "Lkotlin/Function1;", "", "Lqc/E;", "onChangeWiredHeadsetState", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "Lkotlin/jvm/functions/Function1;", "", "b", "I", "stateUnplugged", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function1<Boolean, E> onChangeWiredHeadsetState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int stateUnplugged;

    /* JADX WARN: Multi-variable type inference failed */
    public j(Function1<? super Boolean, E> onChangeWiredHeadsetState) {
        l.g(onChangeWiredHeadsetState, "onChangeWiredHeadsetState");
        this.onChangeWiredHeadsetState = onChangeWiredHeadsetState;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        l.g(context, "context");
        l.g(intent, "intent");
        int intExtra = intent.getIntExtra("state", this.stateUnplugged);
        if (isInitialStickyBroadcast()) {
            return;
        }
        this.onChangeWiredHeadsetState.invoke(Boolean.valueOf(intExtra != this.stateUnplugged));
    }
}
