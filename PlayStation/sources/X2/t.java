package X2;

import kotlin.Metadata;
import ze.AbstractC3380l;
import ze.InterfaceC3375g;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lze/C;", "file", "Lze/l;", "fileSystem", "", "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "LX2/s$a;", "metadata", "LX2/s;", "b", "(Lze/C;Lze/l;Ljava/lang/String;Ljava/lang/AutoCloseable;LX2/s$a;)LX2/s;", "Lze/g;", "source", "a", "(Lze/g;Lze/l;LX2/s$a;)LX2/s;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t {
    public static final s a(InterfaceC3375g interfaceC3375g, AbstractC3380l abstractC3380l, s.a aVar) {
        return new v(interfaceC3375g, abstractC3380l, aVar);
    }

    public static final s b(ze.C c10, AbstractC3380l abstractC3380l, String str, AutoCloseable autoCloseable, s.a aVar) {
        return new r(c10, abstractC3380l, str, autoCloseable, aVar);
    }

    public static /* synthetic */ s c(InterfaceC3375g interfaceC3375g, AbstractC3380l abstractC3380l, s.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return a(interfaceC3375g, abstractC3380l, aVar);
    }

    public static /* synthetic */ s d(ze.C c10, AbstractC3380l abstractC3380l, String str, AutoCloseable autoCloseable, s.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            autoCloseable = null;
        }
        if ((i10 & 16) != 0) {
            aVar = null;
        }
        return b(c10, abstractC3380l, str, autoCloseable, aVar);
    }
}
