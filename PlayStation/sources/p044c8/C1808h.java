package p044c8;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: c8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1808h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22712a = ",\n  ";

    private C1808h(String str) {
    }

    public static C1808h a(String str) {
        return new C1808h(",\n  ");
    }

    static final CharSequence d(Object obj) {
        obj.getClass();
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final Appendable b(Appendable appendable, Iterator it) throws IOException {
        if (it.hasNext()) {
            appendable.append(d(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f22712a);
                appendable.append(d(it.next()));
            }
        }
        return appendable;
    }
}
