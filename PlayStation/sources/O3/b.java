package O3;

import com.facebook.react.bridge.ReadableMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BufferConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\"\u0010\u001b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\"\u0010\u001d\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u001c\u0010\u000eR\"\u0010\u001f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u001e\u0010\u000eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010*\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\"\u0010-\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\"\u00103\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010/\u001a\u0004\b!\u00100\"\u0004\b1\u00102¨\u00064"}, d2 = {"LO3/b;", "", "<init>", "()V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "I", "f", "()I", "o", "(I)V", "cacheSize", "b", "k", "u", "minBufferMs", "c", "h", "q", "maxBufferMs", "d", "e", "n", "bufferForPlaybackMs", "m", "bufferForPlaybackAfterRebufferMs", "l", "backBufferDurationMs", "", "g", "D", "i", "()D", "r", "(D)V", "maxHeapAllocationPercent", "getMinBackBufferMemoryReservePercent", "s", "minBackBufferMemoryReservePercent", "j", "t", "minBufferMemoryReservePercent", "LO3/b$b;", "LO3/b$b;", "()LO3/b$b;", "p", "(LO3/b$b;)V", "live", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f6454l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final double f6455m = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int cacheSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int minBufferMs;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int maxBufferMs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int bufferForPlaybackMs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int bufferForPlaybackAfterRebufferMs;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int backBufferDurationMs;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private double maxHeapAllocationPercent;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private double minBackBufferMemoryReservePercent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private double minBufferMemoryReservePercent;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private C0094b live;

    /* JADX INFO: renamed from: O3.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BufferConfig.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015¨\u0006\u001f"}, d2 = {"LO3/b$a;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "src", "LO3/b;", "c", "(Lcom/facebook/react/bridge/ReadableMap;)LO3/b;", "", "BufferConfigPropUnsetInt", "I", "b", "()I", "", "BufferConfigPropUnsetDouble", "D", "a", "()D", "", "PROP_BUFFER_CONFIG_CACHE_SIZE", "Ljava/lang/String;", "PROP_BUFFER_CONFIG_MIN_BUFFER_MS", "PROP_BUFFER_CONFIG_MAX_BUFFER_MS", "PROP_BUFFER_CONFIG_BUFFER_FOR_PLAYBACK_MS", "PROP_BUFFER_CONFIG_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS", "PROP_BUFFER_CONFIG_MAX_HEAP_ALLOCATION_PERCENT", "PROP_BUFFER_CONFIG_MIN_BACK_BUFFER_MEMORY_RESERVE_PERCENT", "PROP_BUFFER_CONFIG_MIN_BUFFER_MEMORY_RESERVE_PERCENT", "PROP_BUFFER_CONFIG_BACK_BUFFER_DURATION_MS", "PROP_BUFFER_CONFIG_LIVE", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final double a() {
            return b.f6455m;
        }

        public final int b() {
            return b.f6454l;
        }

        public final b c(ReadableMap src) {
            b bVar = new b();
            if (src != null) {
                bVar.o(Q3.b.e(src, "cacheSizeMB", b()));
                bVar.u(Q3.b.e(src, "minBufferMs", b()));
                bVar.q(Q3.b.e(src, "maxBufferMs", b()));
                bVar.n(Q3.b.e(src, "bufferForPlaybackMs", b()));
                bVar.m(Q3.b.e(src, "bufferForPlaybackAfterRebufferMs", b()));
                bVar.r(Q3.b.c(src, "maxHeapAllocationPercent", a()));
                bVar.s(Q3.b.c(src, "minBackBufferMemoryReservePercent", a()));
                bVar.t(Q3.b.c(src, "minBufferMemoryReservePercent", a()));
                bVar.l(Q3.b.e(src, "backBufferDurationMs", b()));
                bVar.p(C0094b.INSTANCE.a(src.getMap("live")));
            }
            return bVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: O3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BufferConfig.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\f\u0018\u0000 \u00172\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\"\u0010\u0019\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\t\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018¨\u0006\u001f"}, d2 = {"LO3/b$b;", "", "<init>", "()V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "F", "b", "()F", "g", "(F)V", "maxPlaybackSpeed", "d", "i", "minPlaybackSpeed", "", "c", "J", "()J", "f", "(J)V", "maxOffsetMs", "h", "minOffsetMs", "e", "j", "targetOffsetMs", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0094b {

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private float maxPlaybackSpeed;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private float minPlaybackSpeed;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private long maxOffsetMs;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private long minOffsetMs;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private long targetOffsetMs;

        /* JADX INFO: renamed from: O3.b$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: BufferConfig.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"LO3/b$b$a;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "src", "LO3/b$b;", "a", "(Lcom/facebook/react/bridge/ReadableMap;)LO3/b$b;", "", "PROP_BUFFER_CONFIG_LIVE_MAX_PLAYBACK_SPEED", "Ljava/lang/String;", "PROP_BUFFER_CONFIG_LIVE_MIN_PLAYBACK_SPEED", "PROP_BUFFER_CONFIG_LIVE_MAX_OFFSET_MS", "PROP_BUFFER_CONFIG_LIVE_MIN_OFFSET_MS", "PROP_BUFFER_CONFIG_LIVE_TARGET_OFFSET_MS", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final C0094b a(ReadableMap src) {
                C0094b c0094b = new C0094b();
                Companion companion = b.INSTANCE;
                c0094b.g(Q3.b.d(src, "maxPlaybackSpeed", (float) companion.a()));
                c0094b.i(Q3.b.d(src, "minPlaybackSpeed", (float) companion.a()));
                c0094b.f(Q3.b.e(src, "maxOffsetMs", companion.b()));
                c0094b.h(Q3.b.e(src, "minOffsetMs", companion.b()));
                c0094b.j(Q3.b.e(src, "targetOffsetMs", companion.b()));
                return c0094b;
            }

            private Companion() {
            }
        }

        public C0094b() {
            Companion companion = b.INSTANCE;
            this.maxPlaybackSpeed = (float) companion.a();
            this.minPlaybackSpeed = (float) companion.a();
            this.maxOffsetMs = companion.b();
            this.minOffsetMs = companion.b();
            this.targetOffsetMs = companion.b();
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getMaxOffsetMs() {
            return this.maxOffsetMs;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getMaxPlaybackSpeed() {
            return this.maxPlaybackSpeed;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getMinOffsetMs() {
            return this.minOffsetMs;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getMinPlaybackSpeed() {
            return this.minPlaybackSpeed;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getTargetOffsetMs() {
            return this.targetOffsetMs;
        }

        public boolean equals(Object other) {
            if (other == null || !(other instanceof C0094b)) {
                return false;
            }
            C0094b c0094b = (C0094b) other;
            return this.maxPlaybackSpeed == c0094b.maxPlaybackSpeed && this.minPlaybackSpeed == c0094b.minPlaybackSpeed && this.maxOffsetMs == c0094b.maxOffsetMs && this.minOffsetMs == c0094b.minOffsetMs && this.targetOffsetMs == c0094b.targetOffsetMs;
        }

        public final void f(long j10) {
            this.maxOffsetMs = j10;
        }

        public final void g(float f10) {
            this.maxPlaybackSpeed = f10;
        }

        public final void h(long j10) {
            this.minOffsetMs = j10;
        }

        public final void i(float f10) {
            this.minPlaybackSpeed = f10;
        }

        public final void j(long j10) {
            this.targetOffsetMs = j10;
        }
    }

    public b() {
        int i10 = f6454l;
        this.cacheSize = i10;
        this.minBufferMs = i10;
        this.maxBufferMs = i10;
        this.bufferForPlaybackMs = i10;
        this.bufferForPlaybackAfterRebufferMs = i10;
        this.backBufferDurationMs = i10;
        double d10 = f6455m;
        this.maxHeapAllocationPercent = d10;
        this.minBackBufferMemoryReservePercent = d10;
        this.minBufferMemoryReservePercent = d10;
        this.live = new C0094b();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getBackBufferDurationMs() {
        return this.backBufferDurationMs;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getBufferForPlaybackAfterRebufferMs() {
        return this.bufferForPlaybackAfterRebufferMs;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getBufferForPlaybackMs() {
        return this.bufferForPlaybackMs;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return this.cacheSize == bVar.cacheSize && this.minBufferMs == bVar.minBufferMs && this.maxBufferMs == bVar.maxBufferMs && this.bufferForPlaybackMs == bVar.bufferForPlaybackMs && this.bufferForPlaybackAfterRebufferMs == bVar.bufferForPlaybackAfterRebufferMs && this.backBufferDurationMs == bVar.backBufferDurationMs && this.maxHeapAllocationPercent == bVar.maxHeapAllocationPercent && this.minBackBufferMemoryReservePercent == bVar.minBackBufferMemoryReservePercent && this.minBufferMemoryReservePercent == bVar.minBufferMemoryReservePercent && kotlin.jvm.internal.l.c(this.live, bVar.live);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getCacheSize() {
        return this.cacheSize;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final C0094b getLive() {
        return this.live;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getMaxBufferMs() {
        return this.maxBufferMs;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final double getMaxHeapAllocationPercent() {
        return this.maxHeapAllocationPercent;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final double getMinBufferMemoryReservePercent() {
        return this.minBufferMemoryReservePercent;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getMinBufferMs() {
        return this.minBufferMs;
    }

    public final void l(int i10) {
        this.backBufferDurationMs = i10;
    }

    public final void m(int i10) {
        this.bufferForPlaybackAfterRebufferMs = i10;
    }

    public final void n(int i10) {
        this.bufferForPlaybackMs = i10;
    }

    public final void o(int i10) {
        this.cacheSize = i10;
    }

    public final void p(C0094b c0094b) {
        kotlin.jvm.internal.l.g(c0094b, "<set-?>");
        this.live = c0094b;
    }

    public final void q(int i10) {
        this.maxBufferMs = i10;
    }

    public final void r(double d10) {
        this.maxHeapAllocationPercent = d10;
    }

    public final void s(double d10) {
        this.minBackBufferMemoryReservePercent = d10;
    }

    public final void t(double d10) {
        this.minBufferMemoryReservePercent = d10;
    }

    public final void u(int i10) {
        this.minBufferMs = i10;
    }
}
