package Ld;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function1;
import p262qc.E;

/* JADX INFO: compiled from: LockBasedStorageManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements Ld.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5672d = Zd.l.X0(f.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ld.n f5673e = new a("NO_LOCKS", InterfaceC0080f.f5682a, Ld.e.f5671b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Ld.k f5674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0080f f5675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5676c;

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    static class a extends f {
        a(String str, InterfaceC0080f interfaceC0080f, Ld.k kVar) {
            super(str, interfaceC0080f, kVar, null);
        }

        private static /* synthetic */ void j(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 1 ? 3 : 2];
            if (i10 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i10 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // Ld.f
        protected <K, V> o<V> p(String str, K k10) {
            if (str == null) {
                j(0);
            }
            o<V> oVarA = o.a();
            if (oVarA == null) {
                j(1);
            }
            return oVarA;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    class b<T> extends j<T> {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Object f5677w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, Fc.a aVar, Object obj) {
            super(fVar, aVar);
            this.f5677w = obj;
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // Ld.f.h
        protected o<T> c(boolean z10) {
            o<T> oVarD = o.d(this.f5677w);
            if (oVarD == null) {
                a(0);
            }
            return oVarD;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    class c<T> extends k<T> {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Function1 f5679x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Function1 f5680y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f fVar, Fc.a aVar, Function1 function1, Function1 function2) {
            super(fVar, aVar);
            this.f5679x = function1;
            this.f5680y = function2;
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i10 != 2 ? 2 : 3];
            if (i10 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i10 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i10 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // Ld.f.h
        protected o<T> c(boolean z10) {
            Function1 function1 = this.f5679x;
            if (function1 == null) {
                o<T> oVarC = super.c(z10);
                if (oVarC == null) {
                    a(0);
                }
                return oVarC;
            }
            o<T> oVarD = o.d(function1.invoke(Boolean.valueOf(z10)));
            if (oVarD == null) {
                a(1);
            }
            return oVarD;
        }

        @Override // Ld.f.i
        protected void d(T t10) {
            if (t10 == null) {
                a(2);
            }
            this.f5680y.invoke(t10);
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class d<K, V> extends e<K, V> implements Ld.a<K, V> {
        /* synthetic */ d(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // Ld.f.e, Ld.a
        public V a(K k10, Fc.a<? extends V> aVar) {
            if (aVar == null) {
                b(2);
            }
            V v10 = (V) super.a(k10, aVar);
            if (v10 == null) {
                b(3);
            }
            return v10;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private d(f fVar, ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(fVar, concurrentMap, null);
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class e<K, V> extends l<g<K, V>, V> implements Ld.b<K, V> {

        /* JADX INFO: compiled from: LockBasedStorageManager.java */
        class a implements Function1<g<K, V>, V> {
            a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public V invoke(g<K, V> gVar) {
                return (V) ((g) gVar).f5684b.invoke();
            }
        }

        /* synthetic */ e(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i10 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public V a(K k10, Fc.a<? extends V> aVar) {
            if (aVar == null) {
                b(2);
            }
            return invoke(new g(k10, aVar));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private e(f fVar, ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(fVar, concurrentMap, new a());
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    /* JADX INFO: renamed from: Ld.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public interface InterfaceC0080f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final InterfaceC0080f f5682a = new a();

        /* JADX INFO: renamed from: Ld.f$f$a */
        /* JADX INFO: compiled from: LockBasedStorageManager.java */
        static class a implements InterfaceC0080f {
            a() {
            }

            private static /* synthetic */ void b(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // Ld.f.InterfaceC0080f
            public RuntimeException a(Throwable th) {
                if (th == null) {
                    b(0);
                }
                throw Wd.d.b(th);
            }
        }

        RuntimeException a(Throwable th);
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class g<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f5683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Fc.a<? extends V> f5684b;

        public g(K k10, Fc.a<? extends V> aVar) {
            this.f5683a = k10;
            this.f5684b = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f5683a.equals(((g) obj).f5683a);
        }

        public int hashCode() {
            return this.f5683a.hashCode();
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static abstract class i<T> extends h<T> {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private volatile Ld.l<T> f5688w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(f fVar, Fc.a<? extends T> aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
            this.f5688w = null;
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Ld.f.h
        protected final void b(T t10) {
            this.f5688w = new Ld.l<>(t10);
            try {
                d(t10);
            } finally {
                this.f5688w = null;
            }
        }

        protected abstract void d(T t10);

        @Override // Ld.f.h, Fc.a
        public T invoke() {
            Ld.l<T> lVar = this.f5688w;
            return (lVar == null || !lVar.b()) ? (T) super.invoke() : lVar.a();
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class j<T> extends h<T> implements Ld.i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(f fVar, Fc.a<? extends T> aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // Ld.f.h, Fc.a
        public T invoke() {
            T t10 = (T) super.invoke();
            if (t10 == null) {
                a(2);
            }
            return t10;
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static abstract class k<T> extends i<T> implements Ld.i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(f fVar, Fc.a<? extends T> aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // Ld.f.i, Ld.f.h, Fc.a
        public T invoke() {
            T t10 = (T) super.invoke();
            if (t10 == null) {
                a(2);
            }
            return t10;
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class l<K, V> implements Ld.h<K, V> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final f f5689q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final ConcurrentMap<K, Object> f5690u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final Function1<? super K, ? extends V> f5691v;

        public l(f fVar, ConcurrentMap<K, Object> concurrentMap, Function1<? super K, ? extends V> function1) {
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (function1 == null) {
                b(2);
            }
            this.f5689q = fVar;
            this.f5690u = concurrentMap;
            this.f5691v = function1;
        }

        private static /* synthetic */ void b(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        private AssertionError c(K k10, Object obj) {
            return (AssertionError) f.q(new AssertionError("Inconsistent key detected. " + n.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k10 + " under " + this.f5689q));
        }

        private AssertionError d(K k10, Object obj) {
            AssertionError assertionError = (AssertionError) f.q(new AssertionError("Race condition detected on input " + k10 + ". Old value is " + obj + " under " + this.f5689q));
            if (assertionError == null) {
                b(4);
            }
            return assertionError;
        }

        private AssertionError i(K k10, Throwable th) {
            return (AssertionError) f.q(new AssertionError("Unable to remove " + k10 + " under " + this.f5689q, th));
        }

        protected o<V> h(K k10, boolean z10) {
            o<V> oVarP = this.f5689q.p("", k10);
            if (oVarP == null) {
                b(3);
            }
            return oVarP;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
          0x003e: PHI (r0v8 java.lang.Object) = (r0v7 java.lang.Object), (r0v21 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0042 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0052 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        /* JADX WARN: Code duplicated, block: B:29:0x0071  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #3 {all -> 0x007e, blocks: (B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:66:0x005a, outer: #1 }] */
        @Override // kotlin.jvm.functions.Function1
        public V invoke(K k10) {
            AssertionError assertionErrorD;
            V vInvoke;
            Object objPut;
            V vB;
            o<V> oVarH;
            Object obj = this.f5690u.get(k10);
            if (obj != null && obj != n.COMPUTING) {
                return (V) Wd.m.d(obj);
            }
            this.f5689q.f5674a.lock();
            try {
                Object obj2 = this.f5690u.get(k10);
                n nVar = n.COMPUTING;
                if (obj2 == nVar) {
                    obj2 = n.RECURSION_WAS_DETECTED;
                    o<V> oVarH2 = h(k10, true);
                    if (!oVarH2.c()) {
                        vB = oVarH2.b();
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarH = h(k10, false);
                        if (!oVarH.c()) {
                            vB = oVarH.b();
                        } else {
                            if (obj2 != null) {
                                assertionErrorD = null;
                                try {
                                    this.f5690u.put(k10, nVar);
                                    vInvoke = this.f5691v.invoke(k10);
                                    objPut = this.f5690u.put(k10, Wd.m.b(vInvoke));
                                    if (objPut == nVar) {
                                        this.f5689q.f5674a.unlock();
                                        return vInvoke;
                                    }
                                    assertionErrorD = d(k10, objPut);
                                    throw assertionErrorD;
                                } catch (Throwable th) {
                                    if (Wd.d.a(th)) {
                                        try {
                                            Object objRemove = this.f5690u.remove(k10);
                                            if (objRemove != n.COMPUTING) {
                                                throw c(k10, objRemove);
                                            }
                                            throw th;
                                        } catch (Throwable th2) {
                                            throw i(k10, th2);
                                        }
                                    }
                                    if (th != assertionErrorD) {
                                        Object objPut2 = this.f5690u.put(k10, Wd.m.c(th));
                                        if (objPut2 != n.COMPUTING) {
                                            throw d(k10, objPut2);
                                        }
                                        throw this.f5689q.f5675b.a(th);
                                    }
                                    try {
                                        this.f5690u.remove(k10);
                                        throw this.f5689q.f5675b.a(th);
                                    } catch (Throwable th3) {
                                        throw i(k10, th3);
                                    }
                                }
                                this.f5689q.f5674a.unlock();
                                throw th;
                            }
                            vB = (V) Wd.m.d(obj2);
                        }
                    } else {
                        if (obj2 != null) {
                            assertionErrorD = null;
                            this.f5690u.put(k10, nVar);
                            vInvoke = this.f5691v.invoke(k10);
                            objPut = this.f5690u.put(k10, Wd.m.b(vInvoke));
                            if (objPut == nVar) {
                                this.f5689q.f5674a.unlock();
                                return vInvoke;
                            }
                            assertionErrorD = d(k10, objPut);
                            throw assertionErrorD;
                            this.f5689q.f5674a.unlock();
                            throw th;
                        }
                        vB = (V) Wd.m.d(obj2);
                    }
                } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                    oVarH = h(k10, false);
                    if (!oVarH.c()) {
                        vB = oVarH.b();
                    } else {
                        if (obj2 != null) {
                            assertionErrorD = null;
                            this.f5690u.put(k10, nVar);
                            vInvoke = this.f5691v.invoke(k10);
                            objPut = this.f5690u.put(k10, Wd.m.b(vInvoke));
                            if (objPut == nVar) {
                                this.f5689q.f5674a.unlock();
                                return vInvoke;
                            }
                            assertionErrorD = d(k10, objPut);
                            throw assertionErrorD;
                            this.f5689q.f5674a.unlock();
                            throw th;
                        }
                        vB = (V) Wd.m.d(obj2);
                    }
                } else {
                    if (obj2 != null) {
                        assertionErrorD = null;
                        this.f5690u.put(k10, nVar);
                        vInvoke = this.f5691v.invoke(k10);
                        objPut = this.f5690u.put(k10, Wd.m.b(vInvoke));
                        if (objPut == nVar) {
                            this.f5689q.f5674a.unlock();
                            return vInvoke;
                        }
                        assertionErrorD = d(k10, objPut);
                        throw assertionErrorD;
                        this.f5689q.f5674a.unlock();
                        throw th;
                    }
                    vB = (V) Wd.m.d(obj2);
                }
                this.f5689q.f5674a.unlock();
                return vB;
            } catch (Throwable th4) {
                this.f5689q.f5674a.unlock();
                throw th4;
            }
        }

        @Override // Ld.h
        public boolean n(K k10) {
            Object obj = this.f5690u.get(k10);
            return (obj == null || obj == n.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class m<K, V> extends l<K, V> implements Ld.g<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(f fVar, ConcurrentMap<K, Object> concurrentMap, Function1<? super K, ? extends V> function1) {
            super(fVar, concurrentMap, function1);
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (function1 == null) {
                b(2);
            }
        }

        private static /* synthetic */ void b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // Ld.f.l, kotlin.jvm.functions.Function1
        public V invoke(K k10) {
            V v10 = (V) super.invoke(k10);
            if (v10 == null) {
                b(3);
            }
            return v10;
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f5696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5697b;

        private o(T t10, boolean z10) {
            this.f5696a = t10;
            this.f5697b = z10;
        }

        public static <T> o<T> a() {
            return new o<>(null, true);
        }

        public static <T> o<T> d(T t10) {
            return new o<>(t10, false);
        }

        public T b() {
            return this.f5696a;
        }

        public boolean c() {
            return this.f5697b;
        }

        public String toString() {
            return c() ? "FALL_THROUGH" : String.valueOf(this.f5696a);
        }
    }

    /* synthetic */ f(String str, InterfaceC0080f interfaceC0080f, Ld.k kVar, a aVar) {
        this(str, interfaceC0080f, kVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    private static /* synthetic */ void j(int i10) {
        String str = (i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? 2 : 3];
        if (i10 == 1 || i10 == 3 || i10 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i10 != 6) {
            switch (i10) {
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 14:
                case 16:
                case 19:
                case 21:
                    objArr[0] = "compute";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case 22:
                    objArr[0] = "map";
                    break;
                case 23:
                case 24:
                case 26:
                case 28:
                case 30:
                case 31:
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                case 34:
                    objArr[0] = "computable";
                    break;
                case 29:
                case 33:
                    objArr[0] = "postCompute";
                    break;
                case 35:
                    objArr[0] = "source";
                    break;
                case SessionFilenameInfo.uuidLength /* 36 */:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i10 == 10 || i10 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i10 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i10 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i10) {
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[2] = "<init>";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case SessionFilenameInfo.uuidLength /* 36 */:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 10 && i10 != 13 && i10 != 20 && i10 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    private static <K> ConcurrentMap<K, Object> m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends Throwable> T q(T t10) {
        if (t10 == null) {
            j(36);
        }
        StackTraceElement[] stackTrace = t10.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            if (!stackTrace[i10].getClassName().startsWith(f5672d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i10, length);
                t10.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
                return t10;
            }
            i10++;
        }
        i10 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i10, length);
        t10.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
        return t10;
    }

    @Override // Ld.n
    public <T> Ld.i<T> a(Fc.a<? extends T> aVar, Function1<? super Boolean, ? extends T> function1, Function1<? super T, E> function2) {
        if (aVar == null) {
            j(28);
        }
        if (function2 == null) {
            j(29);
        }
        return new c(this, aVar, function1, function2);
    }

    @Override // Ld.n
    public <K, V> Ld.b<K, V> b() {
        return new e(this, m(), null);
    }

    @Override // Ld.n
    public <K, V> Ld.a<K, V> c() {
        return new d(this, m(), null);
    }

    @Override // Ld.n
    public <T> Ld.j<T> d(Fc.a<? extends T> aVar) {
        if (aVar == null) {
            j(30);
        }
        return new h(this, aVar);
    }

    @Override // Ld.n
    public <T> T e(Fc.a<? extends T> aVar) {
        if (aVar == null) {
            j(34);
        }
        this.f5674a.lock();
        try {
            T tInvoke = aVar.invoke();
            this.f5674a.unlock();
            return tInvoke;
        } catch (Throwable th) {
            try {
                throw this.f5675b.a(th);
            } catch (Throwable th2) {
                this.f5674a.unlock();
                throw th2;
            }
        }
    }

    @Override // Ld.n
    public <T> Ld.i<T> f(Fc.a<? extends T> aVar) {
        if (aVar == null) {
            j(23);
        }
        return new j(this, aVar);
    }

    @Override // Ld.n
    public <T> Ld.i<T> g(Fc.a<? extends T> aVar, T t10) {
        if (aVar == null) {
            j(26);
        }
        if (t10 == null) {
            j(27);
        }
        return new b(this, aVar, t10);
    }

    @Override // Ld.n
    public <K, V> Ld.g<K, V> h(Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            j(9);
        }
        Ld.g<K, V> gVarN = n(function1, m());
        if (gVarN == null) {
            j(10);
        }
        return gVarN;
    }

    @Override // Ld.n
    public <K, V> Ld.h<K, V> i(Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            j(19);
        }
        Ld.h<K, V> hVarO = o(function1, m());
        if (hVarO == null) {
            j(20);
        }
        return hVarO;
    }

    public <K, V> Ld.g<K, V> n(Function1<? super K, ? extends V> function1, ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            j(14);
        }
        if (concurrentMap == null) {
            j(15);
        }
        return new m(this, concurrentMap, function1);
    }

    public <K, V> Ld.h<K, V> o(Function1<? super K, ? extends V> function1, ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            j(21);
        }
        if (concurrentMap == null) {
            j(22);
        }
        return new l(this, concurrentMap, function1);
    }

    protected <K, V> o<V> p(String str, K k10) {
        String str2;
        if (str == null) {
            j(35);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Recursion detected ");
        sb2.append(str);
        if (k10 == null) {
            str2 = "";
        } else {
            str2 = "on input: " + k10;
        }
        sb2.append(str2);
        sb2.append(" under ");
        sb2.append(this);
        throw ((AssertionError) q(new AssertionError(sb2.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f5676c + ")";
    }

    private f(String str, InterfaceC0080f interfaceC0080f, Ld.k kVar) {
        if (str == null) {
            j(4);
        }
        if (interfaceC0080f == null) {
            j(5);
        }
        if (kVar == null) {
            j(6);
        }
        this.f5674a = kVar;
        this.f5675b = interfaceC0080f;
        this.f5676c = str;
    }

    public f(String str) {
        this(str, (Runnable) null, (Function1<InterruptedException, E>) null);
    }

    public f(String str, Runnable runnable, Function1<InterruptedException, E> function1) {
        this(str, InterfaceC0080f.f5682a, Ld.k.f5698a.a(runnable, function1));
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class h<T> implements Ld.j<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final f f5685q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Fc.a<? extends T> f5686u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private volatile Object f5687v;

        public h(f fVar, Fc.a<? extends T> aVar) {
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
            this.f5687v = n.NOT_COMPUTED;
            this.f5685q = fVar;
            this.f5686u = aVar;
        }

        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i10 != 2 && i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        protected o<T> c(boolean z10) {
            o<T> oVarP = this.f5685q.p("in a lazy value", null);
            if (oVarP == null) {
                a(2);
            }
            return oVarP;
        }

        public boolean e() {
            return (this.f5687v == n.NOT_COMPUTED || this.f5687v == n.COMPUTING) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // Fc.a
        public T invoke() {
            T tInvoke;
            o<T> oVarC;
            Object obj = this.f5687v;
            if (!(obj instanceof n)) {
                return (T) Wd.m.f(obj);
            }
            this.f5685q.f5674a.lock();
            try {
                Object obj2 = this.f5687v;
                if (obj2 instanceof n) {
                    n nVar = n.COMPUTING;
                    if (obj2 == nVar) {
                        this.f5687v = n.RECURSION_WAS_DETECTED;
                        o<T> oVarC2 = c(true);
                        if (!oVarC2.c()) {
                            tInvoke = oVarC2.b();
                        } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                            oVarC = c(false);
                            if (oVarC.c()) {
                                this.f5687v = nVar;
                                try {
                                    tInvoke = this.f5686u.invoke();
                                    b(tInvoke);
                                    this.f5687v = tInvoke;
                                } catch (Throwable th) {
                                    if (Wd.d.a(th)) {
                                        this.f5687v = n.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.f5687v == n.COMPUTING) {
                                        this.f5687v = Wd.m.c(th);
                                    }
                                    throw this.f5685q.f5675b.a(th);
                                }
                            } else {
                                tInvoke = oVarC.b();
                            }
                        } else {
                            this.f5687v = nVar;
                            tInvoke = this.f5686u.invoke();
                            b(tInvoke);
                            this.f5687v = tInvoke;
                        }
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarC = c(false);
                        if (oVarC.c()) {
                            tInvoke = oVarC.b();
                        } else {
                            this.f5687v = nVar;
                            tInvoke = this.f5686u.invoke();
                            b(tInvoke);
                            this.f5687v = tInvoke;
                        }
                    } else {
                        this.f5687v = nVar;
                        tInvoke = this.f5686u.invoke();
                        b(tInvoke);
                        this.f5687v = tInvoke;
                    }
                } else {
                    tInvoke = (T) Wd.m.f(obj2);
                }
                this.f5685q.f5674a.unlock();
                return tInvoke;
            } catch (Throwable th2) {
                this.f5685q.f5674a.unlock();
                throw th2;
            }
        }

        protected void b(T t10) {
        }
    }
}
