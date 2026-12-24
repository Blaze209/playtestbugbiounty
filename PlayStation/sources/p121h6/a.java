package p121h6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import ke.InterfaceC2912e;
import ke.p;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OkHttpCallUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lh6/a;", "", "<init>", "()V", "Lke/z;", "client", "tag", "Lqc/E;", "a", "(Lke/z;Ljava/lang/Object;)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35528a = new a();

    private a() {
    }

    public static final void a(z client, Object tag) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        l.g(client, "client");
        l.g(tag, "tag");
        Method method = z.class.getMethod("q", new Class[0]);
        method.setAccessible(true);
        Object objInvoke = method.invoke(client, new Object[0]);
        l.e(objInvoke, "null cannot be cast to non-null type okhttp3.Dispatcher");
        p pVar = (p) objInvoke;
        for (InterfaceC2912e interfaceC2912e : pVar.i()) {
            if (l.c(tag, interfaceC2912e.getOriginalRequest().j())) {
                interfaceC2912e.cancel();
                return;
            }
        }
        for (InterfaceC2912e interfaceC2912e2 : pVar.j()) {
            if (l.c(tag, interfaceC2912e2.getOriginalRequest().j())) {
                interfaceC2912e2.cancel();
                return;
            }
        }
    }
}
