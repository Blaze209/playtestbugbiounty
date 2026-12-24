package com.google.mlkit.common.internal;

import E9.a;
import F9.c;
import G9.C0720a;
import G9.C0721b;
import G9.C0723d;
import G9.C0728i;
import G9.C0729j;
import G9.n;
import H9.b;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;
import p060d8.AbstractC2113f;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return AbstractC2113f.q(n.f3401b, C1738c.e(b.class).b(q.k(C0728i.class)).e(new g() { // from class: D9.a
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new H9.b((C0728i) interfaceC1739d.a(C0728i.class));
            }
        }).d(), C1738c.e(C0729j.class).e(new g() { // from class: D9.b
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new C0729j();
            }
        }).d(), C1738c.e(c.class).b(q.m(c.a.class)).e(new g() { // from class: D9.c
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new F9.c(interfaceC1739d.e(F9.c.a.class));
            }
        }).d(), C1738c.e(C0723d.class).b(q.l(C0729j.class)).e(new g() { // from class: D9.d
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new C0723d(interfaceC1739d.d(C0729j.class));
            }
        }).d(), C1738c.e(C0720a.class).e(new g() { // from class: D9.e
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return C0720a.a();
            }
        }).d(), C1738c.e(C0721b.class).b(q.k(C0720a.class)).e(new g() { // from class: D9.f
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new C0721b((C0720a) interfaceC1739d.a(C0720a.class));
            }
        }).d(), C1738c.e(a.class).b(q.k(C0728i.class)).e(new g() { // from class: D9.g
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new E9.a((C0728i) interfaceC1739d.a(C0728i.class));
            }
        }).d(), C1738c.m(c.a.class).b(q.l(a.class)).e(new g() { // from class: D9.h
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return new F9.c.a(F9.a.class, interfaceC1739d.d(E9.a.class));
            }
        }).d());
    }
}
