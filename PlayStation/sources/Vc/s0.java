package Vc;

import Qd.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: ValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class s0<Type extends Qd.j> {
    public /* synthetic */ s0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean a(p323ud.f fVar);

    public final <Other extends Qd.j> s0<Other> b(Function1<? super Type, ? extends Other> transform) {
        kotlin.jvm.internal.l.g(transform, "transform");
        if (this instanceof A) {
            A a10 = (A) this;
            return new A(a10.c(), transform.invoke(a10.d()));
        }
        if (!(this instanceof J)) {
            throw new p262qc.l();
        }
        List<p262qc.n<p323ud.f, Type>> listC = ((J) this).c();
        ArrayList arrayList = new ArrayList(C3181o.w(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            p262qc.n nVar = (p262qc.n) it.next();
            arrayList.add(p262qc.t.a((p323ud.f) nVar.a(), transform.invoke((Qd.j) nVar.b())));
        }
        return new J(arrayList);
    }

    private s0() {
    }
}
