package Zd;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.Metadata;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljava/util/regex/Matcher;", "", "input", "LZd/h;", "c", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)LZd/h;", "Ljava/util/regex/MatchResult;", "", "groupIndex", "LLc/f;", "d", "(Ljava/util/regex/MatchResult;I)LLc/f;", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class k {
    /* JADX INFO: Access modifiers changed from: private */
    public static final h c(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new i(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Lc.f d(MatchResult matchResult, int i10) {
        return Lc.g.p(matchResult.start(i10), matchResult.end(i10));
    }
}
