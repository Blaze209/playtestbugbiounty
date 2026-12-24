package p033bd;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.l;
import p188ld.n;

/* JADX INFO: compiled from: ReflectJavaField.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w extends y implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f22363a;

    public w(Field member) {
        l.g(member, "member");
        this.f22363a = member;
    }

    @Override // p188ld.n
    public boolean H() {
        return S().isEnumConstant();
    }

    @Override // p188ld.n
    public boolean P() {
        return false;
    }

    @Override // p033bd.y
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public Field S() {
        return this.f22363a;
    }

    @Override // p188ld.n
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public E getType() {
        E.a aVar = E.f22311a;
        Type genericType = S().getGenericType();
        l.f(genericType, "getGenericType(...)");
        return aVar.a(genericType);
    }
}
