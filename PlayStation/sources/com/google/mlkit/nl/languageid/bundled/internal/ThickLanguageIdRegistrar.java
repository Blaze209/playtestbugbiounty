package com.google.mlkit.nl.languageid.bundled.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p076e8.i;

/* JADX INFO: compiled from: com.google.mlkit:language-id@@17.0.6 */
/* JADX INFO: loaded from: classes2.dex */
public class ThickLanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return i.o(C1738c.m(K9.a.class).e(new g() { // from class: J9.a
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new com.google.mlkit.nl.languageid.bundled.internal.a();
            }
        }).d());
    }
}
