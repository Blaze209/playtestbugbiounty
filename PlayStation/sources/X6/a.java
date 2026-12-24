package X6;

import com.facebook.systrace.TraceListener;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: Systrace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010 \u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u001eH\u0007¢\u0006\u0004\b'\u0010(J/\u0010*\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\nH\u0007¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u001eH\u0007¢\u0006\u0004\b,\u0010(J/\u0010.\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\nH\u0007¢\u0006\u0004\b.\u0010+J'\u00101\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u001eH\u0007¢\u0006\u0004\b1\u0010(J'\u00102\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u001eH\u0007¢\u0006\u0004\b2\u0010(J'\u00103\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u001eH\u0007¢\u0006\u0004\b3\u0010(¨\u00064"}, d2 = {"LX6/a;", "", "<init>", "()V", "Lcom/facebook/systrace/TraceListener;", "listener", "Lqc/E;", "k", "(Lcom/facebook/systrace/TraceListener;)V", "p", "", "tag", "", "j", "(J)Z", "", "title", "LX6/a$a;", "scope", "n", "(JLjava/lang/String;LX6/a$a;)V", "sectionName", "Ljava/lang/Runnable;", "block", "o", "(JLjava/lang/String;Ljava/lang/Runnable;)V", "c", "(JLjava/lang/String;)V", "", "args", "", "argsLength", "d", "(JLjava/lang/String;[Ljava/lang/String;I)V", "e", "([Ljava/lang/String;I)Ljava/lang/String;", "i", "(J)V", "cookie", "a", "(JLjava/lang/String;I)V", "startNanos", "b", "(JLjava/lang/String;IJ)V", "g", "endNanos", "h", "counterName", "counterValue", "m", "l", "f", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10704a = new a();

    /* JADX INFO: renamed from: X6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Systrace.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\f\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"LX6/a$a;", "", "", "code", "<init>", "(Ljava/lang/String;IC)V", "q", "C", "getCode", "()C", "u", "v", "w", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum EnumC0156a {
        THREAD('t'),
        PROCESS('p'),
        GLOBAL('g');


        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f10709y = p382yc.a.a(b());

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final char code;

        EnumC0156a(char c10) {
            this.code = c10;
        }
    }

    private a() {
    }

    public static final void a(long tag, String sectionName, int cookie) {
        l.g(sectionName, "sectionName");
        C2.a.a(sectionName, cookie);
    }

    public static final void b(long tag, String sectionName, int cookie, long startNanos) {
        l.g(sectionName, "sectionName");
        a(tag, sectionName, cookie);
    }

    public static final void c(long tag, String sectionName) {
        l.g(sectionName, "sectionName");
        C2.a.c(sectionName);
    }

    public static final void d(long tag, String sectionName, String[] args, int argsLength) {
        l.g(sectionName, "sectionName");
        l.g(args, "args");
        C2.a.c(sectionName + "|" + f10704a.e(args, argsLength));
    }

    private final String e(String[] args, int argsLength) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 1; i10 < argsLength; i10 += 2) {
            String str = args[i10 - 1];
            String str2 = args[i10];
            sb2.append(str);
            sb2.append('=');
            sb2.append(str2);
            if (i10 < argsLength - 1) {
                sb2.append(';');
            }
        }
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    public static final void f(long tag, String sectionName, int cookie) {
        l.g(sectionName, "sectionName");
        g(tag, sectionName, cookie);
    }

    public static final void g(long tag, String sectionName, int cookie) {
        l.g(sectionName, "sectionName");
        C2.a.d(sectionName, cookie);
    }

    public static final void h(long tag, String sectionName, int cookie, long endNanos) {
        l.g(sectionName, "sectionName");
        g(tag, sectionName, cookie);
    }

    public static final void i(long tag) {
        C2.a.f();
    }

    public static final boolean j(long tag) {
        return false;
    }

    public static final void l(long tag, String sectionName, int cookie) {
        l.g(sectionName, "sectionName");
        a(tag, sectionName, cookie);
    }

    public static final void m(long tag, String counterName, int counterValue) {
        l.g(counterName, "counterName");
        C2.a.j(counterName, counterValue);
    }

    public static final void o(long tag, String sectionName, Runnable block) {
        l.g(sectionName, "sectionName");
        l.g(block, "block");
        c(tag, sectionName);
        try {
            block.run();
        } finally {
            i(tag);
        }
    }

    public static final void k(TraceListener listener) {
    }

    public static final void p(TraceListener listener) {
    }

    public static final void n(long tag, String title, EnumC0156a scope) {
    }
}
