package Gd;

import Md.U;
import Vc.InterfaceC1162a;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ContextReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1162a f3446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p323ud.f f3447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC1162a declarationDescriptor, U receiverType, p323ud.f fVar, g gVar) {
        super(receiverType, gVar);
        l.g(declarationDescriptor, "declarationDescriptor");
        l.g(receiverType, "receiverType");
        this.f3446c = declarationDescriptor;
        this.f3447d = fVar;
    }

    @Override // Gd.f
    public p323ud.f a() {
        return this.f3447d;
    }

    public InterfaceC1162a d() {
        return this.f3446c;
    }

    public String toString() {
        return "Cxt { " + d() + " }";
    }
}
