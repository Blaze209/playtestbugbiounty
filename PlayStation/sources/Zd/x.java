package Zd;

import app.notifee.core.event.BlockStateEvent;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"", "", "c1", "(Ljava/lang/CharSequence;)C", "", "", "n", "b1", "(Ljava/lang/String;I)Ljava/lang/String;", "d1", "kotlin-stdlib"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {1, 9, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class x extends w {
    public static String b1(String str, int i10) {
        kotlin.jvm.internal.l.g(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(Lc.g.h(i10, str.length()));
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static char c1(CharSequence charSequence) {
        kotlin.jvm.internal.l.g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(l.T(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String d1(String str, int i10) {
        kotlin.jvm.internal.l.g(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(0, Lc.g.h(i10, str.length()));
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }
}
