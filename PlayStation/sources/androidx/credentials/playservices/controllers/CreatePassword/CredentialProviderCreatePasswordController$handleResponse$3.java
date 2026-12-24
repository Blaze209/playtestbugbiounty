package androidx.credentials.playservices.controllers.CreatePassword;

import B0.AbstractC0662c;
import B0.InterfaceC0670k;
import Fc.a;
import app.notifee.core.event.NotificationEvent;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.E;

/* JADX INFO: compiled from: CredentialProviderCreatePasswordController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqc/E;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
final class CredentialProviderCreatePasswordController$handleResponse$3 extends n implements a<E> {
    final /* synthetic */ AbstractC0662c $response;
    final /* synthetic */ CredentialProviderCreatePasswordController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CredentialProviderCreatePasswordController$handleResponse$3(CredentialProviderCreatePasswordController credentialProviderCreatePasswordController, AbstractC0662c abstractC0662c) {
        super(0);
        this.this$0 = credentialProviderCreatePasswordController;
        this.$response = abstractC0662c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderCreatePasswordController this$0, AbstractC0662c response) {
        l.g(this$0, "this$0");
        l.g(response, "$response");
        InterfaceC0670k interfaceC0670k = this$0.callback;
        if (interfaceC0670k == null) {
            l.u("callback");
            interfaceC0670k = null;
        }
        interfaceC0670k.onResult(response);
    }

    @Override // Fc.a
    public /* bridge */ /* synthetic */ E invoke() {
        invoke2();
        return E.f45250a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Executor executor = this.this$0.executor;
        if (executor == null) {
            l.u("executor");
            executor = null;
        }
        final CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = this.this$0;
        final AbstractC0662c abstractC0662c = this.$response;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$handleResponse$3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreatePasswordController$handleResponse$3.invoke$lambda$0(credentialProviderCreatePasswordController, abstractC0662c);
            }
        });
    }
}
