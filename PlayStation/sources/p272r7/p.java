package p272r7;

import java.util.Set;
import p242p7.c;
import p242p7.g;
import p242p7.h;
import p242p7.i;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: classes2.dex */
final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<c> f45685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f45686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f45687c;

    p(Set<c> set, o oVar, s sVar) {
        this.f45685a = set;
        this.f45686b = oVar;
        this.f45687c = sVar;
    }

    @Override // p242p7.i
    public <T> h<T> a(String str, Class<T> cls, c cVar, g<T, byte[]> gVar) {
        if (this.f45685a.contains(cVar)) {
            return new r(this.f45686b, str, cVar, gVar, this.f45687c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f45685a));
    }
}
