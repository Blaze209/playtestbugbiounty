package p081ed;

import Ad.C0655b;
import Ad.g;
import Ad.k;
import Cd.e;
import Vc.InterfaceC1166e;
import Wc.c;
import Wc.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: renamed from: ed.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2140d extends AbstractC2138b<c> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2140d(D javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        l.g(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    private final List<String> B(g<?> gVar) {
        if (!(gVar instanceof C0655b)) {
            return gVar instanceof k ? C3181o.e(((k) gVar).c().f()) : C3181o.l();
        }
        List<? extends g<?>> listB = ((C0655b) gVar).b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            C3181o.C(arrayList, B((g) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p081ed.AbstractC2138b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Iterable<c> m(c cVar) {
        h annotations;
        l.g(cVar, "<this>");
        InterfaceC1166e interfaceC1166eL = e.l(cVar);
        return (interfaceC1166eL == null || (annotations = interfaceC1166eL.getAnnotations()) == null) ? C3181o.l() : annotations;
    }

    @Override // p081ed.AbstractC2138b
    public boolean o() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p081ed.AbstractC2138b
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable<String> c(c cVar, boolean z10) {
        l.g(cVar, "<this>");
        Map<f, g<?>> mapA = cVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<f, g<?>> entry : mapA.entrySet()) {
            C3181o.C(arrayList, (!z10 || l.c(entry.getKey(), I.f32129c)) ? B(entry.getValue()) : C3181o.l());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p081ed.AbstractC2138b
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public p323ud.c k(c cVar) {
        l.g(cVar, "<this>");
        return cVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p081ed.AbstractC2138b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Object l(c cVar) {
        l.g(cVar, "<this>");
        InterfaceC1166e interfaceC1166eL = e.l(cVar);
        l.d(interfaceC1166eL);
        return interfaceC1166eL;
    }
}
