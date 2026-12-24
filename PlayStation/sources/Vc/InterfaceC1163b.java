package Vc;

import java.util.Collection;

/* JADX INFO: renamed from: Vc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallableMemberDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1163b extends InterfaceC1162a, E {

    /* JADX INFO: renamed from: Vc.b$a */
    /* JADX INFO: compiled from: CallableMemberDescriptor.java */
    public enum a {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean b() {
            return this != FAKE_OVERRIDE;
        }
    }

    @Override // Vc.InterfaceC1162a, Vc.InterfaceC1174m
    InterfaceC1163b a();

    @Override // Vc.InterfaceC1162a
    Collection<? extends InterfaceC1163b> e();

    a i();

    InterfaceC1163b u0(InterfaceC1174m interfaceC1174m, F f10, AbstractC1181u abstractC1181u, a aVar, boolean z10);

    void x0(Collection<? extends InterfaceC1163b> collection);
}
