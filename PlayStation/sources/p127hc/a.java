package p127hc;

import Fc.o;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import app.notifee.core.event.BlockStateEvent;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import p017ae.C1300c0;
import p017ae.C1307g;
import p017ae.M;
import p187lc.C2961j;
import p262qc.E;
import p262qc.n;
import p262qc.p;
import p352wc.d;

/* JADX INFO: compiled from: AdvertisingIds.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a)\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Landroid/content/Context;", "context", "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;", "b", "(Landroid/content/Context;Lwc/d;)Ljava/lang/Object;", "Lcom/huawei/hms/ads/identifier/AdvertisingIdClient$Info;", "c", "Lqc/n;", "", "", "a", "Branch-SDK_release"}, k = 2, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: hc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdvertisingIds.kt */
    @f(c = "io.branch.coroutines.AdvertisingIdsKt$getAmazonFireAdvertisingInfoObject$2", f = "AdvertisingIds.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lae/M;", "Lqc/n;", "", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lae/M;)Lqc/n;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class C0412a extends l implements o<M, d<? super n<? extends Integer, ? extends String>>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36677q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36678u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0412a(Context context, d<? super C0412a> dVar) {
            super(2, dVar);
            this.f36678u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d<E> create(Object obj, d<?> dVar) {
            return new C0412a(this.f36678u, dVar);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(M m10, d<? super n<Integer, String>> dVar) {
            return ((C0412a) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f36677q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            try {
                ContentResolver contentResolver = this.f36678u.getContentResolver();
                return new n(kotlin.coroutines.jvm.internal.b.b(Settings.Secure.getInt(contentResolver, "limit_ad_tracking")), Settings.Secure.getString(contentResolver, "advertising_id"));
            } catch (Exception e10) {
                C2961j.j("Caught getAmazonFireAdvertisingInfo exception: " + e10);
                return null;
            }
        }

        @Override // Fc.o
        public /* bridge */ /* synthetic */ Object invoke(M m10, d<? super n<? extends Integer, ? extends String>> dVar) {
            return invoke2(m10, (d<? super n<Integer, String>>) dVar);
        }
    }

    /* JADX INFO: compiled from: AdvertisingIds.kt */
    @f(c = "io.branch.coroutines.AdvertisingIdsKt$getGoogleAdvertisingInfoObject$2", f = "AdvertisingIds.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;", "<anonymous>", "(Lae/M;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class b extends l implements o<M, d<? super AdvertisingIdClient.Info>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36679q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36680u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, d<? super b> dVar) {
            super(2, dVar);
            this.f36680u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d<E> create(Object obj, d<?> dVar) {
            return new b(this.f36680u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, d<? super AdvertisingIdClient.Info> dVar) {
            return ((b) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f36679q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            try {
                return AdvertisingIdClient.getAdvertisingIdInfo(this.f36680u);
            } catch (Exception e10) {
                C2961j.j("Caught getGoogleAdvertisingInfoObject exception: " + e10);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: AdvertisingIds.kt */
    @f(c = "io.branch.coroutines.AdvertisingIdsKt$getHuaweiAdvertisingInfoObject$2", f = "AdvertisingIds.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lcom/huawei/hms/ads/identifier/AdvertisingIdClient$Info;", "<anonymous>", "(Lae/M;)Lcom/huawei/hms/ads/identifier/AdvertisingIdClient$Info;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class c extends l implements o<M, d<? super com.huawei.hms.ads.identifier.AdvertisingIdClient.Info>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36681q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36682u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, d<? super c> dVar) {
            super(2, dVar);
            this.f36682u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d<E> create(Object obj, d<?> dVar) {
            return new c(this.f36682u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, d<? super com.huawei.hms.ads.identifier.AdvertisingIdClient.Info> dVar) {
            return ((c) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f36681q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            try {
                return com.huawei.hms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(this.f36682u);
            } catch (Exception e10) {
                C2961j.j("Caught getHuaweiAdvertisingInfoObject exception: " + e10);
                return null;
            }
        }
    }

    public static final Object a(Context context, d<? super n<Integer, String>> dVar) {
        return C1307g.f(C1300c0.a(), new C0412a(context, null), dVar);
    }

    public static final Object b(Context context, d<? super AdvertisingIdClient.Info> dVar) {
        return C1307g.f(C1300c0.a(), new b(context, null), dVar);
    }

    public static final Object c(Context context, d<? super com.huawei.hms.ads.identifier.AdvertisingIdClient.Info> dVar) {
        return C1307g.f(C1300c0.a(), new c(context, null), dVar);
    }
}
