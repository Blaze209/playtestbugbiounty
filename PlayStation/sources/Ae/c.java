package Ae;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3174h;
import ze.AbstractC3380l;
import ze.C;
import ze.C3379k;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lze/l;", "Lze/C;", "path", "Lze/k;", "c", "(Lze/l;Lze/C;)Lze/k;", "", "b", "(Lze/l;Lze/C;)Z", "dir", "mustCreate", "Lqc/E;", "a", "(Lze/l;Lze/C;Z)V", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class c {
    public static final void a(AbstractC3380l abstractC3380l, C dir, boolean z10) {
        l.g(abstractC3380l, "<this>");
        l.g(dir, "dir");
        C3174h c3174h = new C3174h();
        for (C cL = dir; cL != null && !abstractC3380l.j(cL); cL = cL.l()) {
            c3174h.addFirst(cL);
        }
        if (z10 && c3174h.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = c3174h.iterator();
        while (it.hasNext()) {
            abstractC3380l.f((C) it.next());
        }
    }

    public static final boolean b(AbstractC3380l abstractC3380l, C path) {
        l.g(abstractC3380l, "<this>");
        l.g(path, "path");
        return abstractC3380l.m(path) != null;
    }

    public static final C3379k c(AbstractC3380l abstractC3380l, C path) throws FileNotFoundException {
        l.g(abstractC3380l, "<this>");
        l.g(path, "path");
        C3379k c3379kM = abstractC3380l.m(path);
        if (c3379kM != null) {
            return c3379kM;
        }
        throw new FileNotFoundException("no such file: " + path);
    }
}
