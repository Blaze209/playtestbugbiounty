package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.StateObserver;
import kotlin.jvm.functions.Function1;
import p262qc.E;
import p277rc.I;

/* JADX INFO: compiled from: BugsnagReactNativeBridge.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bugsnag/android/BugsnagReactNativeBridge;", "Lcom/bugsnag/android/internal/StateObserver;", "Lcom/bugsnag/android/Client;", "client", "Lkotlin/Function1;", "Lcom/bugsnag/android/MessageEvent;", "Lqc/E;", "cb", "<init>", "(Lcom/bugsnag/android/Client;Lkotlin/jvm/functions/Function1;)V", "Lcom/bugsnag/android/StateEvent;", "event", "onStateChange", "(Lcom/bugsnag/android/StateEvent;)V", "Lcom/bugsnag/android/Client;", "Lkotlin/jvm/functions/Function1;", "bugsnag-plugin-react-native_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class BugsnagReactNativeBridge implements StateObserver {
    private final Function1<MessageEvent, E> cb;
    private final Client client;

    /* JADX WARN: Multi-variable type inference failed */
    public BugsnagReactNativeBridge(Client client, Function1<? super MessageEvent, E> function1) {
        this.client = client;
        this.cb = function1;
    }

    @Override // com.bugsnag.android.internal.StateObserver
    public void onStateChange(StateEvent event) {
        MessageEvent messageEvent;
        if (event instanceof StateEvent.UpdateContext) {
            messageEvent = new MessageEvent("ContextUpdate", ((StateEvent.UpdateContext) event).context);
        } else {
            if (event instanceof StateEvent.AddMetadata ? true : event instanceof StateEvent.ClearMetadataSection ? true : event instanceof StateEvent.ClearMetadataValue) {
                messageEvent = new MessageEvent("MetadataUpdate", this.client.getMetadata());
            } else if (event instanceof StateEvent.UpdateUser) {
                StateEvent.UpdateUser updateUser = (StateEvent.UpdateUser) event;
                messageEvent = new MessageEvent("UserUpdate", I.l(new p262qc.n("id", updateUser.user.getId()), new p262qc.n("email", updateUser.user.getEmail()), new p262qc.n("name", updateUser.user.getName())));
            } else if (event instanceof StateEvent.AddFeatureFlag) {
                StateEvent.AddFeatureFlag addFeatureFlag = (StateEvent.AddFeatureFlag) event;
                messageEvent = new MessageEvent("AddFeatureFlag", I.l(new p262qc.n("name", addFeatureFlag.name), new p262qc.n("variant", addFeatureFlag.variant)));
            } else if (event instanceof StateEvent.ClearFeatureFlag) {
                messageEvent = new MessageEvent("ClearFeatureFlag", I.e(new p262qc.n("name", ((StateEvent.ClearFeatureFlag) event).name)));
            } else {
                messageEvent = null;
                if (event instanceof StateEvent.ClearFeatureFlags) {
                    messageEvent = new MessageEvent("ClearFeatureFlag", null);
                }
            }
        }
        if (messageEvent != null) {
            this.cb.invoke(messageEvent);
        }
    }
}
