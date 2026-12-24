package com.brentvatne.exoplayer;

import android.os.Bundle;
import androidx.media3.session.C1575m3;
import androidx.media3.session.W6;
import androidx.media3.session.X6;
import androidx.media3.session.a7;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoPlaybackCallback.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/brentvatne/exoplayer/V;", "Landroidx/media3/session/m3$d;", "<init>", "()V", "Landroidx/media3/session/m3;", "session", "Landroidx/media3/session/m3$g;", "controller", "Landroidx/media3/session/m3$e;", "n", "(Landroidx/media3/session/m3;Landroidx/media3/session/m3$g;)Landroidx/media3/session/m3$e;", "Landroidx/media3/session/W6;", "customCommand", "Landroid/os/Bundle;", "args", "Lcom/google/common/util/concurrent/q;", "Landroidx/media3/session/a7;", "a", "(Landroidx/media3/session/m3;Landroidx/media3/session/m3$g;Landroidx/media3/session/W6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/q;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class V implements C1575m3.d {
    @Override // androidx.media3.session.C1575m3.d
    public com.google.common.util.concurrent.q<a7> a(C1575m3 session, C1575m3.g controller, W6 customCommand, Bundle args) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(customCommand, "customCommand");
        kotlin.jvm.internal.l.g(args, "args");
        W.Companion aVar = W.INSTANCE;
        String customAction = customCommand.f18957b;
        kotlin.jvm.internal.l.f(customAction, "customAction");
        aVar.b(aVar.a(customAction), session);
        com.google.common.util.concurrent.q<a7> qVarA = super.a(session, controller, customCommand, args);
        kotlin.jvm.internal.l.f(qVarA, "onCustomCommand(...)");
        return qVarA;
    }

    @Override // androidx.media3.session.C1575m3.d
    public C1575m3.e n(C1575m3 session, C1575m3.g controller) {
        kotlin.jvm.internal.l.g(session, "session");
        kotlin.jvm.internal.l.g(controller, "controller");
        try {
            C1575m3.e.a aVarB = new C1575m3.e.a(session).b(C1575m3.e.f19650i.b().a(12).a(11).f());
            X6.b bVarA = C1575m3.e.f19648g.a();
            String strD = W.Companion.EnumC0287a.SEEK_FORWARD.getStringValue();
            Bundle bundle = Bundle.EMPTY;
            C1575m3.e eVarA = aVarB.c(bVarA.a(new W6(strD, bundle)).a(new W6(W.Companion.EnumC0287a.SEEK_BACKWARD.getStringValue(), bundle)).e()).a();
            kotlin.jvm.internal.l.f(eVarA, "build(...)");
            return eVarA;
        } catch (Exception unused) {
            C1575m3.e eVarB = C1575m3.e.b();
            kotlin.jvm.internal.l.f(eVarB, "reject(...)");
            return eVarB;
        }
    }
}
