package androidx.credentials.playservices.controllers;

import C0.e;
import Fc.a;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.n;
import p262qc.E;

/* JADX INFO: compiled from: CredentialProviderController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u0000\"\b\b\u0003\u0010\u0004*\u00020\u0000\"\b\b\u0004\u0010\u0005*\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "T1", "T2", "R2", "R1", "E1", "Lqc/E;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
final class CredentialProviderController$Companion$maybeReportErrorResultCodeCreate$1 extends n implements a<E> {
    final /* synthetic */ C<e> $exception;
    final /* synthetic */ Function1<e, E> $onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CredentialProviderController$Companion$maybeReportErrorResultCodeCreate$1(Function1<? super e, E> function1, C<e> c10) {
        super(0);
        this.$onError = function1;
        this.$exception = c10;
    }

    @Override // Fc.a
    public /* bridge */ /* synthetic */ E invoke() {
        invoke2();
        return E.f45250a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$onError.invoke(this.$exception.f38641q);
    }
}
