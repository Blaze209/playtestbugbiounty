package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import B0.InterfaceC0670k;
import C0.e;
import app.notifee.core.event.NotificationEvent;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p262qc.E;

/* JADX INFO: compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LC0/e;", "e", "Lqc/E;", "invoke", "(LC0/e;)V", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
final class CredentialProviderCreatePublicKeyCredentialController$handleResponse$2 extends n implements Function1<e, E> {
    final /* synthetic */ CredentialProviderCreatePublicKeyCredentialController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CredentialProviderCreatePublicKeyCredentialController$handleResponse$2(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController) {
        super(1);
        this.this$0 = credentialProviderCreatePublicKeyCredentialController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController this$0, e e10) {
        l.g(this$0, "this$0");
        l.g(e10, "$e");
        InterfaceC0670k interfaceC0670k = this$0.callback;
        if (interfaceC0670k == null) {
            l.u("callback");
            interfaceC0670k = null;
        }
        interfaceC0670k.a(e10);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ E invoke(e eVar) {
        invoke2(eVar);
        return E.f45250a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final e e10) {
        l.g(e10, "e");
        Executor executor = this.this$0.executor;
        if (executor == null) {
            l.u("executor");
            executor = null;
        }
        final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = this.this$0;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$handleResponse$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreatePublicKeyCredentialController$handleResponse$2.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, e10);
            }
        });
    }
}
