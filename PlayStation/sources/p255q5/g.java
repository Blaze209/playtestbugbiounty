package p255q5;

import H5.d;
import Lc.f;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p195m5.c;
import p240p5.b;
import p262qc.E;
import p277rc.C3181o;
import p277rc.G;
import p277rc.I;
import p277rc.Q;

/* JADX INFO: compiled from: BufferFrameLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0002/+B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001e\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b*\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010%\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\u00020\n*\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J'\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0017¢\u0006\u0004\b+\u0010,J-\u0010/\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00140-H\u0017¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00142\u0006\u00101\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0014H\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00108R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010=R\u0014\u0010>\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010=R \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010=R\u0016\u0010F\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010HR\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010=R\"\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010LR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\n0N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lq5/g;", "Lq5/j;", "LH5/d;", "platformBitmapFactory", "Lm5/c;", "bitmapFrameRenderer", "Lp5/c;", "fpsCompressor", "Ll5/d;", "animationInformation", "", "bufferLengthMilliseconds", "<init>", "(LH5/d;Lm5/c;Lp5/c;Ll5/d;I)V", "targetFrame", "Lq5/l;", "i", "(I)Lq5/l;", Snapshot.WIDTH, Snapshot.HEIGHT, "Lqc/E;", "l", "(II)V", "count", "", "f", "(IIII)Z", "LP4/a;", "Landroid/graphics/Bitmap;", "targetBitmap", "n", "(LP4/a;III)V", "Lq5/a;", "h", "(I)Lq5/a;", "e", "(LP4/a;)V", "src", "o", "(LP4/a;Landroid/graphics/Bitmap;)LP4/a;", "j", "(Ll5/d;)I", "frameNumber", "b", "(III)Lq5/l;", "Lkotlin/Function0;", "onAnimationLoaded", "a", "(IILFc/a;)V", "fps", "c", "(I)V", "clear", "()V", "LH5/d;", "Lm5/c;", "Lp5/c;", "d", "Ll5/d;", "k", "()Ll5/d;", "I", "bufferSize", "Ljava/util/concurrent/ConcurrentHashMap;", "Lq5/g$a;", "g", "Ljava/util/concurrent/ConcurrentHashMap;", "bufferFramesHash", "thresholdFrame", "Z", "isFetching", "Lq5/h;", "Lq5/h;", "frameSequence", "lastRenderedFrameNumber", "", "Ljava/util/Map;", "compressionFrameMap", "", "m", "Ljava/util/Set;", "renderableFrameIndexes", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d platformBitmapFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c bitmapFrameRenderer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p240p5.c fpsCompressor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p180l5.d animationInformation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int bufferLengthMilliseconds;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int bufferSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ConcurrentHashMap<Integer, a> bufferFramesHash;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private volatile int thresholdFrame;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private volatile boolean isFetching;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final h frameSequence;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int lastRenderedFrameNumber;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Map<Integer, Integer> compressionFrameMap;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private Set<Integer> renderableFrameIndexes;

    /* JADX INFO: compiled from: BufferFrameLoader.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\"\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0015"}, d2 = {"Lq5/g$a;", "", "LP4/a;", "Landroid/graphics/Bitmap;", "bitmapRef", "<init>", "(LP4/a;)V", "Lqc/E;", "c", "()V", "a", "LP4/a;", "()LP4/a;", "", "b", "Z", "isUpdatingFrame", "()Z", "d", "(Z)V", "isFrameAvailable", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final P4.a<Bitmap> bitmapRef;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean isUpdatingFrame;

        public a(P4.a<Bitmap> bitmapRef) {
            l.g(bitmapRef, "bitmapRef");
            this.bitmapRef = bitmapRef;
        }

        public final P4.a<Bitmap> a() {
            return this.bitmapRef;
        }

        public final boolean b() {
            return !this.isUpdatingFrame && this.bitmapRef.B0();
        }

        public final void c() {
            P4.a.i0(this.bitmapRef);
        }

        public final void d(boolean z10) {
            this.isUpdatingFrame = z10;
        }
    }

    public g(d platformBitmapFactory, c bitmapFrameRenderer, p240p5.c fpsCompressor, p180l5.d animationInformation, int i10) {
        l.g(platformBitmapFactory, "platformBitmapFactory");
        l.g(bitmapFrameRenderer, "bitmapFrameRenderer");
        l.g(fpsCompressor, "fpsCompressor");
        l.g(animationInformation, "animationInformation");
        this.platformBitmapFactory = platformBitmapFactory;
        this.bitmapFrameRenderer = bitmapFrameRenderer;
        this.fpsCompressor = fpsCompressor;
        this.animationInformation = animationInformation;
        this.bufferLengthMilliseconds = i10;
        int iD = Lc.g.d((j(getAnimationInformation()) * i10) / 1000, 1);
        this.bufferSize = iD;
        this.bufferFramesHash = new ConcurrentHashMap<>();
        this.frameSequence = new h(getAnimationInformation().a());
        this.lastRenderedFrameNumber = -1;
        this.compressionFrameMap = I.h();
        this.renderableFrameIndexes = Q.d();
        c(j(getAnimationInformation()));
        this.thresholdFrame = (int) (iD * 0.5f);
    }

    private final void e(P4.a<Bitmap> aVar) {
        if (aVar.B0()) {
            new Canvas(aVar.m0()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
    }

    private final boolean f(int targetFrame, int width, int height, int count) throws IOException {
        int iIntValue;
        P4.a<Bitmap> aVarA;
        List<Integer> listD = this.frameSequence.d(targetFrame, this.bufferSize);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (this.renderableFrameIndexes.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList.add(obj);
            }
        }
        Set setT0 = C3181o.T0(arrayList);
        Set<Integer> setKeySet = this.bufferFramesHash.keySet();
        l.f(setKeySet, "<get-keys>(...)");
        ArrayDeque arrayDeque = new ArrayDeque(Q.i(setKeySet, setT0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (this.bufferFramesHash.get(Integer.valueOf(iIntValue2)) == null) {
                int i10 = this.lastRenderedFrameNumber;
                if (i10 != -1 && !setT0.contains(Integer.valueOf(i10))) {
                    return false;
                }
                Integer num = (Integer) arrayDeque.pollFirst();
                int iIntValue3 = num != null ? num.intValue() : -1;
                a aVar = this.bufferFramesHash.get(Integer.valueOf(iIntValue3));
                P4.a<Bitmap> aVarT = (aVar == null || (aVarA = aVar.a()) == null) ? null : aVarA.T();
                if (aVarT == null) {
                    P4.a<Bitmap> aVarA2 = this.platformBitmapFactory.a(width, height);
                    l.f(aVarA2, "createBitmap(...)");
                    aVar = new a(aVarA2);
                    aVarT = aVar.a().clone();
                }
                aVar.d(true);
                try {
                    n(aVarT, iIntValue2, width, height);
                    E e10 = E.f45250a;
                    Cc.a.a(aVarT, null);
                    this.bufferFramesHash.remove(Integer.valueOf(iIntValue3));
                    aVar.d(false);
                    this.bufferFramesHash.put(Integer.valueOf(iIntValue2), aVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Cc.a.a(aVarT, th);
                        throw th2;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            iIntValue = (int) (this.bufferSize * 0.5f);
        } else {
            int size = arrayList.size();
            iIntValue = ((Number) arrayList.get(Lc.g.k((int) (size * 0.5f), 0, size - 1))).intValue();
        }
        this.thresholdFrame = iIntValue;
        return true;
    }

    static /* synthetic */ boolean g(g gVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return gVar.f(i10, i11, i12, i13);
    }

    private final p255q5.a h(int targetFrame) {
        p255q5.a aVar;
        Iterator<Integer> it = new f(0, this.frameSequence.getSize()).iterator();
        do {
            aVar = null;
            if (!it.hasNext()) {
                break;
            }
            int iA = this.frameSequence.a(targetFrame - ((G) it).c());
            a aVar2 = this.bufferFramesHash.get(Integer.valueOf(iA));
            if (aVar2 != null) {
                if (!aVar2.b()) {
                    aVar2 = null;
                }
                if (aVar2 != null) {
                    aVar = new p255q5.a(iA, aVar2.a());
                }
            }
        } while (aVar == null);
        return aVar;
    }

    private final l i(int targetFrame) {
        p255q5.a aVarH = h(targetFrame);
        if (aVarH == null) {
            return new l(null, l.a.MISSING);
        }
        P4.a<Bitmap> aVarClone = aVarH.b().clone();
        l.f(aVarClone, "clone(...)");
        this.lastRenderedFrameNumber = aVarH.getFrameNumber();
        return new l(aVarClone, l.a.NEAREST);
    }

    private final int j(p180l5.d dVar) {
        return (int) Lc.g.e(TimeUnit.SECONDS.toMillis(1L) / ((long) (dVar.j() / dVar.a())), 1L);
    }

    private final void l(final int width, final int height) {
        if (this.isFetching) {
            return;
        }
        this.isFetching = true;
        b.f42453a.b(new Runnable() { // from class: q5.f
            @Override // java.lang.Runnable
            public final void run() {
                g.m(this.f44960q, width, height);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(g this$0, int i10, int i11) {
        l.g(this$0, "this$0");
        while (!g(this$0, Lc.g.d(this$0.lastRenderedFrameNumber, 0), i10, i11, 0, 8, null)) {
        }
        this$0.isFetching = false;
    }

    private final void n(P4.a<Bitmap> targetBitmap, int targetFrame, int width, int height) throws IOException {
        P4.a<Bitmap> aVarB;
        P4.a<Bitmap> aVarT;
        p255q5.a aVarH = h(targetFrame);
        if (aVarH != null && (aVarB = aVarH.b()) != null && (aVarT = aVarB.T()) != null) {
            try {
                int frameNumber = aVarH.getFrameNumber();
                if (frameNumber < targetFrame) {
                    Bitmap bitmapM0 = aVarT.m0();
                    l.f(bitmapM0, "get(...)");
                    o(targetBitmap, bitmapM0);
                    Iterator<Integer> it = new f(frameNumber + 1, targetFrame).iterator();
                    while (it.hasNext()) {
                        int iC = ((G) it).c();
                        c cVar = this.bitmapFrameRenderer;
                        Bitmap bitmapM1 = targetBitmap.m0();
                        l.f(bitmapM1, "get(...)");
                        cVar.a(iC, bitmapM1);
                    }
                    Cc.a.a(aVarT, null);
                    return;
                }
                E e10 = E.f45250a;
                Cc.a.a(aVarT, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Cc.a.a(aVarT, th);
                    throw th2;
                }
            }
        }
        e(targetBitmap);
        Iterator<Integer> it2 = new f(0, targetFrame).iterator();
        while (it2.hasNext()) {
            int iC2 = ((G) it2).c();
            c cVar2 = this.bitmapFrameRenderer;
            Bitmap bitmapM2 = targetBitmap.m0();
            l.f(bitmapM2, "get(...)");
            cVar2.a(iC2, bitmapM2);
        }
    }

    private final P4.a<Bitmap> o(P4.a<Bitmap> aVar, Bitmap bitmap) {
        if (aVar.B0() && !l.c(aVar.m0(), bitmap)) {
            Canvas canvas = new Canvas(aVar.m0());
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        return aVar;
    }

    @Override // p255q5.j
    public void a(int width, int height, Fc.a<E> onAnimationLoaded) {
        l.g(onAnimationLoaded, "onAnimationLoaded");
        l(width, height);
        onAnimationLoaded.invoke();
    }

    @Override // p255q5.j
    public l b(int frameNumber, int width, int height) {
        Integer num = this.compressionFrameMap.get(Integer.valueOf(frameNumber));
        if (num == null) {
            return i(frameNumber);
        }
        int iIntValue = num.intValue();
        this.lastRenderedFrameNumber = iIntValue;
        a aVar = this.bufferFramesHash.get(num);
        if (aVar == null || !aVar.b()) {
            aVar = null;
        }
        if (aVar == null) {
            l(width, height);
            return i(iIntValue);
        }
        if (this.frameSequence.c(this.thresholdFrame, iIntValue, this.bufferSize)) {
            l(width, height);
        }
        return new l(aVar.a().clone(), l.a.SUCCESS);
    }

    @Override // p255q5.j
    public void c(int fps) {
        Map<Integer, Integer> mapA = this.fpsCompressor.a(getAnimationInformation().j() * Lc.g.d(getAnimationInformation().b(), 1), getAnimationInformation().a(), Lc.g.h(fps, j(getAnimationInformation())));
        this.compressionFrameMap = mapA;
        this.renderableFrameIndexes = C3181o.T0(mapA.values());
    }

    @Override // p255q5.j
    public void clear() {
        Collection<a> collectionValues = this.bufferFramesHash.values();
        l.f(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a) it.next()).c();
        }
        this.bufferFramesHash.clear();
        this.lastRenderedFrameNumber = -1;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public p180l5.d getAnimationInformation() {
        return this.animationInformation;
    }

    @Override // p255q5.j
    public void onStop() {
        j.a.a(this);
    }
}
