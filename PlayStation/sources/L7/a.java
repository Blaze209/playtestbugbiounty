package L7;

import L7.a.d;
import M7.C0852b;
import M7.C0860j;
import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.InterfaceC2021f;
import com.google.android.gms.common.api.internal.InterfaceC2031m;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0076a f5605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f5606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5607c;

    /* JADX INFO: renamed from: L7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static abstract class AbstractC0076a<T extends f, O> extends e<T, O> {
        @Deprecated
        public T a(Context context, Looper looper, C0852b c0852b, O o10, L7.g.a aVar, L7.g.b bVar) {
            return (T) b(context, looper, c0852b, o10, aVar, bVar);
        }

        public T b(Context context, Looper looper, C0852b c0852b, O o10, InterfaceC2021f interfaceC2021f, InterfaceC2031m interfaceC2031m) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface b {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class c<C extends b> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f5608b = new c(null);

        /* JADX INFO: renamed from: L7.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public interface InterfaceC0077a extends d {
            Account g();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public interface b extends d {
            GoogleSignInAccount c();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public static final class c implements d {
            private c() {
            }

            /* synthetic */ c(p pVar) {
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static abstract class e<T extends b, O> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface f extends b {
        void a();

        boolean g();

        Set<Scope> h();

        void i(IAccountAccessor iAccountAccessor, Set<Scope> set);

        void j(String str);

        boolean k();

        String l();

        void m(com.google.android.gms.common.internal.a.c cVar);

        void n(com.google.android.gms.common.internal.a.e eVar);

        boolean o();

        int p();

        com.google.android.gms.common.c[] q();

        String r();

        boolean s();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> a(String str, AbstractC0076a<C, O> abstractC0076a, g<C> gVar) {
        C0860j.m(abstractC0076a, "Cannot construct an Api with a null ClientBuilder");
        C0860j.m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f5607c = str;
        this.f5605a = abstractC0076a;
        this.f5606b = gVar;
    }

    public final AbstractC0076a a() {
        return this.f5605a;
    }

    public final c b() {
        return this.f5606b;
    }

    public final String c() {
        return this.f5607c;
    }
}
