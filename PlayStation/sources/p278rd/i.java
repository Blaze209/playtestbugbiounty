package p278rd;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: versionSpecificBehavior.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public static final boolean a(a version) {
        l.g(version, "version");
        return (version.a() == 1 && version.b() >= 4) || version.a() > 1;
    }

    public static final boolean b(a version) {
        l.g(version, "version");
        return a(version);
    }
}
