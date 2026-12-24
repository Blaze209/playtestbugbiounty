package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p029b9.C1738c;
import p029b9.D;
import p029b9.InterfaceC1739d;
import p029b9.q;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p214n9.e lambda$getComponents$0(InterfaceC1739d interfaceC1739d) {
        return new c((Y8.e) interfaceC1739d.a(Y8.e.class), interfaceC1739d.d(p169k9.i.class), (ExecutorService) interfaceC1739d.c(D.a(p012a9.a.class, ExecutorService.class)), p045c9.i.a((Executor) interfaceC1739d.c(D.a(p012a9.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1738c<?>> getComponents() {
        return Arrays.asList(C1738c.e(p214n9.e.class).g(LIBRARY_NAME).b(q.k(Y8.e.class)).b(q.i(p169k9.i.class)).b(q.j(D.a(p012a9.a.class, ExecutorService.class))).b(q.j(D.a(p012a9.b.class, Executor.class))).e(new p029b9.g() { // from class: n9.f
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(interfaceC1739d);
            }
        }).d(), p169k9.h.a(), p334v9.h.b(LIBRARY_NAME, "18.0.0"));
    }
}
