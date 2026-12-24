package K6;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OutlineStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"LK6/n;", "", "<init>", "(Ljava/lang/String;I)V", "q", "a", "u", "v", "w", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum n {
    SOLID,
    DASHED,
    DOTTED;


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f4993y = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: K6.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OutlineStyle.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LK6/n$a;", "", "<init>", "()V", "", "outlineStyle", "LK6/n;", "a", "(Ljava/lang/String;)LK6/n;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n a(String outlineStyle) {
            kotlin.jvm.internal.l.g(outlineStyle, "outlineStyle");
            String lowerCase = outlineStyle.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1338941519) {
                if (iHashCode != -1325970902) {
                    if (iHashCode == 109618859 && lowerCase.equals("solid")) {
                        return n.SOLID;
                    }
                } else if (lowerCase.equals("dotted")) {
                    return n.DOTTED;
                }
            } else if (lowerCase.equals("dashed")) {
                return n.DASHED;
            }
            return null;
        }

        private Companion() {
        }
    }

    public static final n d(String str) {
        return INSTANCE.a(str);
    }
}
