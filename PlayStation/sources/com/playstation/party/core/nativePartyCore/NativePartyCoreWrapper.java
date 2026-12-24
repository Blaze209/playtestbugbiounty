package com.playstation.party.core.nativePartyCore;

import Fc.o;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p017ae.C1311i;
import p017ae.J;
import p017ae.M;
import p215na.C3028c;
import p262qc.E;
import p262qc.p;

/* JADX INFO: compiled from: NativePartyCoreWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bl\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\r`\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0016\u001a\u00020\n2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\u0011`\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\fJ\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u001aJ\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\u001aJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\u001aJ\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010\u001aJ\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010\u001aJ\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u0010\u001aJ\u0017\u00100\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u0010\u001aJ\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u0010\u001aJ\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u0010\u001aJ\u0017\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020\rH\u0002¢\u0006\u0004\b6\u0010\u001aJ\u0017\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020\rH\u0002¢\u0006\u0004\b8\u0010\u001aJ\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b:\u0010\u001aJ\u0017\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010\u001aJ\u0010\u0010=\u001a\u00020\nH\u0086 ¢\u0006\u0004\b=\u0010\fJ<\u0010>\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\r`\u0012H\u0086 ¢\u0006\u0004\b>\u0010\u0015J4\u0010?\u001a\u00020\n2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\u0011`\u0012H\u0086 ¢\u0006\u0004\b?\u0010\u0017J\u0018\u0010@\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\rH\u0086 ¢\u0006\u0004\b@\u0010\u001aJ \u0010A\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0086 ¢\u0006\u0004\bA\u0010\u001dJ\u0010\u0010B\u001a\u00020\nH\u0086 ¢\u0006\u0004\bB\u0010\fJ\u0018\u0010C\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0086 ¢\u0006\u0004\bC\u0010\u001aJ\u0010\u0010D\u001a\u00020\nH\u0086 ¢\u0006\u0004\bD\u0010\fJ\u0010\u0010E\u001a\u00020\nH\u0086 ¢\u0006\u0004\bE\u0010\fJ\u0010\u0010F\u001a\u00020\nH\u0086 ¢\u0006\u0004\bF\u0010\fJ\u0010\u0010G\u001a\u00020\nH\u0086 ¢\u0006\u0004\bG\u0010\fJ\u0018\u0010H\u001a\u00020\n2\u0006\u0010$\u001a\u00020\rH\u0086 ¢\u0006\u0004\bH\u0010\u001aJ\u0018\u0010I\u001a\u00020\n2\u0006\u0010&\u001a\u00020\rH\u0086 ¢\u0006\u0004\bI\u0010\u001aJ\u0018\u0010J\u001a\u00020\n2\u0006\u0010(\u001a\u00020\rH\u0086 ¢\u0006\u0004\bJ\u0010\u001aJ\u0018\u0010K\u001a\u00020\n2\u0006\u0010*\u001a\u00020\rH\u0086 ¢\u0006\u0004\bK\u0010\u001aJ\u0018\u0010L\u001a\u00020\n2\u0006\u0010,\u001a\u00020\rH\u0086 ¢\u0006\u0004\bL\u0010\u001aJ\u0018\u0010M\u001a\u00020\n2\u0006\u0010.\u001a\u00020\rH\u0086 ¢\u0006\u0004\bM\u0010\u001aJ\u0018\u0010N\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\rH\u0086 ¢\u0006\u0004\bN\u0010\u001aJ\u0018\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020\rH\u0086 ¢\u0006\u0004\bP\u0010\u001aJ\u0018\u0010Q\u001a\u00020\n2\u0006\u00103\u001a\u00020\rH\u0086 ¢\u0006\u0004\bQ\u0010\u001aJ\u0018\u0010R\u001a\u00020\n2\u0006\u00105\u001a\u00020\rH\u0086 ¢\u0006\u0004\bR\u0010\u001aJ\u0018\u0010S\u001a\u00020\n2\u0006\u00107\u001a\u00020\rH\u0086 ¢\u0006\u0004\bS\u0010\u001aJ\u0018\u0010T\u001a\u00020\n2\u0006\u00109\u001a\u00020\rH\u0086 ¢\u0006\u0004\bT\u0010\u001aJ\u0018\u0010U\u001a\u00020\n2\u0006\u0010;\u001a\u00020\rH\u0086 ¢\u0006\u0004\bU\u0010\u001aJ9\u0010V\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\r`\u0012¢\u0006\u0004\bV\u0010\u0015J\u0015\u0010W\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\bW\u0010XJ\u001d\u0010Y\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u0011¢\u0006\u0004\b[\u0010\\J\u0015\u0010]\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b]\u0010XJ1\u0010^\u001a\u00020\u00112\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\u0011`\u0012¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020\u0011¢\u0006\u0004\b`\u0010\\J\r\u0010a\u001a\u00020\u0011¢\u0006\u0004\ba\u0010\\J\r\u0010b\u001a\u00020\u0011¢\u0006\u0004\bb\u0010\\J\u0015\u0010c\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\r¢\u0006\u0004\bc\u0010XJ\u0015\u0010d\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\r¢\u0006\u0004\bd\u0010XJ\u0015\u0010e\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\r¢\u0006\u0004\be\u0010XJ\u0015\u0010f\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\r¢\u0006\u0004\bf\u0010XJ\u0015\u0010g\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\r¢\u0006\u0004\bg\u0010XJ\u0015\u0010h\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\r¢\u0006\u0004\bh\u0010XJ\u0015\u0010i\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\bi\u0010XJ\u0015\u0010O\u001a\u00020\u00112\u0006\u00101\u001a\u00020\r¢\u0006\u0004\bO\u0010XJ\u0015\u0010j\u001a\u00020\u00112\u0006\u00103\u001a\u00020\r¢\u0006\u0004\bj\u0010XJ\u0015\u0010k\u001a\u00020\u00112\u0006\u00105\u001a\u00020\r¢\u0006\u0004\bk\u0010XJ\u0015\u0010l\u001a\u00020\u00112\u0006\u00107\u001a\u00020\r¢\u0006\u0004\bl\u0010XJ\u0015\u0010m\u001a\u00020\u00112\u0006\u00109\u001a\u00020\r¢\u0006\u0004\bm\u0010XJ\u0015\u0010n\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\r¢\u0006\u0004\bn\u0010XJ\r\u0010o\u001a\u00020\u0011¢\u0006\u0004\bo\u0010\\J9\u0010p\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\r`\u0012¢\u0006\u0004\bp\u0010qJ9\u0010s\u001a\u00020\u00112\u0006\u0010r\u001a\u00020\r2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\r`\u0012¢\u0006\u0004\bs\u0010qJ\r\u0010t\u001a\u00020\n¢\u0006\u0004\bt\u0010\fJ\r\u0010u\u001a\u00020\u0011¢\u0006\u0004\bu\u0010\\J\r\u0010v\u001a\u00020\u0011¢\u0006\u0004\bv\u0010\\J\r\u0010w\u001a\u00020\n¢\u0006\u0004\bw\u0010\fJ9\u0010x\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\u0011`\u0012¢\u0006\u0004\bx\u0010qJ9\u0010y\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\"\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\b\u0012\u0004\u0012\u00020\u0011`\u0012¢\u0006\u0004\by\u0010qJ\u001d\u0010|\u001a\u00020\u00112\u0006\u0010z\u001a\u00020\r2\u0006\u0010{\u001a\u00020\r¢\u0006\u0004\b|\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010}R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010~R\u0017\u0010\u0082\u0001\u001a\u00020\u007f8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/playstation/party/core/nativePartyCore/NativePartyCoreWrapper;", "Lae/M;", "Lqa/a;", "observer", "Lae/J;", "dispatcher", "", "initializeNative", "<init>", "(Lqa/a;Lae/J;Z)V", "", "callNativeInitialize", "()I", "", "json", "Lkotlin/Function1;", "Lqc/o;", "Lqc/E;", "Lcom/playstation/party/core/CompletionBlock;", "completion", "callNativeCreateJoinSession", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)I", "callNativeLeaveSession", "(Lkotlin/jvm/functions/Function1;)I", "accountId", "callNativeToggleMicMute", "(Ljava/lang/String;)I", "platform", "callNativeToggleMemberMute", "(Ljava/lang/String;Ljava/lang/String;)I", "callNativeRequestBlockListUpdate", "callNativeUpdatePartySetting", "callNativeNotifyFreeCommunicationFlagOff", "callNativeNotifySessionTimeout", "callNativeOnMicrophoneLost", "callNativeNotifyNetworkInterfaceChange", "startWatchingJson", "callNativeStartWatchingShareScreen", "streamerInfoJson", "callNativeStopWatchingShareScreen", "audioVolumeJson", "callNativeUpdateShareScreenAudioVolume", "resolutionJson", "callNativeSetWatchMaxResolution", "memberVolumeJson", "callNativeSetMemberVolume", "settingJson", "callNativeUpdateRoomSessionSetting", "callNativeKickOutFromRoomSession", "requestShareScreenJson", "callNativeRequestShareScreen", "sendShareScreenPointerJson", "callNativeSendShareScreenPointer", "sendShareScreenReactionJson", "callNativeSendShareScreenReaction", "setShareScreenPointerSendingReadyJson", "callNativeSetShareScreenPointerSendingReady", "setShareScreenReactionSendingModeJson", "callNativeSetShareScreenReactionSendingMode", "setShareScreenWatcherInteractionViewableJson", "callNativeSetShareScreenWatcherInteractionViewable", "nativeInitialize", "nativeCreateJoinSession", "nativeLeaveSession", "nativeToggleMicMute", "nativeToggleMemberMute", "nativeRequestBlockListUpdate", "nativeUpdatePartySetting", "nativeNotifyFreeCommunicationFlagOff", "nativeNotifySessionTimeout", "nativeOnMicrophoneLost", "nativeNotifyNetworkInterfaceChange", "nativeStartWatchingShareScreen", "nativeStopWatchingShareScreen", "nativeUpdateShareScreenAudioVolume", "nativeSetWatchMaxResolution", "nativeSetMemberVolume", "nativeUpdateRoomSessionSetting", "nativeKickOutFromRoomSession", "requestShareScreen", "nativeRequestShareScreen", "nativeSendShareScreenPointer", "nativeSendShareScreenReaction", "nativeSetShareScreenPointerSendingReady", "nativeSetShareScreenReactionSendingMode", "nativeSetShareScreenWatcherInteractionViewable", "createJoinSession", "toggleMicMute", "(Ljava/lang/String;)V", "toggleMemberMute", "(Ljava/lang/String;Ljava/lang/String;)V", "requestBlockListUpdate", "()V", "updatePartySetting", "leaveSession", "(Lkotlin/jvm/functions/Function1;)V", "notifyFreeCommunicationFlagOff", "notifyNetworkInterfaceChange", "notifySessionTimeout", "startWatchingShareScreen", "stopWatchingShareScreen", "updateShareScreenAudioVolume", "setWatchMaxResolution", "setMemberVolume", "updateRoomSessionSetting", "kickOutFromRoomSession", "sendShareScreenPointer", "sendShareScreenReaction", "setShareScreenPointerSendingReady", "setShareScreenReactionSendingMode", "setShareScreenWatcherInteractionViewable", "onMicrophoneLost", "onJoinSessionSuccess", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "userInfoJson", "onJoinSessionFailure", "onChangeKeepAliveStatusTypeToVoiceChat", "onFinishJoining", "onFinishLeaving", "onChangeKeepAliveStatusTypeToIdle", "onLeaveSessionSuccess", "onLeaveSessionFailure", "eventName", "eventJson", "onNotifyPartyCoreEvent", "Lqa/a;", "Lae/J;", "Lwc/g;", "getCoroutineContext", "()Lwc/g;", "coroutineContext", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NativePartyCoreWrapper implements M {
    private final J dispatcher;
    private final p260qa.a observer;

    /* JADX INFO: compiled from: NativePartyCoreWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.nativePartyCore.NativePartyCoreWrapper$onFinishJoining$1", f = "NativePartyCoreWrapper.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29481q;

        a(p352wc.d<? super a> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return NativePartyCoreWrapper.this.new a(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((a) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29481q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            NativePartyCoreWrapper.this.observer.A();
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: NativePartyCoreWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.nativePartyCore.NativePartyCoreWrapper$onFinishLeaving$1", f = "NativePartyCoreWrapper.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29483q;

        b(p352wc.d<? super b> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return NativePartyCoreWrapper.this.new b(dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((b) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29483q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            NativePartyCoreWrapper.this.observer.d();
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: NativePartyCoreWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.nativePartyCore.NativePartyCoreWrapper$onJoinSessionFailure$1", f = "NativePartyCoreWrapper.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29485q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f29486u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<String>, E> f29487v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(String str, Function1<? super p262qc.o<String>, E> function1, p352wc.d<? super c> dVar) {
            super(2, dVar);
            this.f29486u = str;
            this.f29487v = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new c(this.f29486u, this.f29487v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((c) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29485q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            p260qa.b bVar = new p260qa.b("CREATE_JOIN_SESSION_FAILURE", "createJoinSession failed.", this.f29486u);
            Function1<p262qc.o<String>, E> function1 = this.f29487v;
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            function1.invoke(p262qc.o.a(p262qc.o.b(p.a(bVar))));
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: NativePartyCoreWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.nativePartyCore.NativePartyCoreWrapper$onJoinSessionSuccess$1", f = "NativePartyCoreWrapper.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29488q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<String>, E> f29489u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29490v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super p262qc.o<String>, E> function1, String str, p352wc.d<? super d> dVar) {
            super(2, dVar);
            this.f29489u = function1;
            this.f29490v = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new d(this.f29489u, this.f29490v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((d) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29488q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            Function1<p262qc.o<String>, E> function1 = this.f29489u;
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            function1.invoke(p262qc.o.a(p262qc.o.b(this.f29490v)));
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: NativePartyCoreWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.nativePartyCore.NativePartyCoreWrapper$onLeaveSessionFailure$1", f = "NativePartyCoreWrapper.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29491q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f29492u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29493v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(String str, Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super e> dVar) {
            super(2, dVar);
            this.f29492u = str;
            this.f29493v = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new e(this.f29492u, this.f29493v, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((e) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29491q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            p260qa.b bVar = new p260qa.b("LEAVE_SESSION_FAILURE", "LeaveSession failed.", this.f29492u);
            Function1<p262qc.o<E>, E> function1 = this.f29493v;
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            function1.invoke(p262qc.o.a(p262qc.o.b(p.a(bVar))));
            return E.f45250a;
        }
    }

    /* JADX INFO: compiled from: NativePartyCoreWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.nativePartyCore.NativePartyCoreWrapper$onLeaveSessionSuccess$1", f = "NativePartyCoreWrapper.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29494q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function1<p262qc.o<E>, E> f29495u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super p262qc.o<E>, E> function1, p352wc.d<? super f> dVar) {
            super(2, dVar);
            this.f29495u = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new f(this.f29495u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((f) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29494q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            Function1<p262qc.o<E>, E> function1 = this.f29495u;
            p262qc.o.Companion companion = p262qc.o.INSTANCE;
            E e10 = E.f45250a;
            function1.invoke(p262qc.o.a(p262qc.o.b(e10)));
            return e10;
        }
    }

    /* JADX INFO: compiled from: NativePartyCoreWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.playstation.party.core.nativePartyCore.NativePartyCoreWrapper$onNotifyPartyCoreEvent$1", f = "NativePartyCoreWrapper.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lqc/E;", "<anonymous>", "(Lae/M;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends l implements o<M, p352wc.d<? super E>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f29496q;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29498v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f29499w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, String str2, p352wc.d<? super g> dVar) {
            super(2, dVar);
            this.f29498v = str;
            this.f29499w = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return NativePartyCoreWrapper.this.new g(this.f29498v, this.f29499w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super E> dVar) {
            return ((g) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f29496q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            NativePartyCoreWrapper.this.observer.m(this.f29498v, this.f29499w);
            return E.f45250a;
        }
    }

    public NativePartyCoreWrapper(p260qa.a observer, J dispatcher, boolean z10) {
        kotlin.jvm.internal.l.g(observer, "observer");
        kotlin.jvm.internal.l.g(dispatcher, "dispatcher");
        this.observer = observer;
        this.dispatcher = dispatcher;
        if (z10) {
            System.loadLibrary("partycore");
            int iCallNativeInitialize = callNativeInitialize();
            C3028c.f40820a.a("callNativeInitialize result = " + iCallNativeInitialize);
        }
    }

    private final int callNativeCreateJoinSession(String json, Function1<? super p262qc.o<String>, E> completion) {
        return nativeCreateJoinSession(json, completion);
    }

    private final int callNativeInitialize() {
        return nativeInitialize();
    }

    private final int callNativeKickOutFromRoomSession(String accountId) {
        return nativeKickOutFromRoomSession(accountId);
    }

    private final int callNativeLeaveSession(Function1<? super p262qc.o<E>, E> completion) {
        return nativeLeaveSession(completion);
    }

    private final int callNativeNotifyFreeCommunicationFlagOff() {
        return nativeNotifyFreeCommunicationFlagOff();
    }

    private final int callNativeNotifyNetworkInterfaceChange() {
        return nativeNotifyNetworkInterfaceChange();
    }

    private final int callNativeNotifySessionTimeout() {
        return nativeNotifySessionTimeout();
    }

    private final int callNativeOnMicrophoneLost() {
        return nativeOnMicrophoneLost();
    }

    private final int callNativeRequestBlockListUpdate() {
        return nativeRequestBlockListUpdate();
    }

    private final int callNativeRequestShareScreen(String requestShareScreenJson) {
        return nativeRequestShareScreen(requestShareScreenJson);
    }

    private final int callNativeSendShareScreenPointer(String sendShareScreenPointerJson) {
        return nativeSendShareScreenPointer(sendShareScreenPointerJson);
    }

    private final int callNativeSendShareScreenReaction(String sendShareScreenReactionJson) {
        return nativeSendShareScreenReaction(sendShareScreenReactionJson);
    }

    private final int callNativeSetMemberVolume(String memberVolumeJson) {
        return nativeSetMemberVolume(memberVolumeJson);
    }

    private final int callNativeSetShareScreenPointerSendingReady(String setShareScreenPointerSendingReadyJson) {
        return nativeSetShareScreenPointerSendingReady(setShareScreenPointerSendingReadyJson);
    }

    private final int callNativeSetShareScreenReactionSendingMode(String setShareScreenReactionSendingModeJson) {
        return nativeSetShareScreenReactionSendingMode(setShareScreenReactionSendingModeJson);
    }

    private final int callNativeSetShareScreenWatcherInteractionViewable(String setShareScreenWatcherInteractionViewableJson) {
        return nativeSetShareScreenWatcherInteractionViewable(setShareScreenWatcherInteractionViewableJson);
    }

    private final int callNativeSetWatchMaxResolution(String resolutionJson) {
        return nativeSetWatchMaxResolution(resolutionJson);
    }

    private final int callNativeStartWatchingShareScreen(String startWatchingJson) {
        return nativeStartWatchingShareScreen(startWatchingJson);
    }

    private final int callNativeStopWatchingShareScreen(String streamerInfoJson) {
        return nativeStopWatchingShareScreen(streamerInfoJson);
    }

    private final int callNativeToggleMemberMute(String accountId, String platform) {
        return nativeToggleMemberMute(accountId, platform);
    }

    private final int callNativeToggleMicMute(String accountId) {
        return nativeToggleMicMute(accountId);
    }

    private final int callNativeUpdatePartySetting(String json) {
        return nativeUpdatePartySetting(json);
    }

    private final int callNativeUpdateRoomSessionSetting(String settingJson) {
        return nativeUpdateRoomSessionSetting(settingJson);
    }

    private final int callNativeUpdateShareScreenAudioVolume(String audioVolumeJson) {
        return nativeUpdateShareScreenAudioVolume(audioVolumeJson);
    }

    public final int createJoinSession(String json, Function1<? super p262qc.o<String>, E> completion) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(completion, "completion");
        int iCallNativeCreateJoinSession = callNativeCreateJoinSession(json, completion);
        C3028c.f40820a.a("Native partyCore.createJoinSession returned: " + iCallNativeCreateJoinSession);
        if (iCallNativeCreateJoinSession >= 0) {
            return iCallNativeCreateJoinSession;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.createJoinSession returned: " + iCallNativeCreateJoinSession);
    }

    @Override // p017ae.M
    public p352wc.g getCoroutineContext() {
        return this.dispatcher;
    }

    public final void kickOutFromRoomSession(String accountId) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(accountId, "accountId");
        int iCallNativeKickOutFromRoomSession = callNativeKickOutFromRoomSession(accountId);
        C3028c.f40820a.a("Native partyCore.kickOutFromRoomSetting returned: " + iCallNativeKickOutFromRoomSession);
        if (iCallNativeKickOutFromRoomSession >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.kickOutFromRoomSetting returned: " + iCallNativeKickOutFromRoomSession);
    }

    public final void leaveSession(Function1<? super p262qc.o<E>, E> completion) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(completion, "completion");
        int iCallNativeLeaveSession = callNativeLeaveSession(completion);
        if (iCallNativeLeaveSession >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.leaveSession returned: " + iCallNativeLeaveSession);
    }

    public final native int nativeCreateJoinSession(String json, Function1<? super p262qc.o<String>, E> completion);

    public final native int nativeInitialize();

    public final native int nativeKickOutFromRoomSession(String accountId);

    public final native int nativeLeaveSession(Function1<? super p262qc.o<E>, E> completion);

    public final native int nativeNotifyFreeCommunicationFlagOff();

    public final native int nativeNotifyNetworkInterfaceChange();

    public final native int nativeNotifySessionTimeout();

    public final native int nativeOnMicrophoneLost();

    public final native int nativeRequestBlockListUpdate();

    public final native int nativeRequestShareScreen(String requestShareScreen);

    public final native int nativeSendShareScreenPointer(String sendShareScreenPointerJson);

    public final native int nativeSendShareScreenReaction(String sendShareScreenReactionJson);

    public final native int nativeSetMemberVolume(String memberVolumeJson);

    public final native int nativeSetShareScreenPointerSendingReady(String setShareScreenPointerSendingReadyJson);

    public final native int nativeSetShareScreenReactionSendingMode(String setShareScreenReactionSendingModeJson);

    public final native int nativeSetShareScreenWatcherInteractionViewable(String setShareScreenWatcherInteractionViewableJson);

    public final native int nativeSetWatchMaxResolution(String resolutionJson);

    public final native int nativeStartWatchingShareScreen(String startWatchingJson);

    public final native int nativeStopWatchingShareScreen(String streamerInfoJson);

    public final native int nativeToggleMemberMute(String accountId, String platform);

    public final native int nativeToggleMicMute(String accountId);

    public final native int nativeUpdatePartySetting(String json);

    public final native int nativeUpdateRoomSessionSetting(String settingJson);

    public final native int nativeUpdateShareScreenAudioVolume(String audioVolumeJson);

    public final void notifyFreeCommunicationFlagOff() throws com.playstation.party.core.d {
        int iCallNativeNotifyFreeCommunicationFlagOff = callNativeNotifyFreeCommunicationFlagOff();
        C3028c.f40820a.a("Native partyCore.notifyFreeCommunicationFlagOff returned: " + iCallNativeNotifyFreeCommunicationFlagOff);
        if (iCallNativeNotifyFreeCommunicationFlagOff >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.notifyFreeCommunicationFlagOff returned: " + iCallNativeNotifyFreeCommunicationFlagOff);
    }

    public final void notifyNetworkInterfaceChange() throws com.playstation.party.core.d {
        int iCallNativeNotifyNetworkInterfaceChange = callNativeNotifyNetworkInterfaceChange();
        C3028c.f40820a.a("Native partyCore.notifyNetworkInterfaceChange returned: " + iCallNativeNotifyNetworkInterfaceChange);
        if (iCallNativeNotifyNetworkInterfaceChange >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.notifyNetworkInterfaceChange returned: " + iCallNativeNotifyNetworkInterfaceChange);
    }

    public final void notifySessionTimeout() throws com.playstation.party.core.d {
        int iCallNativeNotifySessionTimeout = callNativeNotifySessionTimeout();
        C3028c.f40820a.a("Native partyCore.notifySessionTimeout returned: " + iCallNativeNotifySessionTimeout);
        if (iCallNativeNotifySessionTimeout >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.notifySessionTimeout returned: " + iCallNativeNotifySessionTimeout);
    }

    public final int onChangeKeepAliveStatusTypeToIdle() {
        return this.observer.t();
    }

    public final int onChangeKeepAliveStatusTypeToVoiceChat() {
        return this.observer.C();
    }

    public final void onFinishJoining() {
        C1311i.d(this, null, null, new a(null), 3, null);
    }

    public final void onFinishLeaving() {
        C1311i.d(this, null, null, new b(null), 3, null);
    }

    public final void onJoinSessionFailure(String userInfoJson, Function1<? super p262qc.o<String>, E> completion) {
        kotlin.jvm.internal.l.g(userInfoJson, "userInfoJson");
        kotlin.jvm.internal.l.g(completion, "completion");
        C1311i.d(this, null, null, new c(userInfoJson, completion, null), 3, null);
    }

    public final void onJoinSessionSuccess(String json, Function1<? super p262qc.o<String>, E> completion) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(completion, "completion");
        C1311i.d(this, null, null, new d(completion, json, null), 3, null);
    }

    public final void onLeaveSessionFailure(String json, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(completion, "completion");
        C1311i.d(this, null, null, new e(json, completion, null), 3, null);
    }

    public final void onLeaveSessionSuccess(String json, Function1<? super p262qc.o<E>, E> completion) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(completion, "completion");
        C1311i.d(this, null, null, new f(completion, null), 3, null);
    }

    public final void onMicrophoneLost() throws com.playstation.party.core.d {
        int iCallNativeOnMicrophoneLost = callNativeOnMicrophoneLost();
        if (iCallNativeOnMicrophoneLost >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.onMicrophoneLost returned: " + iCallNativeOnMicrophoneLost);
    }

    public final void onNotifyPartyCoreEvent(String eventName, String eventJson) {
        kotlin.jvm.internal.l.g(eventName, "eventName");
        kotlin.jvm.internal.l.g(eventJson, "eventJson");
        C1311i.d(this, null, null, new g(eventName, eventJson, null), 3, null);
    }

    public final void requestBlockListUpdate() throws com.playstation.party.core.d {
        int iCallNativeRequestBlockListUpdate = callNativeRequestBlockListUpdate();
        C3028c.f40820a.a("Native partyCore.requestBlockListUpdate returned: " + iCallNativeRequestBlockListUpdate);
        if (iCallNativeRequestBlockListUpdate >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.requestBlockListUpdate returned: " + iCallNativeRequestBlockListUpdate);
    }

    public final void requestShareScreen(String requestShareScreenJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(requestShareScreenJson, "requestShareScreenJson");
        int iCallNativeRequestShareScreen = callNativeRequestShareScreen(requestShareScreenJson);
        C3028c.f40820a.a("Native partyCore.requestShareScreen returned: " + iCallNativeRequestShareScreen);
        if (iCallNativeRequestShareScreen >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.requestShareScreen returned: " + iCallNativeRequestShareScreen);
    }

    public final void sendShareScreenPointer(String sendShareScreenPointerJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(sendShareScreenPointerJson, "sendShareScreenPointerJson");
        int iCallNativeSendShareScreenPointer = callNativeSendShareScreenPointer(sendShareScreenPointerJson);
        if (iCallNativeSendShareScreenPointer >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.sendShareScreenPointer returned: " + iCallNativeSendShareScreenPointer);
    }

    public final void sendShareScreenReaction(String sendShareScreenReactionJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(sendShareScreenReactionJson, "sendShareScreenReactionJson");
        int iCallNativeSendShareScreenReaction = callNativeSendShareScreenReaction(sendShareScreenReactionJson);
        if (iCallNativeSendShareScreenReaction >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.sendShareScreenReaction returned: " + iCallNativeSendShareScreenReaction);
    }

    public final void setMemberVolume(String memberVolumeJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(memberVolumeJson, "memberVolumeJson");
        int iCallNativeSetMemberVolume = callNativeSetMemberVolume(memberVolumeJson);
        C3028c.f40820a.a("Native partyCore.setMemberVolume returned: " + iCallNativeSetMemberVolume);
        if (iCallNativeSetMemberVolume >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.setMemberVolume returned: " + iCallNativeSetMemberVolume);
    }

    public final void setShareScreenPointerSendingReady(String setShareScreenPointerSendingReadyJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(setShareScreenPointerSendingReadyJson, "setShareScreenPointerSendingReadyJson");
        int iCallNativeSetShareScreenPointerSendingReady = callNativeSetShareScreenPointerSendingReady(setShareScreenPointerSendingReadyJson);
        if (iCallNativeSetShareScreenPointerSendingReady >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.setShareScreenPointerSendingReady returned: " + iCallNativeSetShareScreenPointerSendingReady);
    }

    public final void setShareScreenReactionSendingMode(String setShareScreenReactionSendingModeJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(setShareScreenReactionSendingModeJson, "setShareScreenReactionSendingModeJson");
        int iCallNativeSetShareScreenReactionSendingMode = callNativeSetShareScreenReactionSendingMode(setShareScreenReactionSendingModeJson);
        if (iCallNativeSetShareScreenReactionSendingMode >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.setShareScreenReactionSendingMode returned: " + iCallNativeSetShareScreenReactionSendingMode);
    }

    public final void setShareScreenWatcherInteractionViewable(String setShareScreenWatcherInteractionViewableJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(setShareScreenWatcherInteractionViewableJson, "setShareScreenWatcherInteractionViewableJson");
        int iCallNativeSetShareScreenWatcherInteractionViewable = callNativeSetShareScreenWatcherInteractionViewable(setShareScreenWatcherInteractionViewableJson);
        if (iCallNativeSetShareScreenWatcherInteractionViewable >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.setShareScreenWatcherInteractionViewable returned: " + iCallNativeSetShareScreenWatcherInteractionViewable);
    }

    public final void setWatchMaxResolution(String resolutionJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(resolutionJson, "resolutionJson");
        int iCallNativeSetWatchMaxResolution = callNativeSetWatchMaxResolution(resolutionJson);
        C3028c.f40820a.a("Native partyCore.setWatchMaxResolution returned: " + iCallNativeSetWatchMaxResolution);
        if (iCallNativeSetWatchMaxResolution >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.setWatchMaxResolution returned: " + iCallNativeSetWatchMaxResolution);
    }

    public final void startWatchingShareScreen(String startWatchingJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(startWatchingJson, "startWatchingJson");
        int iCallNativeStartWatchingShareScreen = callNativeStartWatchingShareScreen(startWatchingJson);
        C3028c.f40820a.a("Native partyCore.startWatchingShareScreen returned: " + iCallNativeStartWatchingShareScreen);
        if (iCallNativeStartWatchingShareScreen >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.startWatchingShareScreen returned: " + iCallNativeStartWatchingShareScreen);
    }

    public final void stopWatchingShareScreen(String streamerInfoJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(streamerInfoJson, "streamerInfoJson");
        int iCallNativeStopWatchingShareScreen = callNativeStopWatchingShareScreen(streamerInfoJson);
        C3028c.f40820a.a("Native partyCore.stopWatchingShareScreen returned: " + iCallNativeStopWatchingShareScreen);
        if (iCallNativeStopWatchingShareScreen >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.stopWatchingShareScreen returned: " + iCallNativeStopWatchingShareScreen);
    }

    public final void toggleMemberMute(String accountId, String platform) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(accountId, "accountId");
        kotlin.jvm.internal.l.g(platform, "platform");
        int iCallNativeToggleMemberMute = callNativeToggleMemberMute(accountId, platform);
        C3028c.f40820a.a("Native partyCore.toggleMemberMute returned: " + iCallNativeToggleMemberMute);
        if (iCallNativeToggleMemberMute >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.toggleMemberMute returned: " + iCallNativeToggleMemberMute);
    }

    public final void toggleMicMute(String accountId) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(accountId, "accountId");
        int iCallNativeToggleMicMute = callNativeToggleMicMute(accountId);
        if (iCallNativeToggleMicMute >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.toggleMicMute returned: " + iCallNativeToggleMicMute);
    }

    public final void updatePartySetting(String json) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(json, "json");
        int iCallNativeUpdatePartySetting = callNativeUpdatePartySetting(json);
        C3028c.f40820a.a("Native partyCore.updatePartySetting returned: " + iCallNativeUpdatePartySetting);
        if (iCallNativeUpdatePartySetting >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.updatePartySetting returned: " + iCallNativeUpdatePartySetting);
    }

    public final void updateRoomSessionSetting(String settingJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(settingJson, "settingJson");
        int iCallNativeUpdateRoomSessionSetting = callNativeUpdateRoomSessionSetting(settingJson);
        C3028c.f40820a.a("Native partyCore.updateRoomSessionSetting returned: " + iCallNativeUpdateRoomSessionSetting);
        if (iCallNativeUpdateRoomSessionSetting >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.updateRoomSessionSetting returned: " + iCallNativeUpdateRoomSessionSetting);
    }

    public final void updateShareScreenAudioVolume(String audioVolumeJson) throws com.playstation.party.core.d {
        kotlin.jvm.internal.l.g(audioVolumeJson, "audioVolumeJson");
        int iCallNativeUpdateShareScreenAudioVolume = callNativeUpdateShareScreenAudioVolume(audioVolumeJson);
        C3028c.f40820a.a("Native partyCore.updateShareScreenAudioVolume returned: " + iCallNativeUpdateShareScreenAudioVolume);
        if (iCallNativeUpdateShareScreenAudioVolume >= 0) {
            return;
        }
        throw new com.playstation.party.core.d(com.playstation.party.core.c.MIRANDA_CORE, "Native partyCore.updateShareScreenAudioVolume returned: " + iCallNativeUpdateShareScreenAudioVolume);
    }

    public /* synthetic */ NativePartyCoreWrapper(p260qa.a aVar, J j10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, j10, (i10 & 4) != 0 ? true : z10);
    }
}
