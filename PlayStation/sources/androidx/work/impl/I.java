package androidx.work.impl;

import M2.C0850d;
import M2.RunnableC0849c;
import app.notifee.core.event.NotificationEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: WorkerUpdater.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0016\u001a\u00020\u0015*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/work/impl/r;", "processor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/a;", "configuration", "", "Landroidx/work/impl/t;", "schedulers", "LL2/u;", "newWorkSpec", "", "", "tags", "LG2/t$a;", "f", "(Landroidx/work/impl/r;Landroidx/work/impl/WorkDatabase;Landroidx/work/a;Ljava/util/List;LL2/u;Ljava/util/Set;)LG2/t$a;", "Landroidx/work/impl/E;", "name", "LG2/u;", "workRequest", "LG2/l;", "c", "(Landroidx/work/impl/E;Ljava/lang/String;LG2/u;)LG2/l;", "Landroidx/work/impl/o;", "message", "Lqc/E;", "e", "(Landroidx/work/impl/o;Ljava/lang/String;)V", "work-runtime_release"}, k = 2, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class I {

    /* JADX INFO: compiled from: WorkerUpdater.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lqc/E;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
    static final class a extends kotlin.jvm.internal.n implements Fc.a<p262qc.E> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ G2.u f21229q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ E f21230u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f21231v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ o f21232w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(G2.u uVar, E e10, String str, o oVar) {
            super(0);
            this.f21229q = uVar;
            this.f21230u = e10;
            this.f21231v = str;
            this.f21232w = oVar;
        }

        @Override // Fc.a
        public /* bridge */ /* synthetic */ p262qc.E invoke() {
            invoke2();
            return p262qc.E.f45250a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            new RunnableC0849c(new x(this.f21230u, this.f21231v, G2.d.KEEP, C3181o.e(this.f21229q)), this.f21232w).run();
        }
    }

    /* JADX INFO: compiled from: WorkerUpdater.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LL2/u;", "spec", "", "a", "(LL2/u;)Ljava/lang/String;"}, k = 3, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1})
    static final class b extends kotlin.jvm.internal.n implements Function1<L2.u, String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f21233q = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(L2.u spec) {
            kotlin.jvm.internal.l.g(spec, "spec");
            return spec.j() ? "Periodic" : "OneTime";
        }
    }

    public static final G2.l c(final E e10, final String name, final G2.u workRequest) {
        kotlin.jvm.internal.l.g(e10, "<this>");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(workRequest, "workRequest");
        final o oVar = new o();
        final a aVar = new a(workRequest, e10, name, oVar);
        e10.w().b().execute(new Runnable() { // from class: androidx.work.impl.G
            @Override // java.lang.Runnable
            public final void run() {
                I.d(e10, name, oVar, aVar, workRequest);
            }
        });
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(E this_enqueueUniquelyNamedPeriodic, String name, o operation, Fc.a enqueueNew, G2.u workRequest) {
        kotlin.jvm.internal.l.g(this_enqueueUniquelyNamedPeriodic, "$this_enqueueUniquelyNamedPeriodic");
        kotlin.jvm.internal.l.g(name, "$name");
        kotlin.jvm.internal.l.g(operation, "$operation");
        kotlin.jvm.internal.l.g(enqueueNew, "$enqueueNew");
        kotlin.jvm.internal.l.g(workRequest, "$workRequest");
        L2.v vVarJ = this_enqueueUniquelyNamedPeriodic.v().J();
        List<L2.u.IdAndState> listE = vVarJ.e(name);
        if (listE.size() > 1) {
            e(operation, "Can't apply UPDATE policy to the chains of work.");
            return;
        }
        L2.u.IdAndState idAndState = (L2.u.IdAndState) C3181o.i0(listE);
        if (idAndState == null) {
            enqueueNew.invoke();
            return;
        }
        L2.u uVarQ = vVarJ.q(idAndState.id);
        if (uVarQ == null) {
            operation.a(new G2.l.b.a(new IllegalStateException("WorkSpec with " + idAndState.id + ", that matches a name \"" + name + "\", wasn't found")));
            return;
        }
        if (!uVarQ.j()) {
            e(operation, "Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            return;
        }
        if (idAndState.state == G2.s.a.CANCELLED) {
            vVarJ.a(idAndState.id);
            enqueueNew.invoke();
            return;
        }
        L2.u workSpec = workRequest.getWorkSpec();
        L2.u uVarD = workSpec.d((1048574 & 1) != 0 ? workSpec.id : idAndState.id, (1048574 & 2) != 0 ? workSpec.state : null, (1048574 & 4) != 0 ? workSpec.workerClassName : null, (1048574 & 8) != 0 ? workSpec.inputMergerClassName : null, (1048574 & 16) != 0 ? workSpec.input : null, (1048574 & 32) != 0 ? workSpec.output : null, (1048574 & 64) != 0 ? workSpec.initialDelay : 0L, (1048574 & 128) != 0 ? workSpec.intervalDuration : 0L, (1048574 & 256) != 0 ? workSpec.flexDuration : 0L, (1048574 & 512) != 0 ? workSpec.constraints : null, (1048574 & 1024) != 0 ? workSpec.runAttemptCount : 0, (1048574 & 2048) != 0 ? workSpec.backoffPolicy : null, (1048574 & 4096) != 0 ? workSpec.backoffDelayDuration : 0L, (1048574 & 8192) != 0 ? workSpec.lastEnqueueTime : 0L, (1048574 & 16384) != 0 ? workSpec.minimumRetentionDuration : 0L, (1048574 & 32768) != 0 ? workSpec.scheduleRequestedAt : 0L, (1048574 & 65536) != 0 ? workSpec.expedited : false, (131072 & 1048574) != 0 ? workSpec.outOfQuotaPolicy : null, (1048574 & 262144) != 0 ? workSpec.periodCount : 0, (1048574 & 524288) != 0 ? workSpec.generation : 0);
        try {
            r processor = this_enqueueUniquelyNamedPeriodic.s();
            kotlin.jvm.internal.l.f(processor, "processor");
            WorkDatabase workDatabase = this_enqueueUniquelyNamedPeriodic.v();
            kotlin.jvm.internal.l.f(workDatabase, "workDatabase");
            androidx.work.a configuration = this_enqueueUniquelyNamedPeriodic.o();
            kotlin.jvm.internal.l.f(configuration, "configuration");
            List<t> schedulers = this_enqueueUniquelyNamedPeriodic.t();
            kotlin.jvm.internal.l.f(schedulers, "schedulers");
            f(processor, workDatabase, configuration, schedulers, uVarD, workRequest.c());
            operation.a(G2.l.f2953a);
        } catch (Throwable th) {
            operation.a(new G2.l.b.a(th));
        }
    }

    private static final void e(o oVar, String str) {
        oVar.a(new G2.l.b.a(new UnsupportedOperationException(str)));
    }

    private static final G2.t.a f(r rVar, final WorkDatabase workDatabase, androidx.work.a aVar, final List<? extends t> list, final L2.u uVar, final Set<String> set) {
        final String str = uVar.id;
        final L2.u uVarQ = workDatabase.J().q(str);
        if (uVarQ == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (uVarQ.state.d()) {
            return G2.t.a.NOT_APPLIED;
        }
        if (uVarQ.j() ^ uVar.j()) {
            b bVar = b.f21233q;
            throw new UnsupportedOperationException("Can't update " + bVar.invoke(uVarQ) + " Worker to " + bVar.invoke(uVar) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zK = rVar.k(str);
        if (!zK) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((t) it.next()).d(str);
            }
        }
        workDatabase.A(new Runnable() { // from class: androidx.work.impl.H
            @Override // java.lang.Runnable
            public final void run() {
                I.g(workDatabase, uVar, uVarQ, list, str, set, zK);
            }
        });
        if (!zK) {
            u.b(aVar, workDatabase, list);
        }
        return zK ? G2.t.a.APPLIED_FOR_NEXT_RUN : G2.t.a.APPLIED_IMMEDIATELY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(WorkDatabase workDatabase, L2.u newWorkSpec, L2.u oldWorkSpec, List schedulers, String workSpecId, Set tags, boolean z10) {
        kotlin.jvm.internal.l.g(workDatabase, "$workDatabase");
        kotlin.jvm.internal.l.g(newWorkSpec, "$newWorkSpec");
        kotlin.jvm.internal.l.g(oldWorkSpec, "$oldWorkSpec");
        kotlin.jvm.internal.l.g(schedulers, "$schedulers");
        kotlin.jvm.internal.l.g(workSpecId, "$workSpecId");
        kotlin.jvm.internal.l.g(tags, "$tags");
        L2.v vVarJ = workDatabase.J();
        L2.z zVarK = workDatabase.K();
        vVarJ.f(C0850d.a(schedulers, newWorkSpec.d((1048574 & 1) != 0 ? newWorkSpec.id : null, (1048574 & 2) != 0 ? newWorkSpec.state : oldWorkSpec.state, (1048574 & 4) != 0 ? newWorkSpec.workerClassName : null, (1048574 & 8) != 0 ? newWorkSpec.inputMergerClassName : null, (1048574 & 16) != 0 ? newWorkSpec.input : null, (1048574 & 32) != 0 ? newWorkSpec.output : null, (1048574 & 64) != 0 ? newWorkSpec.initialDelay : 0L, (1048574 & 128) != 0 ? newWorkSpec.intervalDuration : 0L, (1048574 & 256) != 0 ? newWorkSpec.flexDuration : 0L, (1048574 & 512) != 0 ? newWorkSpec.constraints : null, (1048574 & 1024) != 0 ? newWorkSpec.runAttemptCount : oldWorkSpec.runAttemptCount, (1048574 & 2048) != 0 ? newWorkSpec.backoffPolicy : null, (1048574 & 4096) != 0 ? newWorkSpec.backoffDelayDuration : 0L, (1048574 & 8192) != 0 ? newWorkSpec.lastEnqueueTime : oldWorkSpec.lastEnqueueTime, (1048574 & 16384) != 0 ? newWorkSpec.minimumRetentionDuration : 0L, (1048574 & 32768) != 0 ? newWorkSpec.scheduleRequestedAt : 0L, (1048574 & 65536) != 0 ? newWorkSpec.expedited : false, (131072 & 1048574) != 0 ? newWorkSpec.outOfQuotaPolicy : null, (1048574 & 262144) != 0 ? newWorkSpec.periodCount : 0, (1048574 & 524288) != 0 ? newWorkSpec.generation : oldWorkSpec.getGeneration() + 1)));
        zVarK.d(workSpecId);
        zVarK.c(workSpecId, tags);
        if (z10) {
            return;
        }
        vVarJ.d(workSpecId, -1L);
        workDatabase.I().a(workSpecId);
    }
}
