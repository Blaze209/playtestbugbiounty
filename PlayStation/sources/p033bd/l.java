package p033bd;

import java.util.ArrayList;
import java.util.List;
import p188ld.e;
import p323ud.f;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends AbstractC1773h implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f22344c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f fVar, Object[] values) {
        super(fVar, null);
        kotlin.jvm.internal.l.g(values, "values");
        this.f22344c = values;
    }

    @Override // p188ld.e
    public List<AbstractC1773h> e() {
        Object[] objArr = this.f22344c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            AbstractC1773h.a aVar = AbstractC1773h.f22341b;
            kotlin.jvm.internal.l.d(obj);
            arrayList.add(aVar.a(obj, null));
        }
        return arrayList;
    }
}
