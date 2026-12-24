package p218nd;

import Ld.n;
import Vc.I;
import Vc.N;
import kotlin.jvm.internal.l;
import p308td.e;

/* JADX INFO: renamed from: nd.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3038i {
    public static final C3037h a(I module, N notFoundClasses, n storageManager, v kotlinClassFinder, e jvmMetadataVersion) {
        l.g(module, "module");
        l.g(notFoundClasses, "notFoundClasses");
        l.g(storageManager, "storageManager");
        l.g(kotlinClassFinder, "kotlinClassFinder");
        l.g(jvmMetadataVersion, "jvmMetadataVersion");
        C3037h c3037h = new C3037h(module, notFoundClasses, storageManager, kotlinClassFinder);
        c3037h.S(jvmMetadataVersion);
        return c3037h;
    }
}
