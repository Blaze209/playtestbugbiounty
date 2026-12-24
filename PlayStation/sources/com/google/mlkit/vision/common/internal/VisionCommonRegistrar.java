package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;
import p123h8.N5;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return N5.q(C1738c.e(a.class).b(q.m(a.C0350a.class)).e(new g() { // from class: com.google.mlkit.vision.common.internal.b
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new a(interfaceC1739d.e(a.C0350a.class));
            }
        }).d());
    }
}
