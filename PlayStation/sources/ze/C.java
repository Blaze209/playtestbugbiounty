package ze;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u000b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00018B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010#R\u0013\u0010&\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010-\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u00101\u001a\u0004\u0018\u00010.8G¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00103\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b2\u0010#R\u0011\u00105\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b4\u0010 R\u0013\u00107\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b6\u0010%¨\u00069"}, d2 = {"Lze/C;", "", "Lze/h;", "bytes", "<init>", "(Lze/h;)V", "", "child", "n", "(Ljava/lang/String;)Lze/C;", "", "normalize", "o", "(Lze/C;Z)Lze/C;", "other", "m", "(Lze/C;)Lze/C;", "Ljava/io/File;", "q", "()Ljava/io/File;", "Ljava/nio/file/Path;", "t", "()Ljava/nio/file/Path;", "", "b", "(Lze/C;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lze/h;", "d", "()Lze/h;", "e", "()Lze/C;", "root", "", "f", "()Ljava/util/List;", "segmentsBytes", "h", "()Z", "isAbsolute", "", "u", "()Ljava/lang/Character;", "volumeLetter", "k", "nameBytes", "j", "name", "l", "parent", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C implements Comparable<C> {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f50790v;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final C3376h bytes;

    /* JADX INFO: renamed from: ze.C$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Path.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u0007*\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u0007*\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lze/C$a;", "", "<init>", "()V", "", "", "normalize", "Lze/C;", "b", "(Ljava/lang/String;Z)Lze/C;", "Ljava/io/File;", "a", "(Ljava/io/File;Z)Lze/C;", "Ljava/nio/file/Path;", "c", "(Ljava/nio/file/Path;Z)Lze/C;", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C d(Companion companion, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.a(file, z10);
        }

        public static /* synthetic */ C e(Companion companion, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.b(str, z10);
        }

        public static /* synthetic */ C f(Companion companion, Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return companion.c(path, z10);
        }

        public final C a(File file, boolean z10) {
            kotlin.jvm.internal.l.g(file, "<this>");
            String string = file.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            return b(string, z10);
        }

        public final C b(String str, boolean z10) {
            kotlin.jvm.internal.l.g(str, "<this>");
            return Ae.d.k(str, z10);
        }

        public final C c(Path path, boolean z10) {
            kotlin.jvm.internal.l.g(path, "<this>");
            return b(path.toString(), z10);
        }

        private Companion() {
        }
    }

    static {
        String separator = File.separator;
        kotlin.jvm.internal.l.f(separator, "separator");
        f50790v = separator;
    }

    public C(C3376h bytes) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        this.bytes = bytes;
    }

    public static /* synthetic */ C p(C c10, C c11, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c10.o(c11, z10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C other) {
        kotlin.jvm.internal.l.g(other, "other");
        return getBytes().compareTo(other.getBytes());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C3376h getBytes() {
        return this.bytes;
    }

    public final C e() {
        int iO = Ae.d.o(this);
        if (iO == -1) {
            return null;
        }
        return new C(getBytes().K(0, iO));
    }

    public boolean equals(Object other) {
        return (other instanceof C) && kotlin.jvm.internal.l.c(((C) other).getBytes(), getBytes());
    }

    public final List<C3376h> f() {
        ArrayList arrayList = new ArrayList();
        int iO = Ae.d.o(this);
        if (iO == -1) {
            iO = 0;
        } else if (iO < getBytes().I() && getBytes().k(iO) == 92) {
            iO++;
        }
        int I10 = getBytes().I();
        int i10 = iO;
        while (iO < I10) {
            if (getBytes().k(iO) == 47 || getBytes().k(iO) == 92) {
                arrayList.add(getBytes().K(i10, iO));
                i10 = iO + 1;
            }
            iO++;
        }
        if (i10 < getBytes().I()) {
            arrayList.add(getBytes().K(i10, getBytes().I()));
        }
        return arrayList;
    }

    public final boolean h() {
        return Ae.d.o(this) != -1;
    }

    public int hashCode() {
        return getBytes().hashCode();
    }

    public final String j() {
        return k().O();
    }

    public final C3376h k() {
        int iL = Ae.d.l(this);
        if (iL != -1) {
            return C3376h.L(getBytes(), iL + 1, 0, 2, null);
        }
        return (u() == null || getBytes().I() != 2) ? getBytes() : C3376h.f50862x;
    }

    public final C l() {
        C c10;
        if (kotlin.jvm.internal.l.c(getBytes(), Ae.d.f587d) || kotlin.jvm.internal.l.c(getBytes(), Ae.d.f584a) || kotlin.jvm.internal.l.c(getBytes(), Ae.d.f585b) || Ae.d.n(this)) {
            return null;
        }
        int iL = Ae.d.l(this);
        if (iL != 2 || u() == null) {
            if (iL == 1 && getBytes().J(Ae.d.f585b)) {
                return null;
            }
            if (iL != -1 || u() == null) {
                if (iL == -1) {
                    return new C(Ae.d.f587d);
                }
                if (iL != 0) {
                    return new C(C3376h.L(getBytes(), 0, iL, 1, null));
                }
                c10 = new C(C3376h.L(getBytes(), 0, 1, 1, null));
            } else {
                if (getBytes().I() == 2) {
                    return null;
                }
                c10 = new C(C3376h.L(getBytes(), 0, 2, 1, null));
            }
        } else {
            if (getBytes().I() == 3) {
                return null;
            }
            c10 = new C(C3376h.L(getBytes(), 0, 3, 1, null));
        }
        return c10;
    }

    public final C m(C other) {
        kotlin.jvm.internal.l.g(other, "other");
        if (!kotlin.jvm.internal.l.c(e(), other.e())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List<C3376h> listF = f();
        List<C3376h> listF2 = other.f();
        int iMin = Math.min(listF.size(), listF2.size());
        int i10 = 0;
        while (i10 < iMin && kotlin.jvm.internal.l.c(listF.get(i10), listF2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && getBytes().I() == other.getBytes().I()) {
            return Companion.e(INSTANCE, ".", false, 1, null);
        }
        if (listF2.subList(i10, listF2.size()).indexOf(Ae.d.f588e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (kotlin.jvm.internal.l.c(other.getBytes(), Ae.d.f587d)) {
            return this;
        }
        C3373e c3373e = new C3373e();
        C3376h c3376hM = Ae.d.m(other);
        if (c3376hM == null && (c3376hM = Ae.d.m(this)) == null) {
            c3376hM = Ae.d.s(f50790v);
        }
        int size = listF2.size();
        for (int i11 = i10; i11 < size; i11++) {
            c3373e.x(Ae.d.f588e);
            c3373e.x(c3376hM);
        }
        int size2 = listF.size();
        while (i10 < size2) {
            c3373e.x(listF.get(i10));
            c3373e.x(c3376hM);
            i10++;
        }
        return Ae.d.q(c3373e, false);
    }

    public final C n(String child) {
        kotlin.jvm.internal.l.g(child, "child");
        return Ae.d.j(this, Ae.d.q(new C3373e().A0(child), false), false);
    }

    public final C o(C child, boolean normalize) {
        kotlin.jvm.internal.l.g(child, "child");
        return Ae.d.j(this, child, normalize);
    }

    public final File q() {
        return new File(toString());
    }

    public final Path t() {
        Path path = Paths.get(toString(), new String[0]);
        kotlin.jvm.internal.l.f(path, "get(...)");
        return path;
    }

    public String toString() {
        return getBytes().O();
    }

    public final Character u() {
        if (C3376h.u(getBytes(), Ae.d.f584a, 0, 2, null) != -1 || getBytes().I() < 2 || getBytes().k(1) != 58) {
            return null;
        }
        char cK = (char) getBytes().k(0);
        if (('a' > cK || cK >= '{') && ('A' > cK || cK >= '[')) {
            return null;
        }
        return Character.valueOf(cK);
    }
}
