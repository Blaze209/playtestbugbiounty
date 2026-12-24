package ze;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: ze.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\nH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\nH&¢\u0006\u0004\b\u001f\u0010\u001bJ\u0015\u0010 \u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u001dJ!\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\nH&¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b&\u0010#J\u0015\u0010'\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b'\u0010%J\u001f\u0010*\u001a\u00020!2\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H&¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\nH&¢\u0006\u0004\b,\u0010#J\u0015\u0010-\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010%¨\u0006."}, d2 = {"Lze/l;", "", "<init>", "()V", "Lze/C;", "path", "Lze/k;", "l", "(Lze/C;)Lze/k;", "m", "", "j", "(Lze/C;)Z", "dir", "", "k", "(Lze/C;)Ljava/util/List;", "file", "Lze/j;", "n", "(Lze/C;)Lze/j;", "Lze/L;", "q", "(Lze/C;)Lze/L;", "mustCreate", "Lze/J;", "p", "(Lze/C;Z)Lze/J;", "o", "(Lze/C;)Lze/J;", "mustExist", "b", "a", "Lqc/E;", "g", "(Lze/C;Z)V", "f", "(Lze/C;)V", "e", "d", "source", "target", "c", "(Lze/C;Lze/C;)V", "i", "h", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AbstractC3380l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC3380l f50885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C f50886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC3380l f50887d;

    static {
        AbstractC3380l uVar;
        try {
            Class.forName("java.nio.file.Files");
            uVar = new v();
        } catch (ClassNotFoundException unused) {
            uVar = new u();
        }
        f50885b = uVar;
        C.Companion companion = C.INSTANCE;
        String property = System.getProperty("java.io.tmpdir");
        kotlin.jvm.internal.l.f(property, "getProperty(...)");
        f50886c = C.Companion.e(companion, property, false, 1, null);
        ClassLoader classLoader = Ae.h.class.getClassLoader();
        kotlin.jvm.internal.l.f(classLoader, "getClassLoader(...)");
        f50887d = new Ae.h(classLoader, false, null, 4, null);
    }

    public final J a(C file) {
        kotlin.jvm.internal.l.g(file, "file");
        return b(file, false);
    }

    public abstract J b(C file, boolean mustExist);

    public abstract void c(C source, C target);

    public final void d(C dir) {
        kotlin.jvm.internal.l.g(dir, "dir");
        e(dir, false);
    }

    public final void e(C dir, boolean mustCreate) {
        kotlin.jvm.internal.l.g(dir, "dir");
        Ae.c.a(this, dir, mustCreate);
    }

    public final void f(C dir) {
        kotlin.jvm.internal.l.g(dir, "dir");
        g(dir, false);
    }

    public abstract void g(C dir, boolean mustCreate);

    public final void h(C path) {
        kotlin.jvm.internal.l.g(path, "path");
        i(path, false);
    }

    public abstract void i(C path, boolean mustExist);

    public final boolean j(C path) {
        kotlin.jvm.internal.l.g(path, "path");
        return Ae.c.b(this, path);
    }

    public abstract List<C> k(C dir);

    public final C3379k l(C path) {
        kotlin.jvm.internal.l.g(path, "path");
        return Ae.c.c(this, path);
    }

    public abstract C3379k m(C path);

    public abstract AbstractC3378j n(C file);

    public final J o(C file) {
        kotlin.jvm.internal.l.g(file, "file");
        return p(file, false);
    }

    public abstract J p(C file, boolean mustCreate);

    public abstract L q(C file);
}
