package Ae;

import Zd.l;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n;
import p262qc.t;
import p277rc.C3181o;
import ze.AbstractC3378j;
import ze.AbstractC3380l;
import ze.C;
import ze.C3379k;
import ze.J;
import ze.L;
import ze.w;

/* JADX INFO: compiled from: ResourceFileSystem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001<B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00110\u0010*\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010(J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020+2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020+2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R-\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00110\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u00107\u001a\u0004\b8\u00109¨\u0006="}, d2 = {"LAe/h;", "Lze/l;", "Ljava/lang/ClassLoader;", "classLoader", "", "indexEagerly", "systemFileSystem", "<init>", "(Ljava/lang/ClassLoader;ZLze/l;)V", "Lze/C;", "path", "v", "(Lze/C;)Lze/C;", "", "A", "(Lze/C;)Ljava/lang/String;", "", "Lqc/n;", "x", "(Ljava/lang/ClassLoader;)Ljava/util/List;", "Ljava/net/URL;", "y", "(Ljava/net/URL;)Lqc/n;", "z", "dir", "k", "(Lze/C;)Ljava/util/List;", "file", "Lze/j;", "n", "(Lze/C;)Lze/j;", "Lze/k;", "m", "(Lze/C;)Lze/k;", "Lze/L;", "q", "(Lze/C;)Lze/L;", "mustCreate", "Lze/J;", "p", "(Lze/C;Z)Lze/J;", "mustExist", "b", "Lqc/E;", "g", "(Lze/C;Z)V", "source", "target", "c", "(Lze/C;Lze/C;)V", "i", "e", "Ljava/lang/ClassLoader;", "f", "Lze/l;", "Lkotlin/Lazy;", "w", "()Ljava/util/List;", "roots", "h", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h extends AbstractC3380l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f595h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final C f596i = C.Companion.e(C.INSTANCE, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ClassLoader classLoader;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3380l systemFileSystem;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Lazy roots;

    /* JADX INFO: compiled from: ResourceFileSystem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LAe/h$a;", "", "<init>", "()V", "Lze/C;", "path", "", "c", "(Lze/C;)Z", "base", "d", "(Lze/C;Lze/C;)Lze/C;", "ROOT", "Lze/C;", "b", "()Lze/C;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(C path) {
            return !l.r(path.j(), ".class", true);
        }

        public final C b() {
            return h.f596i;
        }

        public final C d(C c10, C base) {
            kotlin.jvm.internal.l.g(c10, "<this>");
            kotlin.jvm.internal.l.g(base, "base");
            return b().n(l.A(l.q0(c10.toString(), base.toString()), '\\', '/', false, 4, null));
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: ResourceFileSystem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lqc/n;", "Lze/l;", "Lze/C;", "a", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
    static final class b extends n implements Fc.a<List<? extends p262qc.n<? extends AbstractC3380l, ? extends C>>> {
        b() {
            super(0);
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<p262qc.n<AbstractC3380l, C>> invoke() {
            h hVar = h.this;
            return hVar.x(hVar.classLoader);
        }
    }

    /* JADX INFO: compiled from: ResourceFileSystem.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LAe/i;", "entry", "", "a", "(LAe/i;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class c extends n implements Function1<i, Boolean> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f601q = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(i entry) {
            kotlin.jvm.internal.l.g(entry, "entry");
            return Boolean.valueOf(h.f595h.c(entry.getCanonicalPath()));
        }
    }

    public /* synthetic */ h(ClassLoader classLoader, boolean z10, AbstractC3380l abstractC3380l, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z10, (i10 & 4) != 0 ? AbstractC3380l.f50885b : abstractC3380l);
    }

    private final String A(C c10) {
        return v(c10).m(f596i).toString();
    }

    private final C v(C path) {
        return f596i.o(path, true);
    }

    private final List<p262qc.n<AbstractC3380l, C>> w() {
        return (List) this.roots.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<p262qc.n<AbstractC3380l, C>> x(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        kotlin.jvm.internal.l.f(resources, "getResources(...)");
        ArrayList<URL> list = Collections.list(resources);
        kotlin.jvm.internal.l.f(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            kotlin.jvm.internal.l.d(url);
            p262qc.n<AbstractC3380l, C> nVarY = y(url);
            if (nVarY != null) {
                arrayList.add(nVarY);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        kotlin.jvm.internal.l.f(resources2, "getResources(...)");
        ArrayList<URL> list2 = Collections.list(resources2);
        kotlin.jvm.internal.l.f(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            kotlin.jvm.internal.l.d(url2);
            p262qc.n<AbstractC3380l, C> nVarZ = z(url2);
            if (nVarZ != null) {
                arrayList2.add(nVarZ);
            }
        }
        return C3181o.z0(arrayList, arrayList2);
    }

    private final p262qc.n<AbstractC3380l, C> y(URL url) {
        if (kotlin.jvm.internal.l.c(url.getProtocol(), "file")) {
            return t.a(this.systemFileSystem, C.Companion.d(C.INSTANCE, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    private final p262qc.n<AbstractC3380l, C> z(URL url) {
        int iF0;
        String string = url.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        if (!l.H(string, "jar:file:", false, 2, null) || (iF0 = l.f0(string, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        C.Companion companion = C.INSTANCE;
        String strSubstring = string.substring(4, iF0);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return t.a(j.f(C.Companion.d(companion, new File(URI.create(strSubstring)), false, 1, null), this.systemFileSystem, c.f601q), f596i);
    }

    @Override // ze.AbstractC3380l
    public J b(C file, boolean mustExist) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // ze.AbstractC3380l
    public void c(C source, C target) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // ze.AbstractC3380l
    public void g(C dir, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.l.g(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // ze.AbstractC3380l
    public void i(C path, boolean mustExist) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // ze.AbstractC3380l
    public List<C> k(C dir) throws FileNotFoundException {
        kotlin.jvm.internal.l.g(dir, "dir");
        String strA = A(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (p262qc.n<AbstractC3380l, C> nVar : w()) {
            AbstractC3380l abstractC3380lA = nVar.a();
            C cB = nVar.b();
            try {
                List<C> listK = abstractC3380lA.k(cB.n(strA));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    if (f595h.c((C) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(f595h.d((C) it.next(), cB));
                }
                C3181o.C(linkedHashSet, arrayList2);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return C3181o.P0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // ze.AbstractC3380l
    public C3379k m(C path) {
        kotlin.jvm.internal.l.g(path, "path");
        if (!f595h.c(path)) {
            return null;
        }
        String strA = A(path);
        for (p262qc.n<AbstractC3380l, C> nVar : w()) {
            C3379k c3379kM = nVar.a().m(nVar.b().n(strA));
            if (c3379kM != null) {
                return c3379kM;
            }
        }
        return null;
    }

    @Override // ze.AbstractC3380l
    public AbstractC3378j n(C file) throws FileNotFoundException {
        kotlin.jvm.internal.l.g(file, "file");
        if (!f595h.c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strA = A(file);
        for (p262qc.n<AbstractC3380l, C> nVar : w()) {
            try {
                return nVar.a().n(nVar.b().n(strA));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // ze.AbstractC3380l
    public J p(C file, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // ze.AbstractC3380l
    public L q(C file) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        if (!f595h.c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        C c10 = f596i;
        URL resource = this.classLoader.getResource(C.p(c10, file, false, 2, null).m(c10).toString());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + file);
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        kotlin.jvm.internal.l.f(inputStream, "getInputStream(...)");
        return w.l(inputStream);
    }

    public h(ClassLoader classLoader, boolean z10, AbstractC3380l systemFileSystem) {
        kotlin.jvm.internal.l.g(classLoader, "classLoader");
        kotlin.jvm.internal.l.g(systemFileSystem, "systemFileSystem");
        this.classLoader = classLoader;
        this.systemFileSystem = systemFileSystem;
        this.roots = p262qc.h.a(new b());
        if (z10) {
            w().size();
        }
    }
}
