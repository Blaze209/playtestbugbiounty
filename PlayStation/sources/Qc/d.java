package Qc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes3.dex */
class d implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f7575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f7576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f7577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f7578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f7579e;

    public d(Class cls, Map map, Lazy lazy, Lazy lazy2, List list) {
        this.f7575a = cls;
        this.f7576b = map;
        this.f7577c = lazy;
        this.f7578d = lazy2;
        this.f7579e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return f.o(this.f7575a, this.f7576b, this.f7577c, this.f7578d, this.f7579e, obj, method, objArr);
    }
}
