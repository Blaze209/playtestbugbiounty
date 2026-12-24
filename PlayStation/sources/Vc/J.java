package Vc;

import Qd.j;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MultiFieldValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J<Type extends Qd.j> extends s0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p262qc.n<p323ud.f, Type>> f10079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<p323ud.f, Type> f10080b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public J(List<? extends p262qc.n<p323ud.f, ? extends Type>> underlyingPropertyNamesToTypes) {
        super(null);
        kotlin.jvm.internal.l.g(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f10079a = underlyingPropertyNamesToTypes;
        Map<p323ud.f, Type> mapS = p277rc.I.s(c());
        if (mapS.size() != c().size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f10080b = mapS;
    }

    @Override // Vc.s0
    public boolean a(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return this.f10080b.containsKey(name);
    }

    public List<p262qc.n<p323ud.f, Type>> c() {
        return this.f10079a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + c() + ')';
    }
}
