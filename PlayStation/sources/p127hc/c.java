package p127hc;

import Fc.o;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import app.notifee.core.event.BlockStateEvent;
import com.huawei.hms.ads.installreferrer.api.InstallReferrerClient;
import com.huawei.hms.ads.installreferrer.api.InstallReferrerStateListener;
import com.miui.referrer.api.GetAppsReferrerClient;
import com.miui.referrer.api.GetAppsReferrerStateListener;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;
import p017ae.C1300c0;
import p017ae.C1307g;
import p017ae.C1311i;
import p017ae.C1340x;
import p017ae.InterfaceC1336v;
import p017ae.M;
import p017ae.R0;
import p017ae.U;
import p142ic.InstallReferrerResult;
import p187lc.A;
import p187lc.C2961j;
import p187lc.v;
import p262qc.E;
import p262qc.p;
import p277rc.C3181o;

/* JADX INFO: compiled from: InstallReferrers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Landroid/content/Context;", "context", "Lic/a;", "c", "(Landroid/content/Context;Lwc/d;)Ljava/lang/Object;", "d", "g", "h", "f", "", "fbAppId", "j", "(Landroid/content/Context;Ljava/lang/String;)Lic/a;", "provider", "k", "b", "", "allReferrers", "e", "(Ljava/util/List;)Lic/a;", "latestReferrer", "i", "(Ljava/util/List;Lic/a;)Lic/a;", "Branch-SDK_release"}, k = 2, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
public final class c {

    /* JADX INFO: compiled from: InstallReferrers.kt */
    @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2", f = "InstallReferrers.kt", l = {345, 345, 345, 345, 345}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class a extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private /* synthetic */ Object f36690A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ Context f36691B;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f36692q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f36693u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f36694v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f36695w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f36696x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f36697y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f36698z;

        /* JADX INFO: renamed from: hc.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InstallReferrers.kt */
        @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$googleReferrer$1", f = "InstallReferrers.kt", l = {339}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
        static final class C0414a extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f36699q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Context f36700u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0414a(Context context, p352wc.d<? super C0414a> dVar) {
                super(2, dVar);
                this.f36700u = context;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
                return new C0414a(this.f36700u, dVar);
            }

            @Override // Fc.o
            public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
                return ((C0414a) create(m10, dVar)).invokeSuspend(E.f45250a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = p367xc.b.e();
                int i10 = this.f36699q;
                if (i10 == 0) {
                    p.b(obj);
                    Context context = this.f36700u;
                    this.f36699q = 1;
                    obj = c.c(context, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return obj;
            }
        }

        /* JADX INFO: compiled from: InstallReferrers.kt */
        @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$huaweiReferrer$1", f = "InstallReferrers.kt", l = {340}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
        static final class b extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f36701q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Context f36702u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, p352wc.d<? super b> dVar) {
                super(2, dVar);
                this.f36702u = context;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
                return new b(this.f36702u, dVar);
            }

            @Override // Fc.o
            public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
                return ((b) create(m10, dVar)).invokeSuspend(E.f45250a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = p367xc.b.e();
                int i10 = this.f36701q;
                if (i10 == 0) {
                    p.b(obj);
                    Context context = this.f36702u;
                    this.f36701q = 1;
                    obj = c.d(context, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return obj;
            }
        }

        /* JADX INFO: renamed from: hc.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InstallReferrers.kt */
        @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$metaReferrer$1", f = "InstallReferrers.kt", l = {343}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
        static final class C0415c extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f36703q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Context f36704u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0415c(Context context, p352wc.d<? super C0415c> dVar) {
                super(2, dVar);
                this.f36704u = context;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
                return new C0415c(this.f36704u, dVar);
            }

            @Override // Fc.o
            public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
                return ((C0415c) create(m10, dVar)).invokeSuspend(E.f45250a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = p367xc.b.e();
                int i10 = this.f36703q;
                if (i10 == 0) {
                    p.b(obj);
                    Context context = this.f36704u;
                    this.f36703q = 1;
                    obj = c.f(context, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return obj;
            }
        }

        /* JADX INFO: compiled from: InstallReferrers.kt */
        @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$samsungReferrer$1", f = "InstallReferrers.kt", l = {341}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
        static final class d extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f36705q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Context f36706u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(Context context, p352wc.d<? super d> dVar) {
                super(2, dVar);
                this.f36706u = context;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
                return new d(this.f36706u, dVar);
            }

            @Override // Fc.o
            public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
                return ((d) create(m10, dVar)).invokeSuspend(E.f45250a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = p367xc.b.e();
                int i10 = this.f36705q;
                if (i10 == 0) {
                    p.b(obj);
                    Context context = this.f36706u;
                    this.f36705q = 1;
                    obj = c.g(context, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return obj;
            }
        }

        /* JADX INFO: compiled from: InstallReferrers.kt */
        @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2$xiaomiReferrer$1", f = "InstallReferrers.kt", l = {342}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
        static final class e extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f36707q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Context f36708u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(Context context, p352wc.d<? super e> dVar) {
                super(2, dVar);
                this.f36708u = context;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
                return new e(this.f36708u, dVar);
            }

            @Override // Fc.o
            public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
                return ((e) create(m10, dVar)).invokeSuspend(E.f45250a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = p367xc.b.e();
                int i10 = this.f36707q;
                if (i10 == 0) {
                    p.b(obj);
                    Context context = this.f36708u;
                    this.f36707q = 1;
                    obj = c.h(context, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, p352wc.d<? super a> dVar) {
            super(2, dVar);
            this.f36691B = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            a aVar = new a(this.f36691B, dVar);
            aVar.f36690A = obj;
            return aVar;
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
            return ((a) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0151 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0152  */
        /* JADX WARN: Code duplicated, block: B:30:0x016b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x016c  */
        /* JADX WARN: Code duplicated, block: B:34:0x0183 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0184  */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            U uB;
            InstallReferrerResult[] installReferrerResultArr;
            Object objT;
            U u10;
            U u11;
            int i10;
            U u12;
            InstallReferrerResult[] installReferrerResultArr2;
            Object objT2;
            U u13;
            InstallReferrerResult[] installReferrerResultArr3;
            int i11;
            Object objT3;
            U u14;
            InstallReferrerResult[] installReferrerResultArr4;
            Object objT4;
            InstallReferrerResult[] installReferrerResultArr5;
            int i12;
            InstallReferrerResult[] installReferrerResultArr6;
            Object objT5;
            InstallReferrerResult[] installReferrerResultArr7;
            Object objE = p367xc.b.e();
            int i13 = this.f36698z;
            int i14 = 4;
            int i15 = 2;
            int i16 = 1;
            if (i13 != 0) {
                if (i13 == 1) {
                    i10 = this.f36697y;
                    installReferrerResultArr2 = (InstallReferrerResult[]) this.f36696x;
                    installReferrerResultArr = (InstallReferrerResult[]) this.f36695w;
                    u12 = (U) this.f36694v;
                    U u15 = (U) this.f36693u;
                    U u16 = (U) this.f36692q;
                    u10 = (U) this.f36690A;
                    p.b(obj);
                    u11 = u15;
                    uB = u16;
                    objT = obj;
                } else if (i13 == 2) {
                    i16 = this.f36697y;
                    InstallReferrerResult[] installReferrerResultArr8 = (InstallReferrerResult[]) this.f36695w;
                    installReferrerResultArr3 = (InstallReferrerResult[]) this.f36694v;
                    U u17 = (U) this.f36693u;
                    U u18 = (U) this.f36692q;
                    u13 = (U) this.f36690A;
                    p.b(obj);
                    u11 = u18;
                    u12 = u17;
                    installReferrerResultArr = installReferrerResultArr8;
                    objT2 = obj;
                    installReferrerResultArr[i16] = (InstallReferrerResult) objT2;
                    this.f36690A = u11;
                    this.f36692q = u12;
                    this.f36693u = installReferrerResultArr3;
                    this.f36694v = installReferrerResultArr3;
                    this.f36695w = null;
                    this.f36697y = 2;
                    i11 = 3;
                    this.f36698z = 3;
                    objT3 = u13.T(this);
                    if (objT3 == objE) {
                        return objE;
                    }
                    u14 = u11;
                    installReferrerResultArr4 = installReferrerResultArr3;
                    installReferrerResultArr3[i15] = (InstallReferrerResult) objT3;
                    this.f36690A = u12;
                    this.f36692q = installReferrerResultArr4;
                    this.f36693u = installReferrerResultArr4;
                    this.f36694v = null;
                    this.f36697y = i11;
                    i14 = 4;
                    this.f36698z = 4;
                    objT4 = u14.T(this);
                    if (objT4 == objE) {
                        return objE;
                    }
                    installReferrerResultArr5 = installReferrerResultArr4;
                    i12 = i11;
                    installReferrerResultArr6 = installReferrerResultArr5;
                    installReferrerResultArr6[i12] = (InstallReferrerResult) objT4;
                    this.f36690A = installReferrerResultArr5;
                    this.f36692q = installReferrerResultArr5;
                    this.f36693u = null;
                    this.f36697y = i14;
                    this.f36698z = 5;
                    objT5 = u12.T(this);
                    if (objT5 == objE) {
                        return objE;
                    }
                    installReferrerResultArr7 = installReferrerResultArr5;
                } else if (i13 == 3) {
                    i15 = this.f36697y;
                    InstallReferrerResult[] installReferrerResultArr9 = (InstallReferrerResult[]) this.f36694v;
                    installReferrerResultArr4 = (InstallReferrerResult[]) this.f36693u;
                    U u19 = (U) this.f36692q;
                    u14 = (U) this.f36690A;
                    p.b(obj);
                    u12 = u19;
                    installReferrerResultArr3 = installReferrerResultArr9;
                    i11 = 3;
                    objT3 = obj;
                    installReferrerResultArr3[i15] = (InstallReferrerResult) objT3;
                    this.f36690A = u12;
                    this.f36692q = installReferrerResultArr4;
                    this.f36693u = installReferrerResultArr4;
                    this.f36694v = null;
                    this.f36697y = i11;
                    i14 = 4;
                    this.f36698z = 4;
                    objT4 = u14.T(this);
                    if (objT4 == objE) {
                        return objE;
                    }
                    installReferrerResultArr5 = installReferrerResultArr4;
                    i12 = i11;
                    installReferrerResultArr6 = installReferrerResultArr5;
                    installReferrerResultArr6[i12] = (InstallReferrerResult) objT4;
                    this.f36690A = installReferrerResultArr5;
                    this.f36692q = installReferrerResultArr5;
                    this.f36693u = null;
                    this.f36697y = i14;
                    this.f36698z = 5;
                    objT5 = u12.T(this);
                    if (objT5 == objE) {
                        return objE;
                    }
                    installReferrerResultArr7 = installReferrerResultArr5;
                } else if (i13 == 4) {
                    int i17 = this.f36697y;
                    installReferrerResultArr6 = (InstallReferrerResult[]) this.f36693u;
                    installReferrerResultArr5 = (InstallReferrerResult[]) this.f36692q;
                    U u20 = (U) this.f36690A;
                    p.b(obj);
                    u12 = u20;
                    i12 = i17;
                    objT4 = obj;
                    installReferrerResultArr6[i12] = (InstallReferrerResult) objT4;
                    this.f36690A = installReferrerResultArr5;
                    this.f36692q = installReferrerResultArr5;
                    this.f36693u = null;
                    this.f36697y = i14;
                    this.f36698z = 5;
                    objT5 = u12.T(this);
                    if (objT5 == objE) {
                        return objE;
                    }
                    installReferrerResultArr7 = installReferrerResultArr5;
                } else {
                    if (i13 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i14 = this.f36697y;
                    installReferrerResultArr7 = (InstallReferrerResult[]) this.f36692q;
                    InstallReferrerResult[] installReferrerResultArr10 = (InstallReferrerResult[]) this.f36690A;
                    p.b(obj);
                    installReferrerResultArr5 = installReferrerResultArr10;
                    objT5 = obj;
                }
                installReferrerResultArr7[i14] = (InstallReferrerResult) objT5;
                List listO = C3181o.o(installReferrerResultArr5);
                InstallReferrerResult installReferrerResultE = c.e(listO);
                C2961j.i("All Install Referrers: " + listO);
                C2961j.i("Latest Install Referrer: " + installReferrerResultE);
                return installReferrerResultE;
            }
            p.b(obj);
            M m10 = (M) this.f36690A;
            U uB2 = C1311i.b(m10, null, null, new C0414a(this.f36691B, null), 3, null);
            U uB3 = C1311i.b(m10, null, null, new b(this.f36691B, null), 3, null);
            uB = C1311i.b(m10, null, null, new d(this.f36691B, null), 3, null);
            U uB4 = C1311i.b(m10, null, null, new e(this.f36691B, null), 3, null);
            U uB5 = C1311i.b(m10, null, null, new C0415c(this.f36691B, null), 3, null);
            installReferrerResultArr = new InstallReferrerResult[5];
            this.f36690A = uB3;
            this.f36692q = uB;
            this.f36693u = uB4;
            this.f36694v = uB5;
            this.f36695w = installReferrerResultArr;
            this.f36696x = installReferrerResultArr;
            this.f36697y = 0;
            this.f36698z = 1;
            objT = uB2.T(this);
            if (objT == objE) {
                return objE;
            }
            u10 = uB3;
            u11 = uB4;
            i10 = 0;
            u12 = uB5;
            installReferrerResultArr2 = installReferrerResultArr;
            installReferrerResultArr2[i10] = (InstallReferrerResult) objT;
            this.f36690A = uB;
            this.f36692q = u11;
            this.f36693u = u12;
            this.f36694v = installReferrerResultArr;
            this.f36695w = installReferrerResultArr;
            this.f36696x = null;
            this.f36697y = 1;
            this.f36698z = 2;
            objT2 = u10.T(this);
            if (objT2 == objE) {
                return objE;
            }
            u13 = uB;
            installReferrerResultArr3 = installReferrerResultArr;
            installReferrerResultArr[i16] = (InstallReferrerResult) objT2;
            this.f36690A = u11;
            this.f36692q = u12;
            this.f36693u = installReferrerResultArr3;
            this.f36694v = installReferrerResultArr3;
            this.f36695w = null;
            this.f36697y = 2;
            i11 = 3;
            this.f36698z = 3;
            objT3 = u13.T(this);
            if (objT3 == objE) {
                return objE;
            }
            u14 = u11;
            installReferrerResultArr4 = installReferrerResultArr3;
            installReferrerResultArr3[i15] = (InstallReferrerResult) objT3;
            this.f36690A = u12;
            this.f36692q = installReferrerResultArr4;
            this.f36693u = installReferrerResultArr4;
            this.f36694v = null;
            this.f36697y = i11;
            i14 = 4;
            this.f36698z = 4;
            objT4 = u14.T(this);
            if (objT4 == objE) {
                return objE;
            }
            installReferrerResultArr5 = installReferrerResultArr4;
            i12 = i11;
            installReferrerResultArr6 = installReferrerResultArr5;
            installReferrerResultArr6[i12] = (InstallReferrerResult) objT4;
            this.f36690A = installReferrerResultArr5;
            this.f36692q = installReferrerResultArr5;
            this.f36693u = null;
            this.f36697y = i14;
            this.f36698z = 5;
            objT5 = u12.T(this);
            if (objT5 == objE) {
                return objE;
            }
            installReferrerResultArr7 = installReferrerResultArr5;
            installReferrerResultArr7[i14] = (InstallReferrerResult) objT5;
            List listO2 = C3181o.o(installReferrerResultArr5);
            InstallReferrerResult installReferrerResultE2 = c.e(listO2);
            C2961j.i("All Install Referrers: " + listO2);
            C2961j.i("Latest Install Referrer: " + installReferrerResultE2);
            return installReferrerResultE2;
        }
    }

    /* JADX INFO: compiled from: InstallReferrers.kt */
    @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$getGooglePlayStoreReferrerDetails$2", f = "InstallReferrers.kt", l = {65}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class b extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36709q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36710u;

        /* JADX INFO: compiled from: InstallReferrers.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"hc/c$b$a", "LM3/c;", "", "responseInt", "Lqc/E;", "a", "(I)V", "b", "()V", "Branch-SDK_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
        public static final class a implements M3.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC1336v<InstallReferrerResult> f36711a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ M3.a f36712b;

            a(InterfaceC1336v<InstallReferrerResult> interfaceC1336v, M3.a aVar) {
                this.f36711a = interfaceC1336v;
                this.f36712b = aVar;
            }

            @Override // M3.c
            public void a(int responseInt) {
                C2961j.j("Caught getGooglePlayStoreReferrerDetails onInstallReferrerSetupFinished response code: " + responseInt);
                InstallReferrerResult installReferrerResult = null;
                if (responseInt == 0) {
                    InterfaceC1336v<InstallReferrerResult> interfaceC1336v = this.f36711a;
                    try {
                        M3.d dVarB = this.f36712b.b();
                        installReferrerResult = new InstallReferrerResult(v.Google_Play_Store.d(), dVarB.a(), dVarB.b(), dVarB.c(), false, 16, null);
                    } catch (Exception e10) {
                        C2961j.j("Caught getGooglePlayStoreReferrerDetails installReferrer exception: " + e10);
                    }
                    interfaceC1336v.d1(installReferrerResult);
                } else {
                    this.f36711a.d1(null);
                }
                this.f36712b.a();
            }

            @Override // M3.c
            public void b() {
                if (this.f36711a.t1()) {
                    return;
                }
                this.f36711a.d1(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, p352wc.d<? super b> dVar) {
            super(2, dVar);
            this.f36710u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new b(this.f36710u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
            return ((b) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f36709q;
            try {
                if (i10 == 0) {
                    p.b(obj);
                    InterfaceC1336v interfaceC1336vB = C1340x.b(null, 1, null);
                    M3.a aVarA = M3.a.c(this.f36710u.getApplicationContext()).a();
                    aVarA.d(new a(interfaceC1336vB, aVarA));
                    this.f36709q = 1;
                    obj = interfaceC1336vB.T(this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e10) {
                C2961j.j("Caught getGooglePlayStoreReferrerDetails exception: " + e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: hc.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InstallReferrers.kt */
    @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$getHuaweiAppGalleryReferrerDetails$2", f = "InstallReferrers.kt", l = {118}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class C0416c extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36713q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36714u;

        /* JADX INFO: renamed from: hc.c$c$a */
        /* JADX INFO: compiled from: InstallReferrers.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"hc/c$c$a", "Lcom/huawei/hms/ads/installreferrer/api/InstallReferrerStateListener;", "Branch-SDK_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
        public static final class a implements InstallReferrerStateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC1336v<InstallReferrerResult> f36715a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InstallReferrerClient f36716b;

            a(InterfaceC1336v<InstallReferrerResult> interfaceC1336v, InstallReferrerClient installReferrerClient) {
                this.f36715a = interfaceC1336v;
                this.f36716b = installReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0416c(Context context, p352wc.d<? super C0416c> dVar) {
            super(2, dVar);
            this.f36714u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new C0416c(this.f36714u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
            return ((C0416c) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f36713q;
            try {
                if (i10 == 0) {
                    p.b(obj);
                    if (!p232oc.f.a("com.huawei.hms.ads.installreferrer.api.InstallReferrerClient")) {
                        return null;
                    }
                    InterfaceC1336v interfaceC1336vB = C1340x.b(null, 1, null);
                    InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this.f36714u).build();
                    installReferrerClientBuild.startConnection(new a(interfaceC1336vB, installReferrerClientBuild));
                    this.f36713q = 1;
                    obj = interfaceC1336vB.T(this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e10) {
                C2961j.j("Caught getHuaweiAppGalleryReferrerDetails exception: " + e10);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: InstallReferrers.kt */
    @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$getMetaInstallReferrerDetails$2", f = "InstallReferrers.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class d extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36717q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36718u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, p352wc.d<? super d> dVar) {
            super(2, dVar);
            this.f36718u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new d(this.f36718u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
            return ((d) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p367xc.b.e();
            if (this.f36717q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.b(obj);
            InstallReferrerResult installReferrerResultJ = null;
            try {
                String fbAppID = A.f39230k;
                if (fbAppID == null || fbAppID.length() == 0) {
                    C2961j.a("No Facebook App ID provided. Can't check for Meta Install Referrer");
                } else {
                    Context context = this.f36718u;
                    kotlin.jvm.internal.l.f(fbAppID, "fbAppID");
                    installReferrerResultJ = c.j(context, fbAppID);
                }
            } catch (Exception e10) {
                C2961j.b("Exception in getMetaInstallReferrerDetails: " + e10);
            }
            return installReferrerResultJ;
        }
    }

    /* JADX INFO: compiled from: InstallReferrers.kt */
    @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$getSamsungGalaxyStoreReferrerDetails$2", f = "InstallReferrers.kt", l = {175}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class e extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36719q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36720u;

        /* JADX INFO: compiled from: InstallReferrers.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"hc/c$e$a", "Lcom/samsung/android/sdk/sinstallreferrer/api/InstallReferrerStateListener;", "Branch-SDK_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
        public static final class a implements com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerStateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC1336v<InstallReferrerResult> f36721a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient f36722b;

            a(InterfaceC1336v<InstallReferrerResult> interfaceC1336v, com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient installReferrerClient) {
                this.f36721a = interfaceC1336v;
                this.f36722b = installReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, p352wc.d<? super e> dVar) {
            super(2, dVar);
            this.f36720u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new e(this.f36720u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
            return ((e) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f36719q;
            try {
                if (i10 == 0) {
                    p.b(obj);
                    if (!p232oc.f.a("com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient")) {
                        return null;
                    }
                    InterfaceC1336v interfaceC1336vB = C1340x.b(null, 1, null);
                    com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient installReferrerClientBuild = com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient.newBuilder(this.f36720u).build();
                    installReferrerClientBuild.startConnection(new a(interfaceC1336vB, installReferrerClientBuild));
                    this.f36719q = 1;
                    obj = interfaceC1336vB.T(this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e10) {
                C2961j.j("Caught getSamsungGalaxyStoreReferrerDetails exception: " + e10);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: InstallReferrers.kt */
    @kotlin.coroutines.jvm.internal.f(c = "io.branch.coroutines.InstallReferrersKt$getXiaomiGetAppsReferrerDetails$2", f = "InstallReferrers.kt", l = {226}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lae/M;", "Lic/a;", "<anonymous>", "(Lae/M;)Lic/a;"}, k = 3, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0})
    static final class f extends l implements o<M, p352wc.d<? super InstallReferrerResult>, Object> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f36723q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f36724u;

        /* JADX INFO: compiled from: InstallReferrers.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"hc/c$f$a", "Lcom/miui/referrer/api/GetAppsReferrerStateListener;", "Branch-SDK_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
        public static final class a implements GetAppsReferrerStateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC1336v<InstallReferrerResult> f36725a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ GetAppsReferrerClient f36726b;

            a(InterfaceC1336v<InstallReferrerResult> interfaceC1336v, GetAppsReferrerClient getAppsReferrerClient) {
                this.f36725a = interfaceC1336v;
                this.f36726b = getAppsReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, p352wc.d<? super f> dVar) {
            super(2, dVar);
            this.f36724u = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final p352wc.d<E> create(Object obj, p352wc.d<?> dVar) {
            return new f(this.f36724u, dVar);
        }

        @Override // Fc.o
        public final Object invoke(M m10, p352wc.d<? super InstallReferrerResult> dVar) {
            return ((f) create(m10, dVar)).invokeSuspend(E.f45250a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = p367xc.b.e();
            int i10 = this.f36723q;
            try {
                if (i10 == 0) {
                    p.b(obj);
                    if (!p232oc.f.a("com.miui.referrer.api.GetAppsReferrerClient")) {
                        return null;
                    }
                    InterfaceC1336v interfaceC1336vB = C1340x.b(null, 1, null);
                    GetAppsReferrerClient getAppsReferrerClientBuild = GetAppsReferrerClient.Companion.newBuilder(this.f36724u).build();
                    getAppsReferrerClientBuild.startConnection(new a(interfaceC1336vB, getAppsReferrerClientBuild));
                    this.f36723q = 1;
                    obj = interfaceC1336vB.T(this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.b(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e10) {
                C2961j.j("Caught getXiaomiGetAppsReferrerDetails exception: " + e10);
                return null;
            }
        }
    }

    public static final Object b(Context context, p352wc.d<? super InstallReferrerResult> dVar) {
        return R0.c(new a(context, null), dVar);
    }

    public static final Object c(Context context, p352wc.d<? super InstallReferrerResult> dVar) {
        return C1307g.f(C1300c0.a(), new b(context, null), dVar);
    }

    public static final Object d(Context context, p352wc.d<? super InstallReferrerResult> dVar) {
        return C1307g.f(C1300c0.a(), new C0416c(context, null), dVar);
    }

    public static final InstallReferrerResult e(List<InstallReferrerResult> allReferrers) {
        Object obj;
        kotlin.jvm.internal.l.g(allReferrers, "allReferrers");
        Iterator it = C3181o.d0(allReferrers).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long latestInstallTimestamp = ((InstallReferrerResult) next).getLatestInstallTimestamp();
                do {
                    Object next2 = it.next();
                    long latestInstallTimestamp2 = ((InstallReferrerResult) next2).getLatestInstallTimestamp();
                    if (latestInstallTimestamp < latestInstallTimestamp2) {
                        next = next2;
                        latestInstallTimestamp = latestInstallTimestamp2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        InstallReferrerResult installReferrerResult = (InstallReferrerResult) obj;
        List listD0 = C3181o.d0(allReferrers);
        if (listD0 == null || !listD0.isEmpty()) {
            Iterator it2 = listD0.iterator();
            while (it2.hasNext()) {
                if (kotlin.jvm.internal.l.c(((InstallReferrerResult) it2.next()).getAppStore(), v.Meta_Install_Referrer.d())) {
                    kotlin.jvm.internal.l.d(installReferrerResult);
                    return i(allReferrers, installReferrerResult);
                }
            }
        }
        return installReferrerResult;
    }

    public static final Object f(Context context, p352wc.d<? super InstallReferrerResult> dVar) {
        return C1307g.f(C1300c0.a(), new d(context, null), dVar);
    }

    public static final Object g(Context context, p352wc.d<? super InstallReferrerResult> dVar) {
        return C1307g.f(C1300c0.a(), new e(context, null), dVar);
    }

    public static final Object h(Context context, p352wc.d<? super InstallReferrerResult> dVar) {
        return C1307g.f(C1300c0.a(), new f(context, null), dVar);
    }

    private static final InstallReferrerResult i(List<InstallReferrerResult> list, InstallReferrerResult installReferrerResult) {
        Object next;
        Object next2;
        Object next3;
        Iterator it = C3181o.d0(list).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it.next();
        } while (!kotlin.jvm.internal.l.c(((InstallReferrerResult) next2).getAppStore(), v.Meta_Install_Referrer.d()));
        InstallReferrerResult installReferrerResult2 = (InstallReferrerResult) next2;
        kotlin.jvm.internal.l.d(installReferrerResult2);
        if (installReferrerResult2.getIsClickThrough()) {
            return (kotlin.jvm.internal.l.c(installReferrerResult.getAppStore(), v.Google_Play_Store.d()) && installReferrerResult.getLatestClickTimestamp() == installReferrerResult2.getLatestClickTimestamp()) ? installReferrerResult2 : installReferrerResult;
        }
        Iterator it2 = C3181o.d0(list).iterator();
        do {
            if (!it2.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it2.next();
        } while (!kotlin.jvm.internal.l.c(((InstallReferrerResult) next3).getAppStore(), v.Google_Play_Store.d()));
        InstallReferrerResult installReferrerResult3 = (InstallReferrerResult) next3;
        if (installReferrerResult3 != null && installReferrerResult3.getLatestClickTimestamp() == 0) {
            return installReferrerResult2;
        }
        List listD0 = C3181o.d0(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!kotlin.jvm.internal.l.c(((InstallReferrerResult) obj).getAppStore(), v.Meta_Install_Referrer.d())) {
                arrayList.add(obj);
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                long latestInstallTimestamp = ((InstallReferrerResult) next).getLatestInstallTimestamp();
                do {
                    Object next4 = it3.next();
                    long latestInstallTimestamp2 = ((InstallReferrerResult) next4).getLatestInstallTimestamp();
                    if (latestInstallTimestamp < latestInstallTimestamp2) {
                        next = next4;
                        latestInstallTimestamp = latestInstallTimestamp2;
                    }
                } while (it3.hasNext());
            }
        }
        return (InstallReferrerResult) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstallReferrerResult j(Context context, String str) throws IOException {
        String str2 = "content://com.facebook.katana.provider.InstallReferrerProvider/" + str;
        InstallReferrerResult installReferrerResultK = k(context, str2);
        InstallReferrerResult installReferrerResultK2 = k(context, "content://com.instagram.contentprovider.InstallReferrerProvider/" + str);
        if (installReferrerResultK == null || installReferrerResultK2 == null) {
            if (installReferrerResultK != null) {
                return installReferrerResultK;
            }
        } else if (installReferrerResultK.getLatestClickTimestamp() > installReferrerResultK2.getLatestClickTimestamp()) {
            return installReferrerResultK;
        }
        return installReferrerResultK2;
    }

    private static final InstallReferrerResult k(Context context, String str) throws IOException {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{"install_referrer", "is_ct", "actual_timestamp"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst()) {
                C2961j.a("getMetaInstallReferrerDetails - cursor is empty or null for provider " + str);
                Cc.a.a(cursorQuery, null);
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("actual_timestamp");
            int columnIndex2 = cursorQuery.getColumnIndex("is_ct");
            int columnIndex3 = cursorQuery.getColumnIndex("install_referrer");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                long j10 = cursorQuery.getLong(columnIndex);
                boolean z10 = cursorQuery.getInt(columnIndex2) == 1;
                String string = cursorQuery.getString(columnIndex3);
                try {
                    String strDecode = URLDecoder.decode(string, "UTF-8");
                    kotlin.jvm.internal.l.f(strDecode, "decode(installReferrerString, \"UTF-8\")");
                    String strL0 = Zd.l.L0(strDecode, "utm_content=", "");
                    if (strL0.length() == 0) {
                        C2961j.j("getMetaInstallReferrerDetails - utm_content is empty for provider " + str);
                        Cc.a.a(cursorQuery, null);
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("getMetaInstallReferrerDetails - Got Meta Install Referrer as ");
                    sb2.append(z10 ? "click-through" : "view-through");
                    sb2.append(" from provider ");
                    sb2.append(str);
                    sb2.append(": ");
                    sb2.append(string);
                    C2961j.c(sb2.toString());
                    try {
                        InstallReferrerResult installReferrerResult = new InstallReferrerResult(v.Meta_Install_Referrer.d(), new JSONObject(strL0).getLong("t"), string, j10, z10);
                        Cc.a.a(cursorQuery, null);
                        return installReferrerResult;
                    } catch (JSONException e10) {
                        C2961j.j("getMetaInstallReferrerDetails - JSONException in queryProvider: " + e10);
                        Cc.a.a(cursorQuery, null);
                        return null;
                    }
                } catch (IllegalArgumentException e11) {
                    C2961j.j("getMetaInstallReferrerDetails - Error decoding URL: " + e11);
                    Cc.a.a(cursorQuery, null);
                    return null;
                }
            }
            C2961j.j("getMetaInstallReferrerDetails - Required column not found in cursor for provider " + str);
            Cc.a.a(cursorQuery, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Cc.a.a(cursorQuery, th);
                throw th2;
            }
        }
    }
}
