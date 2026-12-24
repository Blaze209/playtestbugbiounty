package p383yd;

import Vc.InterfaceC1163b;
import java.util.Collection;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OverridingStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    public abstract void a(InterfaceC1163b interfaceC1163b);

    public abstract void b(InterfaceC1163b interfaceC1163b, InterfaceC1163b interfaceC1163b2);

    public abstract void c(InterfaceC1163b interfaceC1163b, InterfaceC1163b interfaceC1163b2);

    public void d(InterfaceC1163b member, Collection<? extends InterfaceC1163b> overridden) {
        l.g(member, "member");
        l.g(overridden, "overridden");
        member.x0(overridden);
    }
}
