package ze;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: JvmSystemFileSystem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010#J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lze/u;", "Lze/l;", "<init>", "()V", "Lze/C;", "dir", "", "throwOnFailure", "", "r", "(Lze/C;Z)Ljava/util/List;", "Lqc/E;", "t", "(Lze/C;)V", "s", "path", "Lze/k;", "m", "(Lze/C;)Lze/k;", "k", "(Lze/C;)Ljava/util/List;", "file", "Lze/j;", "n", "(Lze/C;)Lze/j;", "Lze/L;", "q", "(Lze/C;)Lze/L;", "mustCreate", "Lze/J;", "p", "(Lze/C;Z)Lze/J;", "mustExist", "b", "g", "(Lze/C;Z)V", "source", "target", "c", "(Lze/C;Lze/C;)V", "i", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class u extends AbstractC3380l {
    private final List<C> r(C dir, boolean throwOnFailure) throws IOException {
        File fileQ = dir.q();
        String[] list = fileQ.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                kotlin.jvm.internal.l.d(str);
                arrayList.add(dir.n(str));
            }
            C3181o.z(arrayList);
            return arrayList;
        }
        if (!throwOnFailure) {
            return null;
        }
        if (fileQ.exists()) {
            throw new IOException("failed to list " + dir);
        }
        throw new FileNotFoundException("no such file: " + dir);
    }

    private final void s(C c10) throws IOException {
        if (j(c10)) {
            throw new IOException(c10 + " already exists.");
        }
    }

    private final void t(C c10) throws IOException {
        if (j(c10)) {
            return;
        }
        throw new IOException(c10 + " doesn't exist.");
    }

    @Override // ze.AbstractC3380l
    public J b(C file, boolean mustExist) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        if (mustExist) {
            t(file);
        }
        return w.g(file.q(), true);
    }

    @Override // ze.AbstractC3380l
    public void c(C source, C target) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(target, "target");
        if (source.q().renameTo(target.q())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // ze.AbstractC3380l
    public void g(C dir, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.l.g(dir, "dir");
        if (dir.q().mkdir()) {
            return;
        }
        C3379k c3379kM = m(dir);
        if (c3379kM == null || !c3379kM.getIsDirectory()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (mustCreate) {
            throw new IOException(dir + " already exists.");
        }
    }

    @Override // ze.AbstractC3380l
    public void i(C path, boolean mustExist) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileQ = path.q();
        if (fileQ.delete()) {
            return;
        }
        if (fileQ.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (mustExist) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // ze.AbstractC3380l
    public List<C> k(C dir) throws IOException {
        kotlin.jvm.internal.l.g(dir, "dir");
        List<C> listR = r(dir, true);
        kotlin.jvm.internal.l.d(listR);
        return listR;
    }

    @Override // ze.AbstractC3380l
    public C3379k m(C path) {
        kotlin.jvm.internal.l.g(path, "path");
        File fileQ = path.q();
        boolean zIsFile = fileQ.isFile();
        boolean zIsDirectory = fileQ.isDirectory();
        long jLastModified = fileQ.lastModified();
        long length = fileQ.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !fileQ.exists()) {
            return null;
        }
        return new C3379k(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
    }

    @Override // ze.AbstractC3380l
    public AbstractC3378j n(C file) {
        kotlin.jvm.internal.l.g(file, "file");
        return new t(false, new RandomAccessFile(file.q(), "r"));
    }

    @Override // ze.AbstractC3380l
    public J p(C file, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        if (mustCreate) {
            s(file);
        }
        return x.g(file.q(), false, 1, null);
    }

    @Override // ze.AbstractC3380l
    public L q(C file) {
        kotlin.jvm.internal.l.g(file, "file");
        return w.k(file.q());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
