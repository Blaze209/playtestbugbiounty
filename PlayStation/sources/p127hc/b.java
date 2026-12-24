package p127hc;

import Fc.o;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import app.notifee.core.event.BlockStateEvent;
import ie.g;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import p017ae.C1300c0;
import p017ae.C1307g;
import p017ae.M;
import p187lc.C2955d;
import p187lc.C2961j;
import p262qc.E;
import p262qc.p;
import p352wc.d;

/* JADX INFO: compiled from: DeviceSignals.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;Lwc/d;)Ljava/lang/Object;", "c", "Lie/a;", "a", "Lie/a;", "()Lie/a;", "mutex", "Branch-SDK_release"}, k = 2, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ie.a f36683a = g.b(false, 1, null);

    /* JADX INFO: compiled from: DeviceSignals.kt */
    @f(c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentAsync$2", f = "DeviceSignals.kt", l = {90}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "", "<anonymous>", "(Lae/M;)Ljava/lang/String;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class a extends l implements o<M, d<? super String>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f36684q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f36685u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f36686v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f36687w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, d<? super a> dVar) {
            super(2, dVar);
            this.f36687w = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d<E> create(Object obj, d<?> dVar) {
            return new a(this.f36687w, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, d<? super String> dVar) {
            return ((a) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ie.a aVarA;
            Context context;
            String defaultUserAgent;
            Object objE = p367xc.b.e();
            int i10 = this.f36686v;
            if (i10 == 0) {
                p.b(obj);
                aVarA = b.a();
                Context context2 = this.f36687w;
                this.f36684q = aVarA;
                this.f36685u = context2;
                this.f36686v = 1;
                if (aVarA.b(null, this) == objE) {
                    return objE;
                }
                context = context2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) this.f36685u;
                aVarA = (ie.a) this.f36684q;
                p.b(obj);
            }
            try {
                if (TextUtils.isEmpty(C2955d.f39396x)) {
                    try {
                        C2961j.i("Begin getUserAgentAsync " + Thread.currentThread());
                        defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                        try {
                            C2961j.i("End getUserAgentAsync " + Thread.currentThread() + ' ' + defaultUserAgent);
                        } catch (Exception e10) {
                            e = e10;
                            C2961j.b("Failed to retrieve userAgent string. " + e.getMessage());
                        }
                    } catch (Exception e11) {
                        e = e11;
                        defaultUserAgent = null;
                    }
                } else {
                    C2961j.i("UserAgent cached " + C2955d.f39396x);
                    defaultUserAgent = C2955d.f39396x;
                }
                return defaultUserAgent;
            } finally {
                aVarA.c(null);
            }
        }
    }

    /* JADX INFO: renamed from: hc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceSignals.kt */
    @f(c = "io.branch.coroutines.DeviceSignalsKt$getUserAgentSync$2", f = "DeviceSignals.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "", "<anonymous>", "(Lae/M;)Ljava/lang/String;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class C0413b extends l implements o<M, d<? super String>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36688q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36689u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0413b(Context context, d<? super C0413b> dVar) {
            super(2, dVar);
            this.f36689u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d<E> create(Object obj, d<?> dVar) {
            return new C0413b(this.f36689u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, d<? super String> dVar) {
            return ((C0413b) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f36688q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            if (!TextUtils.isEmpty(C2955d.f39396x)) {
                C2961j.i("UserAgent cached " + C2955d.f39396x);
                return C2955d.f39396x;
            }
            String userAgentString = null;
            try {
                C2961j.i("Begin getUserAgentSync " + Thread.currentThread());
                WebView webView = new WebView(this.f36689u);
                userAgentString = webView.getSettings().getUserAgentString();
                webView.destroy();
                C2961j.i("End getUserAgentSync " + Thread.currentThread() + ' ' + userAgentString);
                return userAgentString;
            } catch (Exception e10) {
                C2961j.b("Failed to retrieve userAgent string. " + e10.getMessage());
                return userAgentString;
            }
        }
    }

    public static final ie.a a() {
        return f36683a;
    }

    public static final Object b(Context context, d<? super String> dVar) {
        return C1307g.f(C1300c0.a(), new a(context, null), dVar);
    }

    public static final Object c(Context context, d<? super String> dVar) {
        return C1307g.f(C1300c0.c(), new C0413b(context, null), dVar);
    }
}
