package ze;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.C3138a;
import p277rc.C3181o;

/* JADX INFO: compiled from: ZipFileSystem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 .2\u00020\u0001:\u00016B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010$J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020'2\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0002H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020'2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00103R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lze/O;", "Lze/l;", "Lze/C;", "zipPath", "fileSystem", "", "LAe/i;", "entries", "", "comment", "<init>", "(Lze/C;Lze/l;Ljava/util/Map;Ljava/lang/String;)V", "path", "r", "(Lze/C;)Lze/C;", "dir", "", "throwOnFailure", "", "s", "(Lze/C;Z)Ljava/util/List;", "Lze/k;", "m", "(Lze/C;)Lze/k;", "file", "Lze/j;", "n", "(Lze/C;)Lze/j;", "k", "(Lze/C;)Ljava/util/List;", "Lze/L;", "q", "(Lze/C;)Lze/L;", "mustCreate", "Lze/J;", "p", "(Lze/C;Z)Lze/J;", "mustExist", "b", "Lqc/E;", "g", "(Lze/C;Z)V", "source", "target", "c", "(Lze/C;Lze/C;)V", "i", "e", "Lze/C;", "f", "Lze/l;", "Ljava/util/Map;", "h", "Ljava/lang/String;", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class O extends AbstractC3380l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f50827i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final C f50828j = C.Companion.e(C.INSTANCE, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C zipPath;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3380l fileSystem;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Map<C, Ae.i> entries;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String comment;

    /* JADX INFO: compiled from: ZipFileSystem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lze/O$a;", "", "<init>", "()V", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public O(C zipPath, AbstractC3380l fileSystem, Map<C, Ae.i> entries, String str) {
        kotlin.jvm.internal.l.g(zipPath, "zipPath");
        kotlin.jvm.internal.l.g(fileSystem, "fileSystem");
        kotlin.jvm.internal.l.g(entries, "entries");
        this.zipPath = zipPath;
        this.fileSystem = fileSystem;
        this.entries = entries;
        this.comment = str;
    }

    private final C r(C path) {
        return f50828j.o(path, true);
    }

    private final List<C> s(C dir, boolean throwOnFailure) throws IOException {
        Ae.i iVar = this.entries.get(r(dir));
        if (iVar != null) {
            return C3181o.P0(iVar.c());
        }
        if (!throwOnFailure) {
            return null;
        }
        throw new IOException("not a directory: " + dir);
    }

    @Override // ze.AbstractC3380l
    public J b(C file, boolean mustExist) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // ze.AbstractC3380l
    public void c(C source, C target) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // ze.AbstractC3380l
    public void g(C dir, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.l.g(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // ze.AbstractC3380l
    public void i(C path, boolean mustExist) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // ze.AbstractC3380l
    public List<C> k(C dir) throws IOException {
        kotlin.jvm.internal.l.g(dir, "dir");
        List<C> listS = s(dir, true);
        kotlin.jvm.internal.l.d(listS);
        return listS;
    }

    @Override // ze.AbstractC3380l
    public C3379k m(C path) throws Throwable {
        Throwable th;
        Throwable th2;
        kotlin.jvm.internal.l.g(path, "path");
        Ae.i iVarK = this.entries.get(r(path));
        if (iVarK == null) {
            return null;
        }
        if (iVarK.getOffset() != -1) {
            AbstractC3378j abstractC3378jN = this.fileSystem.n(this.zipPath);
            try {
                InterfaceC3375g interfaceC3375gD = w.d(abstractC3378jN.b0(iVarK.getOffset()));
                try {
                    iVarK = Ae.j.k(interfaceC3375gD, iVarK);
                    if (interfaceC3375gD != null) {
                        try {
                            interfaceC3375gD.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    if (interfaceC3375gD != null) {
                        try {
                            interfaceC3375gD.close();
                        } catch (Throwable th5) {
                            C3138a.a(th4, th5);
                        }
                    }
                    th2 = th4;
                    iVarK = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                if (abstractC3378jN != null) {
                    try {
                        abstractC3378jN.close();
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                th = null;
            } catch (Throwable th7) {
                if (abstractC3378jN != null) {
                    try {
                        abstractC3378jN.close();
                    } catch (Throwable th8) {
                        C3138a.a(th7, th8);
                    }
                }
                th = th7;
                iVarK = null;
            }
            if (th != null) {
                throw th;
            }
        }
        return new C3379k(!iVarK.getIsDirectory(), iVarK.getIsDirectory(), null, iVarK.getIsDirectory() ? null : Long.valueOf(iVarK.getSize()), iVarK.f(), iVarK.h(), iVarK.g(), null, 128, null);
    }

    @Override // ze.AbstractC3380l
    public AbstractC3378j n(C file) {
        kotlin.jvm.internal.l.g(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // ze.AbstractC3380l
    public J p(C file, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // ze.AbstractC3380l
    public L q(C file) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        Ae.i iVar = this.entries.get(r(file));
        if (iVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        AbstractC3378j abstractC3378jN = this.fileSystem.n(this.zipPath);
        InterfaceC3375g th = null;
        try {
            InterfaceC3375g interfaceC3375gD = w.d(abstractC3378jN.b0(iVar.getOffset()));
            if (abstractC3378jN != null) {
                try {
                    abstractC3378jN.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = th;
            th = interfaceC3375gD;
        } catch (Throwable th3) {
            th = th3;
            if (abstractC3378jN != null) {
                try {
                    abstractC3378jN.close();
                } catch (Throwable th4) {
                    C3138a.a(th, th4);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        Ae.j.n(th);
        return iVar.getCompressionMethod() == 0 ? new Ae.g(th, iVar.getSize(), true) : new Ae.g(new r(new Ae.g(th, iVar.getCompressedSize(), true), new Inflater(true)), iVar.getSize(), false);
    }
}
