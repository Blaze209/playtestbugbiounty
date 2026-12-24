package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(p029b9.D d10, InterfaceC1739d interfaceC1739d) {
        return new FirebaseMessaging((Y8.e) interfaceC1739d.a(Y8.e.class), (p184l9.a) interfaceC1739d.a(p184l9.a.class), interfaceC1739d.d(p334v9.i.class), interfaceC1739d.d(p169k9.j.class), (p214n9.e) interfaceC1739d.a(p214n9.e.class), interfaceC1739d.g(d10), (p154j9.d) interfaceC1739d.a(p154j9.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C1738c<?>> getComponents() {
        final p029b9.D dA = p029b9.D.a(p061d9.b.class, p242p7.i.class);
        return Arrays.asList(C1738c.e(FirebaseMessaging.class).g(LIBRARY_NAME).b(p029b9.q.k(Y8.e.class)).b(p029b9.q.g(p184l9.a.class)).b(p029b9.q.i(p334v9.i.class)).b(p029b9.q.i(p169k9.j.class)).b(p029b9.q.k(p214n9.e.class)).b(p029b9.q.h(dA)).b(p029b9.q.k(p154j9.d.class)).e(new p029b9.g() { // from class: com.google.firebase.messaging.D
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return FirebaseMessagingRegistrar.lambda$getComponents$0(dA, interfaceC1739d);
            }
        }).c().d(), p334v9.h.b(LIBRARY_NAME, "24.0.1"));
    }
}
