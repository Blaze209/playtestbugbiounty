package com.playstation.party.core;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p017ae.InterfaceC1341x0;
import p262qc.E;
import p262qc.o;

/* JADX INFO: compiled from: PartyCoreInterface.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\bf\u0018\u00002\u00020\u0001JC\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\u0004`\tH&¢\u0006\u0004\b\f\u0010\rJK\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u0019\u001a\u00020\u000b2\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\u001c\u0010\u0015J;\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\u001f\u001a\u00020\u000b2\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\u001f\u0010\u001aJ3\u0010 \u001a\u00020\u000b2\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b \u0010\u001aJ;\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\"\u0010\u0015J;\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b$\u0010\u0015J;\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b&\u0010\u0015J;\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b(\u0010\u0015J3\u0010)\u001a\u00020\u000b2\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b)\u0010\u001aJ3\u0010*\u001a\u00020\u000b2\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\u0004`\tH&¢\u0006\u0004\b*\u0010\u001aJ;\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b,\u0010\u0015J;\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b.\u0010\u0015J;\u0010/\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b/\u0010\u0015J;\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b1\u0010\u0015J;\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b3\u0010\u0015J;\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b5\u0010\u0015J;\u00107\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b7\u0010\u0015J;\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b9\u0010\u0015J;\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b;\u0010\u0015¨\u0006<"}, d2 = {"Lcom/playstation/party/core/e;", "", "Landroid/content/Context;", "context", "", "initialParamJson", "Lkotlin/Function1;", "Lqc/o;", "Lqc/E;", "Lcom/playstation/party/core/CompletionBlock;", "completion", "Lae/x0;", "p", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lae/x0;", "title", "message", "replaceMessage", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lae/x0;", "accountId", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lae/x0;", "platform", "v", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lae/x0;", "i", "(Lkotlin/jvm/functions/Function1;)Lae/x0;", "json", "j", "k", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Lae/x0;", "q", "n", "startWatchingJson", "x", "streamerInfoJson", "e", "audioVolumeJson", "c", "resolutionJson", "s", "g", "u", "memberVolumeJson", "l", "settingJson", "o", "r", "requestShareScreenJson", "h", "sendShareScreenPointerJson", "w", "sendShareScreenReactionJson", "y", "setShareScreenPointerSendingReadyJson", "z", "setShareScreenReactionSendingModeJson", "B", "setShareScreenWatcherInteractionViewableJson", "a", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e {
    InterfaceC1341x0 B(String setShareScreenReactionSendingModeJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 a(String setShareScreenWatcherInteractionViewableJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 b(String accountId, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 c(String audioVolumeJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 e(String streamerInfoJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 f(String title, String message, String replaceMessage, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 g(Function1<? super o<E>, E> completion);

    InterfaceC1341x0 h(String requestShareScreenJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 i(Function1<? super o<E>, E> completion);

    InterfaceC1341x0 j(String json, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 k(Context context, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 l(String memberVolumeJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 n(Function1<? super o<E>, E> completion);

    InterfaceC1341x0 o(String settingJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 p(Context context, String initialParamJson, Function1<? super o<String>, E> completion);

    InterfaceC1341x0 q(Function1<? super o<E>, E> completion);

    InterfaceC1341x0 r(String accountId, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 s(String resolutionJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 u(Function1<? super o<String>, E> completion);

    InterfaceC1341x0 v(String accountId, String platform, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 w(String sendShareScreenPointerJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 x(String startWatchingJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 y(String sendShareScreenReactionJson, Function1<? super o<E>, E> completion);

    InterfaceC1341x0 z(String setShareScreenPointerSendingReadyJson, Function1<? super o<E>, E> completion);
}
