package p185la;

import android.os.Bundle;
import android.util.Pair;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: NativePerformanceWatcherFabric.java */
/* JADX INFO: loaded from: classes2.dex */
public enum f implements ReactMarker.FabricMarkerListener {
    INSTANCE;


    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final List<String> f39120O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final List<String> f39121P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final List<String> f39122Q;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f39137q = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f39138u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f39139v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f39140w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f39141x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f39142y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f39143z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List<Bundle> f39124A = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private HashMap<String, long[]> f39125B = new HashMap<>();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private HashMap<String, long[]> f39126C = new HashMap<>();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private HashMap<String, long[]> f39127D = new HashMap<>();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Pair<String, long[]> f39128E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private ArrayList<String> f39129F = new ArrayList<>();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ArrayList<a> f39130G = new ArrayList<>();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Pair<a, Long> f39131H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f39132I = false;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Bundle f39133J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f39134K = false;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f39135L = true;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f39136M = false;

    /* JADX INFO: compiled from: NativePerformanceWatcherFabric.java */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f39144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f39145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f39146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f39147d;

        public a(String str, String str2) {
            String strSubstring;
            this.f39147d = str;
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf >= 0) {
                String strSubstring2 = str.substring(0, iLastIndexOf);
                strSubstring = str.substring(iLastIndexOf + 1);
                str = strSubstring2;
            } else {
                strSubstring = null;
            }
            this.f39144a = str;
            this.f39145b = strSubstring;
            this.f39146c = str2;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f39120O = arrayList;
        arrayList.add(ReactMarkerConstants.RUN_JS_BUNDLE_START.toString());
        arrayList.add(ReactMarkerConstants.RUN_JS_BUNDLE_END.toString());
        ArrayList arrayList2 = new ArrayList();
        f39121P = arrayList2;
        arrayList2.add(ReactMarkerConstants.NATIVE_MODULE_SETUP_START.toString());
        arrayList2.add(ReactMarkerConstants.NATIVE_MODULE_SETUP_END.toString());
        ArrayList arrayList3 = new ArrayList();
        f39122Q = arrayList3;
        arrayList3.add(ReactMarkerConstants.GET_CONSTANTS_START.toString());
        arrayList3.add(ReactMarkerConstants.GET_CONSTANTS_END.toString());
    }

    f() {
    }

    private void d() {
        p185la.a.a("NativePerfWatcher", "[Marker] clear tentative performance");
        this.f39130G.clear();
        this.f39129F.clear();
        this.f39131H = null;
        this.f39132I = false;
    }

    private Bundle e(String str, long j10, long j11) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putLong("startTime", j10);
        bundle.putLong("duration", j11);
        return bundle;
    }

    private void h(String str, long j10) {
        if (str.equals(ReactMarkerConstants.RUN_JS_BUNDLE_END.toString())) {
            this.f39124A.add(0, e("SETUP_APP_TOTAL", 0L, j10));
        } else if (str.equals(ReactMarkerConstants.CONTENT_APPEARED.toString())) {
            this.f39124A.add(e("FIRST_RENDER", 0L, j10));
            d();
        } else if (str.equals(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END.toString())) {
            this.f39142y = true;
        }
    }

    private void j(a aVar, long j10) {
        if (!this.f39125B.containsKey(aVar.f39144a)) {
            this.f39125B.put(aVar.f39144a, new long[]{j10, 0});
            return;
        }
        long[] jArr = this.f39125B.get(aVar.f39144a);
        jArr[1] = j10;
        long j11 = jArr[0];
        this.f39124A.add(e(aVar.f39144a, j11, j10 - j11));
    }

    private a k(ReactMarkerConstants reactMarkerConstants, String str) {
        return new a(reactMarkerConstants.toString(), str);
    }

    public Bundle[] f() {
        if (!this.f39143z) {
            return new Bundle[0];
        }
        return (Bundle[]) this.f39124A.toArray(new Bundle[this.f39124A.size()]);
    }

    @Override // com.facebook.react.bridge.ReactMarker.FabricMarkerListener
    public void logFabricMarker(ReactMarkerConstants reactMarkerConstants, String str, int i10, long j10) {
        long jNanoTime = this.f39141x + (System.nanoTime() - this.f39140w);
        this.f39141x = jNanoTime;
        long j11 = jNanoTime / 1000000;
        String string = reactMarkerConstants.toString();
        String str2 = string + "(" + str + ")";
        if (string.equals(ReactMarkerConstants.NATIVE_MODULE_SETUP_START.toString())) {
            if (this.f39129F.indexOf(str2) >= 0) {
                p185la.a.b("NativePerfWatcher", "[Marker] Ignore same module marker: " + str2);
                this.f39140w = System.nanoTime();
                return;
            }
            this.f39129F.add(str2);
        }
        a aVarK = k(reactMarkerConstants, str);
        if (!this.f39142y) {
            if (f39120O.contains(string)) {
                j(aVarK, j11);
            }
            h(aVarK.f39147d, j11);
        }
        this.f39140w = System.nanoTime();
    }
}
