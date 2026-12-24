package p033bd;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class p implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final q f22351q;

    public p(q qVar) {
        this.f22351q = qVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(q.T(this.f22351q, (Method) obj));
    }
}
