package p334v9;

import android.content.Context;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: compiled from: LibraryVersionComponent.java */
    public interface a<T> {
        String a(T t10);
    }

    public static C1738c<?> b(String str, String str2) {
        return C1738c.l(f.a(str, str2), f.class);
    }

    public static C1738c<?> c(final String str, final a<Context> aVar) {
        return C1738c.m(f.class).b(q.k(Context.class)).e(new g() { // from class: v9.g
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return h.d(str, aVar, interfaceC1739d);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f d(String str, a aVar, InterfaceC1739d interfaceC1739d) {
        return f.a(str, aVar.a((Context) interfaceC1739d.a(Context.class)));
    }
}
