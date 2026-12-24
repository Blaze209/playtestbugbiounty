package Zd;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MatchResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0004R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LZd/h;", "", "", "", "b", "()Ljava/util/List;", "groupValues", "LZd/h$b;", "a", "()LZd/h$b;", "destructured", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface h {

    /* JADX INFO: compiled from: MatchResult.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        public static b a(h hVar) {
            return new b(hVar);
        }
    }

    /* JADX INFO: compiled from: MatchResult.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"LZd/h$b;", "", "LZd/h;", "match", "<init>", "(LZd/h;)V", "a", "LZd/h;", "()LZd/h;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final h match;

        public b(h match) {
            kotlin.jvm.internal.l.g(match, "match");
            this.match = match;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final h getMatch() {
            return this.match;
        }
    }

    b a();

    List<String> b();
}
