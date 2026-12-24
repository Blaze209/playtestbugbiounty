package Pd;

import Md.t0;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: TypeAttributeTranslators.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<t0> f7445a;

    /* JADX WARN: Multi-variable type inference failed */
    public a(List<? extends t0> translators) {
        l.g(translators, "translators");
        this.f7445a = translators;
    }

    public final List<t0> a() {
        return this.f7445a;
    }
}
