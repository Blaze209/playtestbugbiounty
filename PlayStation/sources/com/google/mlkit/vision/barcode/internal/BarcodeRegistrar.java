package com.google.mlkit.vision.barcode.internal;

import G9.C0723d;
import G9.C0728i;
import O9.f;
import O9.h;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;
import p108g8.AbstractC2407f0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return AbstractC2407f0.q(C1738c.e(h.class).b(q.k(C0728i.class)).e(new g() { // from class: O9.c
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new h((C0728i) interfaceC1739d.a(C0728i.class));
            }
        }).d(), C1738c.e(f.class).b(q.k(h.class)).b(q.k(C0723d.class)).b(q.k(C0728i.class)).e(new g() { // from class: O9.d
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new f((h) interfaceC1739d.a(h.class), (C0723d) interfaceC1739d.a(C0723d.class), (C0728i) interfaceC1739d.a(C0728i.class));
            }
        }).d());
    }
}
