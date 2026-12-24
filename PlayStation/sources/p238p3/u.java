package p238p3;

import Zd.l;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: mimeTypes.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lp3/u;", "", "<init>", "()V", "", "url", "b", "(Ljava/lang/String;)Ljava/lang/String;", "extension", "a", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f42417a = new u();

    private u() {
    }

    public final String a(String extension) {
        if (l.b0(extension)) {
            return null;
        }
        String lowerCase = extension.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
        String str = (String) v.f42418a.get(lowerCase);
        return str == null ? w.a(lowerCase) : str;
    }

    public final String b(String url) {
        if (l.b0(url)) {
            return null;
        }
        return a(l.O0(l.Q0(l.Y0(l.Y0(url, '#', null, 2, null), '?', null, 2, null), '/', null, 2, null), '.', ""));
    }
}
