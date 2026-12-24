package p007a4;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p284s4.k;

/* JADX INFO: compiled from: SizeConfigStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f13370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f13371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f13372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f13373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f13374h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f13375a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<b, Bitmap> f13376b = new g<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f13377c = new HashMap();

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13378a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f13378a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13378a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13378a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13378a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f13379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f13381c;

        public b(c cVar) {
            this.f13379a = cVar;
        }

        @Override // p007a4.l
        public void a() {
            this.f13379a.c(this);
        }

        public void b(int i10, Bitmap.Config config) {
            this.f13380b = i10;
            this.f13381c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f13380b == bVar.f13380b && k.d(this.f13381c, bVar.f13381c);
        }

        public int hashCode() {
            int i10 = this.f13380b * 31;
            Bitmap.Config config = this.f13381c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.h(this.f13380b, this.f13381c);
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static class c extends p007a4.c<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p007a4.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i10, Bitmap.Config config) {
            b bVarB = b();
            bVarB.b(i10, config);
            return bVarB;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f13370d = configArr;
        f13371e = configArr;
        f13372f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f13373g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f13374h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num2 = navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    private b g(int i10, Bitmap.Config config) {
        b bVarE = this.f13375a.e(i10, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer numCeilingKey = j(config2).ceilingKey(Integer.valueOf(i10));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i10 * 8) {
                if (numCeilingKey.intValue() == i10) {
                    if (config2 == null) {
                        if (config == null) {
                            return bVarE;
                        }
                    } else if (config2.equals(config)) {
                        return bVarE;
                    }
                }
                this.f13375a.c(bVarE);
                return this.f13375a.e(numCeilingKey.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            return f13371e;
        }
        int i10 = a.f13378a[config.ordinal()];
        if (i10 == 1) {
            return f13370d;
        }
        if (i10 == 2) {
            return f13372f;
        }
        if (i10 != 3) {
            return i10 != 4 ? new Bitmap.Config[]{config} : f13374h;
        }
        return f13373g;
    }

    private NavigableMap<Integer, Integer> j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f13377c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f13377c.put(config, treeMap);
        return treeMap;
    }

    @Override // p007a4.k
    public String a(int i10, int i11, Bitmap.Config config) {
        return h(k.g(i10, i11, config), config);
    }

    @Override // p007a4.k
    public int b(Bitmap bitmap) {
        return k.h(bitmap);
    }

    @Override // p007a4.k
    public void c(Bitmap bitmap) {
        b bVarE = this.f13375a.e(k.h(bitmap), bitmap.getConfig());
        this.f13376b.d(bVarE, bitmap);
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num = navigableMapJ.get(Integer.valueOf(bVarE.f13380b));
        navigableMapJ.put(Integer.valueOf(bVarE.f13380b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // p007a4.k
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        b bVarG = g(k.g(i10, i11, config), config);
        Bitmap bitmapA = this.f13376b.a(bVarG);
        if (bitmapA != null) {
            f(Integer.valueOf(bVarG.f13380b), bitmapA);
            bitmapA.reconfigure(i10, i11, config);
        }
        return bitmapA;
    }

    @Override // p007a4.k
    public String e(Bitmap bitmap) {
        return h(k.h(bitmap), bitmap.getConfig());
    }

    @Override // p007a4.k
    public Bitmap removeLast() {
        Bitmap bitmapF = this.f13376b.f();
        if (bitmapF != null) {
            f(Integer.valueOf(k.h(bitmapF)), bitmapF);
        }
        return bitmapF;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f13376b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f13377c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f13377c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
