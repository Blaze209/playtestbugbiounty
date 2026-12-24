package p033bd;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.l;
import p188ld.B;
import p323ud.c;
import p323ud.f;

/* JADX INFO: compiled from: ReflectJavaValueParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class G extends u implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E f22313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation[] f22314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f22316d;

    public G(E type, Annotation[] reflectAnnotations, String str, boolean z10) {
        l.g(type, "type");
        l.g(reflectAnnotations, "reflectAnnotations");
        this.f22313a = type;
        this.f22314b = reflectAnnotations;
        this.f22315c = str;
        this.f22316d = z10;
    }

    @Override // p188ld.B
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public E getType() {
        return this.f22313a;
    }

    @Override // p188ld.B
    public boolean a() {
        return this.f22316d;
    }

    @Override // p188ld.B
    public f getName() {
        String str = this.f22315c;
        if (str != null) {
            return f.h(str);
        }
        return null;
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(G.class.getName());
        sb2.append(": ");
        sb2.append(a() ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(getType());
        return sb2.toString();
    }

    @Override // p188ld.InterfaceC2972d
    public C1772g e(c fqName) {
        l.g(fqName, "fqName");
        return k.a(this.f22314b, fqName);
    }

    @Override // p188ld.InterfaceC2972d
    public List<C1772g> getAnnotations() {
        return k.b(this.f22314b);
    }
}
