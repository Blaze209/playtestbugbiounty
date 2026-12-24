package com.facebook.react.uimanager;

import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: YogaNodePool.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/uimanager/e1;", "", "<init>", "()V", "Ld6/b;", "Lcom/facebook/yoga/r;", "b", "()Ld6/b;", "Lkotlin/Lazy;", "c", "pool", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f25334a = new e1();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Lazy pool = p262qc.h.b(p262qc.k.SYNCHRONIZED, new Fc.a() { // from class: com.facebook.react.uimanager.d1
        @Override // Fc.a
        public final Object invoke() {
            return e1.d();
        }
    });

    private e1() {
    }

    public static final p058d6.b<com.facebook.yoga.r> b() {
        return f25334a.c();
    }

    private final p058d6.b<com.facebook.yoga.r> c() {
        return (p058d6.b) pool.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p058d6.b d() {
        return new p058d6.b(1024);
    }
}
