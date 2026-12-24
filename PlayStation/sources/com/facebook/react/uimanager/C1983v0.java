package com.facebook.react.uimanager;

import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.react.uimanager.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactYogaConfigProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/v0;", "", "<init>", "()V", "Lcom/facebook/yoga/c;", "b", "()Lcom/facebook/yoga/c;", "Lkotlin/Lazy;", "c", "yogaConfig", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1983v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1983v0 f25573a = new C1983v0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Lazy yogaConfig = p262qc.h.b(p262qc.k.NONE, new Fc.a() { // from class: com.facebook.react.uimanager.u0
        @Override // Fc.a
        public final Object invoke() {
            return C1983v0.d();
        }
    });

    private C1983v0() {
    }

    public static final com.facebook.yoga.c b() {
        return f25573a.c();
    }

    private final com.facebook.yoga.c c() {
        Object value = yogaConfig.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return (com.facebook.yoga.c) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.facebook.yoga.c d() {
        com.facebook.yoga.c cVarA = com.facebook.yoga.d.a();
        cVarA.b(0.0f);
        cVarA.a(com.facebook.yoga.k.ALL);
        return cVarA;
    }
}
