package ze;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: renamed from: ze.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingFileSystem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010 J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b*\u0010%J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u0002\u0010/¨\u00060"}, d2 = {"Lze/m;", "Lze/l;", "delegate", "<init>", "(Lze/l;)V", "Lze/C;", "path", "", "functionName", "parameterName", "r", "(Lze/C;Ljava/lang/String;Ljava/lang/String;)Lze/C;", "s", "(Lze/C;Ljava/lang/String;)Lze/C;", "Lze/k;", "m", "(Lze/C;)Lze/k;", "dir", "", "k", "(Lze/C;)Ljava/util/List;", "file", "Lze/j;", "n", "(Lze/C;)Lze/j;", "Lze/L;", "q", "(Lze/C;)Lze/L;", "", "mustCreate", "Lze/J;", "p", "(Lze/C;Z)Lze/J;", "mustExist", "b", "Lqc/E;", "g", "(Lze/C;Z)V", "source", "target", "c", "(Lze/C;Lze/C;)V", "i", "toString", "()Ljava/lang/String;", "e", "Lze/l;", "()Lze/l;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AbstractC3381m extends AbstractC3380l {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3380l delegate;

    public AbstractC3381m(AbstractC3380l delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // ze.AbstractC3380l
    public J b(C file, boolean mustExist) {
        kotlin.jvm.internal.l.g(file, "file");
        return this.delegate.b(r(file, "appendingSink", "file"), mustExist);
    }

    @Override // ze.AbstractC3380l
    public void c(C source, C target) {
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(target, "target");
        this.delegate.c(r(source, "atomicMove", "source"), r(target, "atomicMove", "target"));
    }

    @Override // ze.AbstractC3380l
    public void g(C dir, boolean mustCreate) {
        kotlin.jvm.internal.l.g(dir, "dir");
        this.delegate.g(r(dir, "createDirectory", "dir"), mustCreate);
    }

    @Override // ze.AbstractC3380l
    public void i(C path, boolean mustExist) {
        kotlin.jvm.internal.l.g(path, "path");
        this.delegate.i(r(path, "delete", "path"), mustExist);
    }

    @Override // ze.AbstractC3380l
    public List<C> k(C dir) {
        kotlin.jvm.internal.l.g(dir, "dir");
        List<C> listK = this.delegate.k(r(dir, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(s((C) it.next(), "list"));
        }
        C3181o.z(arrayList);
        return arrayList;
    }

    @Override // ze.AbstractC3380l
    public C3379k m(C path) {
        kotlin.jvm.internal.l.g(path, "path");
        C3379k c3379kM = this.delegate.m(r(path, "metadataOrNull", "path"));
        if (c3379kM == null) {
            return null;
        }
        return c3379kM.getSymlinkTarget() == null ? c3379kM : c3379kM.a((251 & 1) != 0 ? c3379kM.isRegularFile : false, (251 & 2) != 0 ? c3379kM.isDirectory : false, (251 & 4) != 0 ? c3379kM.symlinkTarget : s(c3379kM.getSymlinkTarget(), "metadataOrNull"), (251 & 8) != 0 ? c3379kM.size : null, (251 & 16) != 0 ? c3379kM.createdAtMillis : null, (251 & 32) != 0 ? c3379kM.lastModifiedAtMillis : null, (251 & 64) != 0 ? c3379kM.lastAccessedAtMillis : null, (251 & 128) != 0 ? c3379kM.extras : null);
    }

    @Override // ze.AbstractC3380l
    public AbstractC3378j n(C file) {
        kotlin.jvm.internal.l.g(file, "file");
        return this.delegate.n(r(file, "openReadOnly", "file"));
    }

    @Override // ze.AbstractC3380l
    public J p(C file, boolean mustCreate) {
        kotlin.jvm.internal.l.g(file, "file");
        return this.delegate.p(r(file, "sink", "file"), mustCreate);
    }

    @Override // ze.AbstractC3380l
    public L q(C file) {
        kotlin.jvm.internal.l.g(file, "file");
        return this.delegate.q(r(file, "source", "file"));
    }

    public C r(C path, String functionName, String parameterName) {
        kotlin.jvm.internal.l.g(path, "path");
        kotlin.jvm.internal.l.g(functionName, "functionName");
        kotlin.jvm.internal.l.g(parameterName, "parameterName");
        return path;
    }

    public C s(C path, String functionName) {
        kotlin.jvm.internal.l.g(path, "path");
        kotlin.jvm.internal.l.g(functionName, "functionName");
        return path;
    }

    public String toString() {
        return kotlin.jvm.internal.D.b(getClass()).r() + '(' + this.delegate + ')';
    }
}
