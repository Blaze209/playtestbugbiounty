package Gd;

import Md.U;
import Vc.InterfaceC1166e;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ContextClassReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1166e f3444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p323ud.f f3445d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InterfaceC1166e classDescriptor, U receiverType, p323ud.f fVar, g gVar) {
        super(receiverType, gVar);
        l.g(classDescriptor, "classDescriptor");
        l.g(receiverType, "receiverType");
        this.f3444c = classDescriptor;
        this.f3445d = fVar;
    }

    @Override // Gd.f
    public p323ud.f a() {
        return this.f3445d;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f3444c + " }";
    }
}
