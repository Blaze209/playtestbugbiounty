package p033bd;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import p188ld.w;
import p188ld.x;

/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class D extends y implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22310a;

    public D(Object recordComponent) {
        l.g(recordComponent, "recordComponent");
        this.f22310a = recordComponent;
    }

    @Override // p033bd.y
    public Member S() throws IllegalAccessException, InvocationTargetException {
        Method methodC = C1766a.f22320a.c(this.f22310a);
        if (methodC != null) {
            return methodC;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // p188ld.w
    public boolean a() {
        return false;
    }

    @Override // p188ld.w
    public x getType() throws IllegalAccessException, InvocationTargetException {
        Class<?> clsD = C1766a.f22320a.d(this.f22310a);
        if (clsD != null) {
            return new s(clsD);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
