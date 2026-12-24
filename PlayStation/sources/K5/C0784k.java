package K5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: renamed from: K5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiskCachesStoreFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0013\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010,\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0019¨\u0006-"}, d2 = {"LK5/k;", "LL4/n;", "LK5/c;", "LK5/q;", "fileCacheFactory", "LR5/D;", "poolFactory", "LK5/p;", "executorSupplier", "LI5/t;", "imageCacheStatsTracker", "", "memoryChunkType", "LG4/d;", "mainDiskCacheConfig", "smallImageDiskCacheConfig", "", "", "dynamicDiskCacheConfigMap", "<init>", "(LK5/q;LR5/D;LK5/p;LI5/t;ILG4/d;LG4/d;Ljava/util/Map;)V", "LK5/v;", "config", "(LK5/q;LK5/v;)V", "k", "()LK5/c;", "a", "LK5/q;", "b", "LR5/D;", "c", "LK5/p;", "d", "LI5/t;", "e", "I", "f", "LG4/d;", "g", "h", "Ljava/util/Map;", "i", "Lkotlin/Lazy;", "l", "diskCachesStore", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C0784k implements L4.n<InterfaceC0776c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0790q fileCacheFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final R5.D poolFactory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC0789p executorSupplier;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final I5.t imageCacheStatsTracker;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int memoryChunkType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final G4.d mainDiskCacheConfig;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final G4.d smallImageDiskCacheConfig;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Map<String, G4.d> dynamicDiskCacheConfigMap;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Lazy diskCachesStore;

    /* JADX INFO: renamed from: K5.k$a */
    /* JADX INFO: compiled from: DiskCachesStoreFactory.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001b\u0010\u0007\u001a\u00020\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001b\u0010\u0010\u001a\u00020\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\t\u0010\u000bR'\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0015R'\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0003\u0010\u0019¨\u0006\u001b"}, d2 = {"K5/k$a", "LK5/c;", "LG4/k;", "a", "Lkotlin/Lazy;", "m", "()LG4/k;", "mainFileCache", "LI5/j;", "b", "c", "()LI5/j;", "mainBufferedDiskCache", "n", "smallImageFileCache", "d", "smallImageBufferedDiskCache", "", "", "e", "l", "()Ljava/util/Map;", "dynamicFileCaches", "LL4/g;", "f", "()LL4/g;", "dynamicBufferedDiskCaches", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements InterfaceC0776c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Lazy mainFileCache;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Lazy mainBufferedDiskCache;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Lazy smallImageFileCache;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Lazy smallImageBufferedDiskCache;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Lazy dynamicFileCaches;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final Lazy dynamicBufferedDiskCaches;

        a(final C0784k c0784k) {
            p262qc.k kVar = p262qc.k.SYNCHRONIZED;
            this.mainFileCache = p262qc.h.b(kVar, new Fc.a() { // from class: K5.e
                @Override // Fc.a
                public final Object invoke() {
                    return C0784k.a.p(c0784k);
                }
            });
            this.mainBufferedDiskCache = p262qc.h.b(kVar, new Fc.a() { // from class: K5.f
                @Override // Fc.a
                public final Object invoke() {
                    return C0784k.a.o(this.f4669q, c0784k);
                }
            });
            this.smallImageFileCache = p262qc.h.b(kVar, new Fc.a() { // from class: K5.g
                @Override // Fc.a
                public final Object invoke() {
                    return C0784k.a.r(c0784k);
                }
            });
            this.smallImageBufferedDiskCache = p262qc.h.b(kVar, new Fc.a() { // from class: K5.h
                @Override // Fc.a
                public final Object invoke() {
                    return C0784k.a.q(this.f4672q, c0784k);
                }
            });
            this.dynamicFileCaches = p262qc.h.b(kVar, new Fc.a() { // from class: K5.i
                @Override // Fc.a
                public final Object invoke() {
                    return C0784k.a.k(c0784k, this);
                }
            });
            this.dynamicBufferedDiskCaches = p262qc.h.b(kVar, new Fc.a() { // from class: K5.j
                @Override // Fc.a
                public final Object invoke() {
                    return C0784k.a.j(this.f4676q, c0784k);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final L4.g j(a this$0, C0784k this$1) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            kotlin.jvm.internal.l.g(this$1, "this$1");
            Map<String, G4.k> mapL = this$0.l();
            LinkedHashMap linkedHashMap = new LinkedHashMap(p277rc.I.d(mapL.size()));
            Iterator<T> it = mapL.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                G4.k kVar = (G4.k) entry.getValue();
                O4.i iVarI = this$1.poolFactory.i(this$1.memoryChunkType);
                kotlin.jvm.internal.l.f(iVarI, "getPooledByteBufferFactory(...)");
                O4.l lVarJ = this$1.poolFactory.j();
                kotlin.jvm.internal.l.f(lVarJ, "getPooledByteStreams(...)");
                Executor executorE = this$1.executorSupplier.e();
                kotlin.jvm.internal.l.f(executorE, "forLocalStorageRead(...)");
                Executor ioBoundExecutor = this$1.executorSupplier.getIoBoundExecutor();
                kotlin.jvm.internal.l.f(ioBoundExecutor, "forLocalStorageWrite(...)");
                linkedHashMap.put(key, new I5.j(kVar, iVarI, lVarJ, executorE, ioBoundExecutor, this$1.imageCacheStatsTracker));
            }
            return L4.g.a(linkedHashMap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map k(C0784k this$0, a this$1) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            kotlin.jvm.internal.l.g(this$1, "this$1");
            Map map = this$0.dynamicDiskCacheConfigMap;
            if (map == null) {
                return p277rc.I.h();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(p277rc.I.d(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), this$0.fileCacheFactory.a((G4.d) entry.getValue()));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final I5.j o(a this$0, C0784k this$1) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            kotlin.jvm.internal.l.g(this$1, "this$1");
            G4.k kVarM = this$0.m();
            O4.i iVarI = this$1.poolFactory.i(this$1.memoryChunkType);
            kotlin.jvm.internal.l.f(iVarI, "getPooledByteBufferFactory(...)");
            O4.l lVarJ = this$1.poolFactory.j();
            kotlin.jvm.internal.l.f(lVarJ, "getPooledByteStreams(...)");
            Executor executorE = this$1.executorSupplier.e();
            kotlin.jvm.internal.l.f(executorE, "forLocalStorageRead(...)");
            Executor ioBoundExecutor = this$1.executorSupplier.getIoBoundExecutor();
            kotlin.jvm.internal.l.f(ioBoundExecutor, "forLocalStorageWrite(...)");
            return new I5.j(kVarM, iVarI, lVarJ, executorE, ioBoundExecutor, this$1.imageCacheStatsTracker);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G4.k p(C0784k this$0) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            return this$0.fileCacheFactory.a(this$0.mainDiskCacheConfig);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final I5.j q(a this$0, C0784k this$1) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            kotlin.jvm.internal.l.g(this$1, "this$1");
            G4.k kVarN = this$0.n();
            O4.i iVarI = this$1.poolFactory.i(this$1.memoryChunkType);
            kotlin.jvm.internal.l.f(iVarI, "getPooledByteBufferFactory(...)");
            O4.l lVarJ = this$1.poolFactory.j();
            kotlin.jvm.internal.l.f(lVarJ, "getPooledByteStreams(...)");
            Executor executorE = this$1.executorSupplier.e();
            kotlin.jvm.internal.l.f(executorE, "forLocalStorageRead(...)");
            Executor ioBoundExecutor = this$1.executorSupplier.getIoBoundExecutor();
            kotlin.jvm.internal.l.f(ioBoundExecutor, "forLocalStorageWrite(...)");
            return new I5.j(kVarN, iVarI, lVarJ, executorE, ioBoundExecutor, this$1.imageCacheStatsTracker);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G4.k r(C0784k this$0) {
            kotlin.jvm.internal.l.g(this$0, "this$0");
            return this$0.fileCacheFactory.a(this$0.smallImageDiskCacheConfig);
        }

        @Override // K5.InterfaceC0776c
        public L4.g<String, I5.j> a() {
            Object value = this.dynamicBufferedDiskCaches.getValue();
            kotlin.jvm.internal.l.f(value, "getValue(...)");
            return (L4.g) value;
        }

        @Override // K5.InterfaceC0776c
        public I5.j b() {
            return (I5.j) this.smallImageBufferedDiskCache.getValue();
        }

        @Override // K5.InterfaceC0776c
        public I5.j c() {
            return (I5.j) this.mainBufferedDiskCache.getValue();
        }

        public Map<String, G4.k> l() {
            return (Map) this.dynamicFileCaches.getValue();
        }

        public G4.k m() {
            return (G4.k) this.mainFileCache.getValue();
        }

        public G4.k n() {
            return (G4.k) this.smallImageFileCache.getValue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0784k(InterfaceC0790q fileCacheFactory, R5.D poolFactory, InterfaceC0789p executorSupplier, I5.t imageCacheStatsTracker, int i10, G4.d mainDiskCacheConfig, G4.d smallImageDiskCacheConfig, Map<String, ? extends G4.d> map) {
        kotlin.jvm.internal.l.g(fileCacheFactory, "fileCacheFactory");
        kotlin.jvm.internal.l.g(poolFactory, "poolFactory");
        kotlin.jvm.internal.l.g(executorSupplier, "executorSupplier");
        kotlin.jvm.internal.l.g(imageCacheStatsTracker, "imageCacheStatsTracker");
        kotlin.jvm.internal.l.g(mainDiskCacheConfig, "mainDiskCacheConfig");
        kotlin.jvm.internal.l.g(smallImageDiskCacheConfig, "smallImageDiskCacheConfig");
        this.fileCacheFactory = fileCacheFactory;
        this.poolFactory = poolFactory;
        this.executorSupplier = executorSupplier;
        this.imageCacheStatsTracker = imageCacheStatsTracker;
        this.memoryChunkType = i10;
        this.mainDiskCacheConfig = mainDiskCacheConfig;
        this.smallImageDiskCacheConfig = smallImageDiskCacheConfig;
        this.dynamicDiskCacheConfigMap = map;
        this.diskCachesStore = p262qc.h.b(p262qc.k.SYNCHRONIZED, new Fc.a() { // from class: K5.d
            @Override // Fc.a
            public final Object invoke() {
                return C0784k.j(this.f4667q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a j(C0784k this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        return new a(this$0);
    }

    private final InterfaceC0776c l() {
        return (InterfaceC0776c) this.diskCachesStore.getValue();
    }

    @Override // L4.n
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public InterfaceC0776c get() {
        return l();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0784k(InterfaceC0790q fileCacheFactory, InterfaceC0794v config) {
        this(fileCacheFactory, config.getPoolFactory(), config.getExecutorSupplier(), config.getImageCacheStatsTracker(), config.getMemoryChunkType(), config.getMainDiskCacheConfig(), config.getSmallImageDiskCacheConfig(), config.q());
        kotlin.jvm.internal.l.g(fileCacheFactory, "fileCacheFactory");
        kotlin.jvm.internal.l.g(config, "config");
    }
}
