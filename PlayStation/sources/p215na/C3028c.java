package p215na;

import Zd.j;
import android.util.Log;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: renamed from: na.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LogUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0007J\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0007J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0007J\u0015\u0010\u0017\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lna/c;", "", "<init>", "()V", "msg", "Lqc/E;", "b", "(Ljava/lang/Object;)V", "k", "e", "", "fullClassName", "g", "(Ljava/lang/String;)Ljava/lang/String;", "", "index", "Ljava/lang/StackTraceElement;", "h", "(I)Ljava/lang/StackTraceElement;", "a", "j", "c", "", "d", "(Ljava/lang/Throwable;)V", "", "i", "()Z", "isLogOutputEnabled", "f", "()Ljava/lang/String;", "callerMethodInfoAsString", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C3028c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3028c f40820a = new C3028c();

    private C3028c() {
    }

    private final void b(Object msg) {
        Log.d("Party", f() + " " + msg);
    }

    private final void e(Object msg) {
        Log.e("Party", f() + " " + msg);
    }

    private final String f() {
        StackTraceElement stackTraceElementH = h(6);
        String className = stackTraceElementH.getClassName();
        l.d(className);
        String strG = g(className);
        String methodName = stackTraceElementH.getMethodName();
        return "[thread:" + Thread.currentThread().getName() + "][" + strG + "." + methodName + "()]";
    }

    private final String g(String fullClassName) {
        List listL;
        List<String> listD = new j("\\.").d(fullClassName, 0);
        if (!listD.isEmpty()) {
            ListIterator<String> listIterator = listD.listIterator(listD.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listL = C3181o.l();
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    listL = C3181o.K0(listD, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listL = C3181o.l();
            break;
        }
        String[] strArr = (String[]) listL.toArray(new String[0]);
        return !(strArr.length == 0) ? strArr[strArr.length - 1] : "";
    }

    private final StackTraceElement h(int index) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[index];
        l.f(stackTraceElement, "get(...)");
        return stackTraceElement;
    }

    private final boolean i() {
        return false;
    }

    private final void k(Object msg) {
        Log.w("Party", f() + " " + msg);
    }

    public final void a(Object msg) {
        l.g(msg, "msg");
        if (i()) {
            b(msg);
        }
    }

    public final void c(Object msg) {
        l.g(msg, "msg");
        if (i()) {
            e(msg);
        }
    }

    public final void d(Throwable e10) {
        l.g(e10, "e");
        if (i()) {
            e(e10);
        }
    }

    public final void j(Object msg) {
        l.g(msg, "msg");
        if (i()) {
            k(msg);
        }
    }
}
