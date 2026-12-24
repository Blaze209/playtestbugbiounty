package com.google.firebase.ktx;

import androidx.annotation.Keep;
import app.notifee.core.event.NotificationEvent;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p017ae.C1326p0;
import p017ae.J;
import p029b9.C1738c;
import p029b9.D;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;
import p277rc.C3181o;

/* JADX INFO: compiled from: Firebase.kt */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lb9/c;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lb9/d;", "kotlin.jvm.PlatformType", "c", "Lae/J;", "b", "(Lb9/d;)Lae/J;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    public static final class a<T> implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<T> f28650a = new a<>();

        @Override // p029b9.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final J a(InterfaceC1739d interfaceC1739d) {
            Object objC = interfaceC1739d.c(D.a(p012a9.a.class, Executor.class));
            l.f(objC, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return C1326p0.b((Executor) objC);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lb9/d;", "kotlin.jvm.PlatformType", "c", "Lae/J;", "b", "(Lb9/d;)Lae/J;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    public static final class b<T> implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b<T> f28651a = new b<>();

        @Override // p029b9.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final J a(InterfaceC1739d interfaceC1739d) {
            Object objC = interfaceC1739d.c(D.a(p012a9.c.class, Executor.class));
            l.f(objC, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return C1326p0.b((Executor) objC);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lb9/d;", "kotlin.jvm.PlatformType", "c", "Lae/J;", "b", "(Lb9/d;)Lae/J;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    public static final class c<T> implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c<T> f28652a = new c<>();

        @Override // p029b9.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final J a(InterfaceC1739d interfaceC1739d) {
            Object objC = interfaceC1739d.c(D.a(p012a9.b.class, Executor.class));
            l.f(objC, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return C1326p0.b((Executor) objC);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lb9/d;", "kotlin.jvm.PlatformType", "c", "Lae/J;", "b", "(Lb9/d;)Lae/J;"}, k = 3, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0})
    public static final class d<T> implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d<T> f28653a = new d<>();

        @Override // p029b9.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final J a(InterfaceC1739d interfaceC1739d) {
            Object objC = interfaceC1739d.c(D.a(p012a9.d.class, Executor.class));
            l.f(objC, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return C1326p0.b((Executor) objC);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1738c<?>> getComponents() {
        C1738c c1738cD = C1738c.c(D.a(p012a9.a.class, J.class)).b(q.j(D.a(p012a9.a.class, Executor.class))).e(a.f28650a).d();
        l.f(c1738cD, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C1738c c1738cD2 = C1738c.c(D.a(p012a9.c.class, J.class)).b(q.j(D.a(p012a9.c.class, Executor.class))).e(b.f28651a).d();
        l.f(c1738cD2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C1738c c1738cD3 = C1738c.c(D.a(p012a9.b.class, J.class)).b(q.j(D.a(p012a9.b.class, Executor.class))).e(c.f28652a).d();
        l.f(c1738cD3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        C1738c c1738cD4 = C1738c.c(D.a(p012a9.d.class, J.class)).b(q.j(D.a(p012a9.d.class, Executor.class))).e(d.f28653a).d();
        l.f(c1738cD4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return C3181o.o(c1738cD, c1738cD2, c1738cD3, c1738cD4);
    }
}
