package Kd;

import java.util.List;

/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class T extends C0801a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(Ld.n storageManager, Fc.a<? extends List<? extends Wc.c>> compute) {
        super(storageManager, compute);
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(compute, "compute");
    }

    @Override // Kd.C0801a, Wc.h
    public boolean isEmpty() {
        return false;
    }
}
