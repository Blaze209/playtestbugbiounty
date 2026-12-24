package p238p3;

import Zd.l;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import ze.AbstractC3380l;
import ze.C;

/* JADX INFO: compiled from: fileSystems.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0018\u0010\u000e\u001a\u00020\u000b*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lze/l;", "Lze/C;", "file", "", "mustCreate", "Lqc/E;", "a", "(Lze/l;Lze/C;Z)V", "directory", "c", "(Lze/l;Lze/C;)V", "", "d", "(Lze/C;)Ljava/lang/String;", "extension", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j {
    public static final void a(AbstractC3380l abstractC3380l, C c10, boolean z10) {
        if (z10) {
            E.h(abstractC3380l.p(c10, true));
        } else {
            if (abstractC3380l.j(c10)) {
                return;
            }
            E.h(abstractC3380l.o(c10));
        }
    }

    public static /* synthetic */ void b(AbstractC3380l abstractC3380l, C c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        a(abstractC3380l, c10, z10);
    }

    public static final void c(AbstractC3380l abstractC3380l, C c10) throws IOException {
        try {
            IOException iOException = null;
            for (C c11 : abstractC3380l.k(c10)) {
                try {
                    if (abstractC3380l.l(c11).getIsDirectory()) {
                        c(abstractC3380l, c11);
                    }
                    abstractC3380l.h(c11);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final String d(C c10) {
        return l.O0(c10.j(), '.', "");
    }
}
