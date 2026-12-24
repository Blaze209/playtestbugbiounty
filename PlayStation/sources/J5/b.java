package J5;

import L4.k;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: BytesRange.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u001a\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"LJ5/b;", "", "", "from", "to", "<init>", "(II)V", "", "f", "()Ljava/lang/String;", "compare", "", "c", "(LJ5/b;)Z", "toString", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "b", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Lazy<Pattern> f4198d = p262qc.h.a(new Fc.a() { // from class: J5.a
        @Override // Fc.a
        public final Object invoke() {
            return b.e();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int from;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int to;

    /* JADX INFO: renamed from: J5.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BytesRange.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LJ5/b$a;", "", "<init>", "()V", "", "n", "", "f", "(I)Ljava/lang/String;", "from", "LJ5/b;", "b", "(I)LJ5/b;", "to", "e", "header", "c", "(Ljava/lang/String;)LJ5/b;", "Ljava/util/regex/Pattern;", "headerParsingRegEx$delegate", "Lkotlin/Lazy;", "d", "()Ljava/util/regex/Pattern;", "headerParsingRegEx", "TO_END_OF_CONTENT", "I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Pattern d() {
            Object value = b.f4198d.getValue();
            l.f(value, "getValue(...)");
            return (Pattern) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(int n10) {
            return n10 == Integer.MAX_VALUE ? "" : String.valueOf(n10);
        }

        public final b b(int from) {
            k.b(Boolean.valueOf(from >= 0));
            return new b(from, Integer.MAX_VALUE);
        }

        public final b c(String header) {
            if (header == null) {
                return null;
            }
            try {
                String[] strArrSplit = d().split(header);
                k.b(Boolean.valueOf(strArrSplit.length == 4));
                k.b(Boolean.valueOf(l.c(strArrSplit[0], "bytes")));
                String str = strArrSplit[1];
                l.f(str, "get(...)");
                int i10 = Integer.parseInt(str);
                String str2 = strArrSplit[2];
                l.f(str2, "get(...)");
                int i11 = Integer.parseInt(str2);
                String str3 = strArrSplit[3];
                l.f(str3, "get(...)");
                int i12 = Integer.parseInt(str3);
                k.b(Boolean.valueOf(i11 > i10));
                k.b(Boolean.valueOf(i12 > i11));
                return i11 < i12 - 1 ? new b(i10, i11) : new b(i10, Integer.MAX_VALUE);
            } catch (IllegalArgumentException e10) {
                H h10 = H.f38645a;
                String str4 = String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{header}, 1));
                l.f(str4, "format(...)");
                throw new IllegalArgumentException(str4, e10);
            }
        }

        public final b e(int to) {
            k.b(Boolean.valueOf(to > 0));
            return new b(0, to);
        }

        private Companion() {
        }
    }

    public b(int i10, int i11) {
        this.from = i10;
        this.to = i11;
    }

    public static final b d(int i10) {
        return INSTANCE.b(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pattern e() {
        return Pattern.compile("[-/ ]");
    }

    public static final b g(int i10) {
        return INSTANCE.e(i10);
    }

    public final boolean c(b compare) {
        return compare != null && this.from <= compare.from && compare.to <= this.to;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!l.c(b.class, other != null ? other.getClass() : null)) {
            return false;
        }
        l.e(other, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
        b bVar = (b) other;
        return this.from == bVar.from && this.to == bVar.to;
    }

    public final String f() {
        H h10 = H.f38645a;
        Companion companion = INSTANCE;
        String str = String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{companion.f(this.from), companion.f(this.to)}, 2));
        l.f(str, "format(...)");
        return str;
    }

    public int hashCode() {
        return (this.from * 31) + this.to;
    }

    public String toString() {
        H h10 = H.f38645a;
        Companion companion = INSTANCE;
        String str = String.format(null, "%s-%s", Arrays.copyOf(new Object[]{companion.f(this.from), companion.f(this.to)}, 2));
        l.f(str, "format(...)");
        return str;
    }
}
