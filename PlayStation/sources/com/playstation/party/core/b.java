package com.playstation.party.core;

import android.content.Context;
import com.playstation.party.ForegroundService;
import com.playstation.party.core.nativePartyCore.NativePartyCoreWrapper;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p017ae.C1307g;
import p017ae.C1311i;
import p017ae.C1326p0;
import p017ae.InterfaceC1341x0;
import p017ae.J;
import p017ae.M;
import p215na.C3028c;
import p262qc.E;

/* JADX INFO: compiled from: PartyCore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B3\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0011`\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010!\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b!\u0010\"J;\u0010$\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b$\u0010%JC\u0010'\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b'\u0010(J3\u0010)\u001a\u00020\u001b2\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b)\u0010*J;\u0010,\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b,\u0010%J;\u0010-\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00062\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b-\u0010.J3\u0010/\u001a\u00020\u001b2\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b/\u0010*J3\u00100\u001a\u00020\u001b2\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b0\u0010*J;\u00102\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b2\u0010%J;\u00104\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b4\u0010%J;\u00106\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b6\u0010%J;\u00108\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b8\u0010%J3\u00109\u001a\u00020\u001b2\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b9\u0010*J3\u0010:\u001a\u00020\u001b2\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0011`\u0019H\u0016¢\u0006\u0004\b:\u0010*J;\u0010<\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b<\u0010%J;\u0010>\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b>\u0010%J;\u0010?\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\b?\u0010%J;\u0010A\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\bA\u0010%J;\u0010C\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\bC\u0010%J;\u0010E\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\bE\u0010%J;\u0010G\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\bG\u0010%J;\u0010I\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\bI\u0010%J;\u0010K\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020\u00112\"\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0016¢\u0006\u0004\bK\u0010%J\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0018H\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0018H\u0016¢\u0006\u0004\bQ\u0010PJ\u000f\u0010R\u001a\u00020LH\u0016¢\u0006\u0004\bR\u0010NJ\u0017\u0010T\u001a\u00020\u00182\u0006\u0010S\u001a\u00020\u0011H\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0018H\u0016¢\u0006\u0004\bV\u0010PJ\u001f\u0010Y\u001a\u00020\u00182\u0006\u0010W\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u0011H\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0018H\u0016¢\u0006\u0004\b[\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\\R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010]R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010^R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010_R\u0014\u0010b\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010aR\u0014\u0010e\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010dR\u0014\u0010h\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010gR\u0014\u0010l\u001a\u00020i8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006m"}, d2 = {"Lcom/playstation/party/core/b;", "Lae/M;", "Lcom/playstation/party/core/e;", "Lqa/a;", "Loa/e;", "Lcom/playstation/pushcluster/a;", "Landroid/content/Context;", "appContext", "Lcom/playstation/party/core/f;", "observer", "audioObserver", "Lae/J;", "partyCoreDispatcher", "", "initializeNative", "<init>", "(Landroid/content/Context;Lcom/playstation/party/core/f;Loa/e;Lae/J;Z)V", "", "initialParamJson", "H", "(Ljava/lang/String;)Ljava/lang/String;", "context", "Lkotlin/Function1;", "Lqc/o;", "Lqc/E;", "Lcom/playstation/party/core/CompletionBlock;", "completion", "Lae/x0;", "p", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lae/x0;", "title", "message", "replaceMessage", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lae/x0;", "accountId", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lae/x0;", "platform", "v", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lae/x0;", "i", "(Lkotlin/jvm/functions/Function1;)Lae/x0;", "json", "j", "k", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Lae/x0;", "q", "n", "startWatchingJson", "x", "streamerInfoJson", "e", "audioVolumeJson", "c", "resolutionJson", "s", "g", "u", "memberVolumeJson", "l", "settingJson", "o", "r", "requestShareScreenJson", "h", "sendShareScreenPointerJson", "w", "sendShareScreenReactionJson", "y", "setShareScreenPointerSendingReadyJson", "z", "setShareScreenReactionSendingModeJson", "B", "setShareScreenWatcherInteractionViewableJson", "a", "", "C", "()I", "A", "()V", "d", "t", "deviceJson", "onChangeAudioDevice", "(Ljava/lang/String;)V", "onMicrophoneLost", "eventName", "eventJson", "m", "(Ljava/lang/String;Ljava/lang/String;)V", "onSessionTimeoutTimerExpired", "Landroid/content/Context;", "Lcom/playstation/party/core/f;", "Loa/e;", "Lae/J;", "Lcom/playstation/party/core/nativePartyCore/NativePartyCoreWrapper;", "Lcom/playstation/party/core/nativePartyCore/NativePartyCoreWrapper;", "nativePartyCore", "Loa/i;", "Loa/i;", "audioManagerFacade", "Lsa/e;", "Lsa/e;", "videoCapability", "Lwc/g;", "getCoroutineContext", "()Lwc/g;", "coroutineContext", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements M, com.playstation.party.core.e, p260qa.a, p230oa.e, com.playstation.pushcluster.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final com.playstation.party.core.f observer;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final p230oa.e audioObserver;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final J partyCoreDispatcher;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final NativePartyCoreWrapper nativePartyCore;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final p230oa.i audioManagerFacade;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p290sa.e videoCapability;

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$updatePartySetting$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class A extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29367q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29369v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29370w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        A(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super A> dVar) {
            super(2, dVar);
            this.f29369v = str;
            this.f29370w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new A(this.f29369v, this.f29370w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((A) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29367q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.updatePartySetting(this.f29369v);
                Function1<p262qc.o<E>, E> function1 = this.f29370w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                Function1<p262qc.o<E>, E> function2 = this.f29370w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$updateRoomSessionSetting$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class B extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29371q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29373v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29374w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        B(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super B> dVar) {
            super(2, dVar);
            this.f29373v = str;
            this.f29374w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new B(this.f29373v, this.f29374w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((B) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29371q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.updateRoomSessionSetting(this.f29373v);
                Function1<p262qc.o<E>, E> function1 = this.f29374w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29374w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$updateShareScreenAudioVolume$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class C extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29375q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29377v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29378w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super C> dVar) {
            super(2, dVar);
            this.f29377v = str;
            this.f29378w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new C(this.f29377v, this.f29378w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((C) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29375q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.updateShareScreenAudioVolume(this.f29377v);
                Function1<p262qc.o<E>, E> function1 = this.f29378w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                Function1<p262qc.o<E>, E> function2 = this.f29378w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: renamed from: com.playstation.party.core.b$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PartyCore.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/playstation/party/core/b$a", "Lcom/google/gson/reflect/a;", "", "", "", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C2081a extends com.google.gson.reflect.a<Map<String, ? extends Object>> {
        C2081a() {
        }
    }

    /* JADX INFO: renamed from: com.playstation.party.core.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$createJoinSession$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0354b extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29379q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29381v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<String>, E> f29382w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0354b(String str, Function1<? super p262qc.o<String>, E> function1, p352wc.d<? super C0354b> dVar) {
            super(2, dVar);
            this.f29381v = str;
            this.f29382w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new C0354b(this.f29381v, this.f29382w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((C0354b) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29379q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.createJoinSession(b.this.H(this.f29381v), this.f29382w);
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<String>, E> function1 = this.f29382w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: renamed from: com.playstation.party.core.b$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$getSupportedMaxResolution$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class C2082c extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29383q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<String>, E> f29385v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C2082c(Function1<? super p262qc.o<String>, E> function1, p352wc.d<? super C2082c> dVar) {
            super(2, dVar);
            this.f29385v = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new C2082c(this.f29385v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((C2082c) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29383q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                sa.e.a aVarC = b.this.videoCapability.c();
                Function1<p262qc.o<String>, E> function1 = this.f29385v;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(aVarC.toString())));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<String>, E> function2 = this.f29385v;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$kickOutFromRoomSession$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29386q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29388v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29389w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super d> dVar) {
            super(2, dVar);
            this.f29388v = str;
            this.f29389w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new d(this.f29388v, this.f29389w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((d) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29386q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.kickOutFromRoomSession(this.f29388v);
                Function1<p262qc.o<E>, E> function1 = this.f29389w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29389w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$leaveSession$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29390q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29392v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super e> dVar) {
            super(2, dVar);
            this.f29392v = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new e(this.f29392v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((e) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29390q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.leaveSession(this.f29392v);
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function1 = this.f29392v;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$notifyFreeCommunicationFlagOff$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29393q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29395v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super f> dVar) {
            super(2, dVar);
            this.f29395v = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new f(this.f29395v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((f) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29393q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.notifyFreeCommunicationFlagOff();
                Function1<p262qc.o<E>, E> function1 = this.f29395v;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29395v;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$notifyNetworkInterfaceChange$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29396q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29398v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super g> dVar) {
            super(2, dVar);
            this.f29398v = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new g(this.f29398v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((g) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29396q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.notifyNetworkInterfaceChange();
                Function1<p262qc.o<E>, E> function1 = this.f29398v;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29398v;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$onChangeKeepAliveStatusTypeToIdle$1", f = "PartyCore.kt", l = {378}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "", "<anonymous>", "(Lae/M;)I"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super Integer>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29399q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f29400u;

        h(p352wc.d<? super h> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new h(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super Integer> dVar) {
            return ((h) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            int i10;
            Object objE = p367xc.b.e();
            int i11 = this.f29400u;
            try {
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f29399q;
                    try {
                        p262qc.p.b(obj);
                    } catch (Exception unused) {
                        C3028c.f40820a.j("changeKeepAliveStatusType() failed but ignored.");
                    }
                    return kotlin.coroutines.jvm.internal.b.b(i10);
                }
                p262qc.p.b(obj);
                p365xa.z zVar = p365xa.z.f49604a;
                zVar.Z(xa.z.c.IDLE);
                try {
                    p063db.j jVar = p063db.j.IDLE;
                    this.f29399q = 0;
                    this.f29400u = 1;
                    if (zVar.C(jVar, this) == objE) {
                        return objE;
                    }
                    i10 = 0;
                    return kotlin.coroutines.jvm.internal.b.b(i10);
                } catch (Exception unused2) {
                    i10 = 0;
                    C3028c.f40820a.j("changeKeepAliveStatusType() failed but ignored.");
                }
                C3028c.f40820a.j("changeKeepAliveStatusType() failed but ignored.");
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                i10 = -1000;
            }
            return kotlin.coroutines.jvm.internal.b.b(i10);
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$onChangeKeepAliveStatusTypeToVoiceChat$1", f = "PartyCore.kt", l = {346, 352, 354}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "", "<anonymous>", "(Lae/M;)I"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super Integer>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29401q;

        i(p352wc.d<? super i> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new i(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super Integer> dVar) {
            return ((i) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x006f  */
        /* JADX WARN: Code duplicated, block: B:34:0x007b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x0088 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            InitialParam companion;
            String accountId;
            p365xa.z zVar;
            p365xa.z zVar2;
            p063db.j jVar;
            Object objE = p367xc.b.e();
            int i10 = this.f29401q;
            try {
                try {
                    if (i10 == 0) {
                        p262qc.p.b(obj);
                        p365xa.z zVar3 = p365xa.z.f49604a;
                        zVar3.Z(xa.z.c.PARTY);
                        if (zVar3.G() != 1) {
                            C3028c.f40820a.a("Restart PushCluster");
                            this.f29401q = 1;
                            if (zVar3.p0(this) == objE) {
                                return objE;
                            }
                            companion = InitialParam.INSTANCE.getInstance();
                            if (companion != null) {
                                accountId = "";
                            } else {
                                accountId = "";
                            }
                            zVar = p365xa.z.f49604a;
                            this.f29401q = 2;
                            if (zVar.a0(accountId, this) == objE) {
                                return objE;
                            }
                        }
                        zVar2 = p365xa.z.f49604a;
                        jVar = p063db.j.VOICE_CHAT;
                        this.f29401q = 3;
                        if (zVar2.C(jVar, this) == objE) {
                            return objE;
                        }
                    } else if (i10 == 1) {
                        p262qc.p.b(obj);
                        companion = InitialParam.INSTANCE.getInstance();
                        if (companion != null || (accountId = companion.getAccountId()) == null) {
                            accountId = "";
                        }
                        zVar = p365xa.z.f49604a;
                        this.f29401q = 2;
                        if (zVar.a0(accountId, this) == objE) {
                            return objE;
                        }
                        zVar2 = p365xa.z.f49604a;
                        jVar = p063db.j.VOICE_CHAT;
                        this.f29401q = 3;
                        if (zVar2.C(jVar, this) == objE) {
                            return objE;
                        }
                    } else if (i10 == 2) {
                        p262qc.p.b(obj);
                        zVar2 = p365xa.z.f49604a;
                        jVar = p063db.j.VOICE_CHAT;
                        this.f29401q = 3;
                        if (zVar2.C(jVar, this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p262qc.p.b(obj);
                    }
                } catch (Exception e10) {
                    C3028c.f40820a.a("PushCluster.stop() failed but ignored. " + e10);
                }
                return kotlin.coroutines.jvm.internal.b.b(0);
            } catch (Exception e11) {
                C3028c.f40820a.d(e11);
                return kotlin.coroutines.jvm.internal.b.b(-1000);
            }
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$onMicrophoneLost$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29402q;

        j(p352wc.d<? super j> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new j(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((j) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29402q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.onMicrophoneLost();
            } catch (Exception e10) {
                C3028c.f40820a.a(String.valueOf(e10));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$onSessionTimeoutTimerExpired$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29404q;

        k(p352wc.d<? super k> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new k(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((k) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29404q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.notifySessionTimeout();
            } catch (Exception e10) {
                C3028c.f40820a.a(String.valueOf(e10));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$requestBlockListUpdate$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29406q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29408v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super l> dVar) {
            super(2, dVar);
            this.f29408v = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new l(this.f29408v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((l) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29406q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.requestBlockListUpdate();
                Function1<p262qc.o<E>, E> function1 = this.f29408v;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                Function1<p262qc.o<E>, E> function2 = this.f29408v;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$requestShareScreen$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class m extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29409q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29411v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29412w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        m(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super m> dVar) {
            super(2, dVar);
            this.f29411v = str;
            this.f29412w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new m(this.f29411v, this.f29412w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((m) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29409q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.requestShareScreen(this.f29411v);
                Function1<p262qc.o<E>, E> function1 = this.f29412w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29412w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$sendShareScreenPointer$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class n extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29413q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29415v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29416w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super n> dVar) {
            super(2, dVar);
            this.f29415v = str;
            this.f29416w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new n(this.f29415v, this.f29416w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((n) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29413q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.sendShareScreenPointer(this.f29415v);
                Function1<p262qc.o<E>, E> function1 = this.f29416w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29416w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$sendShareScreenReaction$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class o extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29417q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29419v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29420w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        o(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super o> dVar) {
            super(2, dVar);
            this.f29419v = str;
            this.f29420w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new o(this.f29419v, this.f29420w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((o) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29417q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.sendShareScreenReaction(this.f29419v);
                Function1<p262qc.o<E>, E> function1 = this.f29420w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29420w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$setMemberVolume$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class p extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29421q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29423v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29424w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        p(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super p> dVar) {
            super(2, dVar);
            this.f29423v = str;
            this.f29424w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new p(this.f29423v, this.f29424w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((p) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29421q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.setMemberVolume(this.f29423v);
                Function1<p262qc.o<E>, E> function1 = this.f29424w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29424w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$setShareScreenPointerSendingReady$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class q extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29425q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29427v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29428w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        q(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super q> dVar) {
            super(2, dVar);
            this.f29427v = str;
            this.f29428w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new q(this.f29427v, this.f29428w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((q) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29425q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.setShareScreenPointerSendingReady(this.f29427v);
                Function1<p262qc.o<E>, E> function1 = this.f29428w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29428w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$setShareScreenReactionSendingMode$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class r extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29429q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29431v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29432w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        r(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super r> dVar) {
            super(2, dVar);
            this.f29431v = str;
            this.f29432w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new r(this.f29431v, this.f29432w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((r) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29429q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.setShareScreenReactionSendingMode(this.f29431v);
                Function1<p262qc.o<E>, E> function1 = this.f29432w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29432w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$setShareScreenWatcherInteractionViewable$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class s extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29433q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29435v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29436w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        s(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super s> dVar) {
            super(2, dVar);
            this.f29435v = str;
            this.f29436w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new s(this.f29435v, this.f29436w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((s) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29433q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.setShareScreenWatcherInteractionViewable(this.f29435v);
                Function1<p262qc.o<E>, E> function1 = this.f29436w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29436w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$setWatchMaxResolution$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class t extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29437q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29439v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29440w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        t(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super t> dVar) {
            super(2, dVar);
            this.f29439v = str;
            this.f29440w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new t(this.f29439v, this.f29440w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((t) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29437q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.setWatchMaxResolution(this.f29439v);
                Function1<p262qc.o<E>, E> function1 = this.f29440w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                C3028c.f40820a.d(e10);
                Function1<p262qc.o<E>, E> function2 = this.f29440w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$startForegroundService$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class u extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29441q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29443v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f29444w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f29445x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29446y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        u(String str, String str2, String str3, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super u> dVar) {
            super(2, dVar);
            this.f29443v = str;
            this.f29444w = str2;
            this.f29445x = str3;
            this.f29446y = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new u(this.f29443v, this.f29444w, this.f29445x, this.f29446y, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((u) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29441q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            ForegroundService.INSTANCE.a(b.this.appContext, this.f29443v, this.f29444w, this.f29445x);
            Function1<p262qc.o<E>, E> function1 = this.f29446y;
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            E e10 = E.f45250a;
            function1.invoke(p262qc.o.a(p262qc.o.b(e10)));
            return e10;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$startWatchingShareScreen$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class v extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29447q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29449v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29450w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        v(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super v> dVar) {
            super(2, dVar);
            this.f29449v = str;
            this.f29450w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new v(this.f29449v, this.f29450w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((v) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29447q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.startWatchingShareScreen(this.f29449v);
                Function1<p262qc.o<E>, E> function1 = this.f29450w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                Function1<p262qc.o<E>, E> function2 = this.f29450w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$stopWatchingShareScreen$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class w extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29451q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29453v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29454w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        w(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super w> dVar) {
            super(2, dVar);
            this.f29453v = str;
            this.f29454w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new w(this.f29453v, this.f29454w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((w) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29451q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.stopWatchingShareScreen(this.f29453v);
                Function1<p262qc.o<E>, E> function1 = this.f29454w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                Function1<p262qc.o<E>, E> function2 = this.f29454w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$toggleMemberMute$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class x extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29455q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29457v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f29458w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29459x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        x(String str, String str2, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super x> dVar) {
            super(2, dVar);
            this.f29457v = str;
            this.f29458w = str2;
            this.f29459x = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new x(this.f29457v, this.f29458w, this.f29459x, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((x) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29455q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.toggleMemberMute(this.f29457v, this.f29458w);
                Function1<p262qc.o<E>, E> function1 = this.f29459x;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                Function1<p262qc.o<E>, E> function2 = this.f29459x;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$toggleMicMute$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class y extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29460q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29462v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29463w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        y(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super y> dVar) {
            super(2, dVar);
            this.f29462v = str;
            this.f29463w = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return b.this.new y(this.f29462v, this.f29463w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((y) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29460q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            try {
                b.this.nativePartyCore.toggleMicMute(this.f29462v);
                Function1<p262qc.o<E>, E> function1 = this.f29463w;
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                function1.invoke(p262qc.o.a(p262qc.o.b(E.f45250a)));
            } catch (Exception e10) {
                Function1<p262qc.o<E>, E> function2 = this.f29463w;
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                function2.invoke(p262qc.o.a(p262qc.o.b(p262qc.p.a(e10))));
            }
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: PartyCore.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.PartyCore$toggleSpeaker$1", f = "PartyCore.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class z extends kotlin.coroutines.jvm.internal.l implements Fc.o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29464q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29465u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        z(Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super z> dVar) {
            super(2, dVar);
            this.f29465u = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new z(this.f29465u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((z) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws InterruptedException {
            p367xc.b.e();
            if (this.f29464q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p262qc.p.b(obj);
            p230oa.d.f41723a.E();
            Function1<p262qc.o<E>, E> function1 = this.f29465u;
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            E e10 = E.f45250a;
            function1.invoke(p262qc.o.a(p262qc.o.b(e10)));
            return e10;
        }
    }

    public b(Context appContext, com.playstation.party.core.f observer, p230oa.e audioObserver, J partyCoreDispatcher, boolean z10) throws InterruptedException {
        kotlin.jvm.internal.l.g(appContext, "appContext");
        kotlin.jvm.internal.l.g(observer, "observer");
        kotlin.jvm.internal.l.g(audioObserver, "audioObserver");
        kotlin.jvm.internal.l.g(partyCoreDispatcher, "partyCoreDispatcher");
        this.appContext = appContext;
        this.observer = observer;
        this.audioObserver = audioObserver;
        this.partyCoreDispatcher = partyCoreDispatcher;
        this.nativePartyCore = new NativePartyCoreWrapper(this, partyCoreDispatcher, z10);
        p230oa.i iVar = new p230oa.i(appContext);
        this.audioManagerFacade = iVar;
        this.videoCapability = new p290sa.e(appContext);
        p230oa.d dVar = p230oa.d.f41723a;
        dVar.B(appContext);
        dVar.A(iVar);
        p365xa.z.f49604a.A(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String H(String initialParamJson) {
        Object objK = new com.google.gson.f().k(initialParamJson, new C2081a().getType());
        kotlin.jvm.internal.l.f(objK, "fromJson(...)");
        Map map = (Map) objK;
        map.put("shareScreenMetrics", this.videoCapability.a());
        String strS = new com.google.gson.f().s(map);
        kotlin.jvm.internal.l.f(strS, "toJson(...)");
        return strS;
    }

    @Override // p260qa.a
    public void A() throws InterruptedException {
        p230oa.d.f41723a.d(this, true);
        this.audioManagerFacade.f();
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 B(String setShareScreenReactionSendingModeJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(setShareScreenReactionSendingModeJson, "setShareScreenReactionSendingModeJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new r(setShareScreenReactionSendingModeJson, completion, null), 3, null);
    }

    @Override // p260qa.a
    public int C() {
        return ((Number) C1307g.e(getCoroutineContext(), new i(null))).intValue();
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 a(String setShareScreenWatcherInteractionViewableJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(setShareScreenWatcherInteractionViewableJson, "setShareScreenWatcherInteractionViewableJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new s(setShareScreenWatcherInteractionViewableJson, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 b(String accountId, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(accountId, "accountId");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new y(accountId, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 c(String audioVolumeJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(audioVolumeJson, "audioVolumeJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new C(audioVolumeJson, completion, null), 3, null);
    }

    @Override // p260qa.a
    public void d() {
        this.audioManagerFacade.a();
        p230oa.d.f41723a.x(this);
        ForegroundService.INSTANCE.b(this.appContext);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 e(String streamerInfoJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(streamerInfoJson, "streamerInfoJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new w(streamerInfoJson, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 f(String title, String message, String replaceMessage, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(title, "title");
        kotlin.jvm.internal.l.g(message, "message");
        kotlin.jvm.internal.l.g(replaceMessage, "replaceMessage");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new u(title, message, replaceMessage, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 g(Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new g(completion, null), 3, null);
    }

    @Override // p017ae.M
    public p352wc.g getCoroutineContext() {
        return this.partyCoreDispatcher;
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 h(String requestShareScreenJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(requestShareScreenJson, "requestShareScreenJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new m(requestShareScreenJson, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 i(Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new l(completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 j(String json, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new A(json, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 k(Context context, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new z(completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 l(String memberVolumeJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(memberVolumeJson, "memberVolumeJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new p(memberVolumeJson, completion, null), 3, null);
    }

    @Override // p260qa.a
    public void m(String eventName, String eventJson) {
        kotlin.jvm.internal.l.g(eventName, "eventName");
        kotlin.jvm.internal.l.g(eventJson, "eventJson");
        this.observer.m(eventName, eventJson);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 n(Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new f(completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 o(String settingJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(settingJson, "settingJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new B(settingJson, completion, null), 3, null);
    }

    @Override // p230oa.e
    public void onChangeAudioDevice(String deviceJson) {
        kotlin.jvm.internal.l.g(deviceJson, "deviceJson");
        this.audioObserver.onChangeAudioDevice(deviceJson);
    }

    @Override // com.playstation.pushcluster.a
    public void onConnectionStatusChanged() {
        com.playstation.pushcluster.a.C0356a.a(this);
    }

    @Override // p230oa.e
    public void onMicrophoneLost() {
        C1311i.d(this, null, null, new j(null), 3, null);
    }

    @Override // com.playstation.pushcluster.a
    public void onSessionTimeoutTimerExpired() {
        C1311i.d(this, null, null, new k(null), 3, null);
    }

    @Override // com.playstation.pushcluster.a
    public void onWebSocketMessageReceived(String str) {
        com.playstation.pushcluster.a.C0356a.c(this, str);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 p(Context context, String initialParamJson, Function1<? super p262qc.o<String>, E> completion) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(initialParamJson, "initialParamJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new C0354b(initialParamJson, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 q(Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new e(completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 r(String accountId, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(accountId, "accountId");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new d(accountId, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 s(String resolutionJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(resolutionJson, "resolutionJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new t(resolutionJson, completion, null), 3, null);
    }

    @Override // p260qa.a
    public int t() {
        return ((Number) C1307g.e(getCoroutineContext(), new h(null))).intValue();
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 u(Function1<? super p262qc.o<String>, E> completion) {
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new C2082c(completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 v(String accountId, String platform, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(accountId, "accountId");
        kotlin.jvm.internal.l.g(platform, "platform");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new x(accountId, platform, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 w(String sendShareScreenPointerJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(sendShareScreenPointerJson, "sendShareScreenPointerJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new n(sendShareScreenPointerJson, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 x(String startWatchingJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(startWatchingJson, "startWatchingJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new v(startWatchingJson, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 y(String sendShareScreenReactionJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(sendShareScreenReactionJson, "sendShareScreenReactionJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new o(sendShareScreenReactionJson, completion, null), 3, null);
    }

    @Override // com.playstation.party.core.e
    public InterfaceC1341x0 z(String setShareScreenPointerSendingReadyJson, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(setShareScreenPointerSendingReadyJson, "setShareScreenPointerSendingReadyJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        return C1311i.d(this, null, null, new q(setShareScreenPointerSendingReadyJson, completion, null), 3, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ b(Context context, com.playstation.party.core.f fVar, p230oa.e eVar, J j10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 8) != 0) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            j10 = C1326p0.c(executorServiceNewSingleThreadExecutor);
        }
        this(context, fVar, eVar, j10, (i10 & 16) != 0 ? true : z10);
    }
}
