package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.Arrays;
import java.util.List;
import p029b9.C1738c;
import p029b9.D;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;
import p061d9.b;
import p242p7.i;
import p272r7.t;
import p334v9.h;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i lambda$getComponents$0(InterfaceC1739d interfaceC1739d) {
        t.f((Context) interfaceC1739d.a(Context.class));
        return t.c().g(a.f26345h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i lambda$getComponents$1(InterfaceC1739d interfaceC1739d) {
        t.f((Context) interfaceC1739d.a(Context.class));
        return t.c().g(a.f26345h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i lambda$getComponents$2(InterfaceC1739d interfaceC1739d) {
        t.f((Context) interfaceC1739d.a(Context.class));
        return t.c().g(a.f26344g);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1738c<?>> getComponents() {
        return Arrays.asList(C1738c.e(i.class).g(LIBRARY_NAME).b(q.k(Context.class)).e(new g() { // from class: d9.c
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return TransportRegistrar.lambda$getComponents$0(interfaceC1739d);
            }
        }).d(), C1738c.c(D.a(p061d9.a.class, i.class)).b(q.k(Context.class)).e(new g() { // from class: d9.d
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return TransportRegistrar.lambda$getComponents$1(interfaceC1739d);
            }
        }).d(), C1738c.c(D.a(b.class, i.class)).b(q.k(Context.class)).e(new g() { // from class: d9.e
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return TransportRegistrar.lambda$getComponents$2(interfaceC1739d);
            }
        }).d(), h.b(LIBRARY_NAME, "18.2.0"));
    }
}
