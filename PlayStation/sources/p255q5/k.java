package p255q5;

import H5.d;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p195m5.c;
import p262qc.E;

/* JADX INFO: compiled from: AnimationLoaderFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, d2 = {"Lq5/k;", "", "LH5/d;", "platformBitmapFactory", "", "maxFpsRender", "bufferLengthMilliseconds", "<init>", "(LH5/d;II)V", "", "cacheKey", "Lm5/c;", "bitmapFrameRenderer", "Ll5/d;", "animationInformation", "Lq5/j;", "b", "(Ljava/lang/String;Lm5/c;Ll5/d;)Lq5/j;", "a", "LH5/d;", "I", "c", "d", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap<String, m> f44981e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d platformBitmapFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int maxFpsRender;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int bufferLengthMilliseconds;

    /* JADX INFO: renamed from: q5.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AnimationLoaderFactory.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lq5/k$a;", "", "<init>", "()V", "", "cacheKey", "Lq5/j;", "frameLoader", "Lqc/E;", "b", "(Ljava/lang/String;Lq5/j;)V", "Ljava/util/Date;", "until", "a", "(Ljava/util/Date;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Lq5/m;", "UNUSED_FRAME_LOADERS", "Ljava/util/concurrent/ConcurrentHashMap;", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Date until) {
            l.g(until, "until");
            synchronized (k.f44981e) {
                try {
                    ConcurrentHashMap concurrentHashMap = k.f44981e;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        if (((m) entry.getValue()).getInsertedTime().compareTo(until) < 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        ((m) entry2.getValue()).getFrameLoader().clear();
                        k.f44981e.remove(entry2.getKey());
                    }
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b(String cacheKey, j frameLoader) {
            l.g(cacheKey, "cacheKey");
            l.g(frameLoader, "frameLoader");
            k.f44981e.put(cacheKey, new m(frameLoader, new Date()));
        }

        private Companion() {
        }
    }

    public k(d platformBitmapFactory, int i10, int i11) {
        l.g(platformBitmapFactory, "platformBitmapFactory");
        this.platformBitmapFactory = platformBitmapFactory;
        this.maxFpsRender = i10;
        this.bufferLengthMilliseconds = i11;
    }

    public final j b(String cacheKey, c bitmapFrameRenderer, p180l5.d animationInformation) {
        l.g(cacheKey, "cacheKey");
        l.g(bitmapFrameRenderer, "bitmapFrameRenderer");
        l.g(animationInformation, "animationInformation");
        ConcurrentHashMap<String, m> concurrentHashMap = f44981e;
        synchronized (concurrentHashMap) {
            m mVar = concurrentHashMap.get(cacheKey);
            if (mVar == null) {
                E e10 = E.f45250a;
                return new g(this.platformBitmapFactory, bitmapFrameRenderer, new p240p5.c(this.maxFpsRender), animationInformation, this.bufferLengthMilliseconds);
            }
            concurrentHashMap.remove(cacheKey);
            return mVar.getFrameLoader();
        }
    }
}
