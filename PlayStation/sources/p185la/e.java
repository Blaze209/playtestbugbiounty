package p185la;

import android.os.Bundle;
import android.util.Pair;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: NativePerformanceWatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public enum e implements ReactMarker.MarkerListener {
    INSTANCE;


    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final List<String> f39090O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final List<String> f39091P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final List<String> f39092Q;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f39107q = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f39108u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f39109v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f39110w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f39111x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f39112y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f39113z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List<Bundle> f39094A = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private HashMap<String, long[]> f39095B = new HashMap<>();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private HashMap<String, long[]> f39096C = new HashMap<>();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private HashMap<String, long[]> f39097D = new HashMap<>();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Pair<String, long[]> f39098E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private ArrayList<String> f39099F = new ArrayList<>();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ArrayList<a> f39100G = new ArrayList<>();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Pair<a, Long> f39101H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f39102I = false;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Bundle f39103J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f39104K = false;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f39105L = true;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f39106M = false;

    /* JADX INFO: compiled from: NativePerformanceWatcher.java */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f39114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f39115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f39116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f39117d;

        public a(String str, String str2) {
            String strSubstring;
            this.f39117d = str;
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf >= 0) {
                String strSubstring2 = str.substring(0, iLastIndexOf);
                strSubstring = str.substring(iLastIndexOf + 1);
                str = strSubstring2;
            } else {
                strSubstring = null;
            }
            this.f39114a = str;
            this.f39115b = strSubstring;
            this.f39116c = str2;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f39090O = arrayList;
        arrayList.add(ReactMarkerConstants.PROCESS_PACKAGES_START.toString());
        arrayList.add(ReactMarkerConstants.PROCESS_PACKAGES_END.toString());
        arrayList.add(ReactMarkerConstants.NATIVE_MODULE_INITIALIZE_START.toString());
        arrayList.add(ReactMarkerConstants.NATIVE_MODULE_INITIALIZE_END.toString());
        arrayList.add(ReactMarkerConstants.RUN_JS_BUNDLE_START.toString());
        arrayList.add(ReactMarkerConstants.RUN_JS_BUNDLE_END.toString());
        ArrayList arrayList2 = new ArrayList();
        f39091P = arrayList2;
        arrayList2.add(ReactMarkerConstants.NATIVE_MODULE_SETUP_START.toString());
        arrayList2.add(ReactMarkerConstants.NATIVE_MODULE_SETUP_END.toString());
        ArrayList arrayList3 = new ArrayList();
        f39092Q = arrayList3;
        arrayList3.add(ReactMarkerConstants.GET_CONSTANTS_START.toString());
        arrayList3.add(ReactMarkerConstants.GET_CONSTANTS_END.toString());
    }

    e() {
    }

    private void d() {
        p185la.a.a("NativePerfWatcher", "[Marker] clear tentative performance");
        this.f39100G.clear();
        this.f39099F.clear();
        this.f39101H = null;
        this.f39102I = false;
    }

    private Bundle e(String str, long j10, long j11) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putLong("startTime", j10);
        bundle.putLong("duration", j11);
        return bundle;
    }

    private void h(String str, long j10) {
        if (str.equals(ReactMarkerConstants.CREATE_REACT_CONTEXT_START.toString())) {
            this.f39094A.add(e("BEFORE_PROCESS_REACT_CONTEXT", 0L, j10));
            return;
        }
        if (str.equals(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END.toString())) {
            this.f39095B.put("LOAD_SCRIPT_FROM_SOURCE", new long[]{j10, 0});
            return;
        }
        if (str.equals(ReactMarkerConstants.RUN_JS_BUNDLE_START.toString())) {
            long[] jArr = this.f39095B.get("LOAD_SCRIPT_FROM_SOURCE");
            jArr[1] = j10;
            List<Bundle> list = this.f39094A;
            long j11 = jArr[0];
            list.add(e("LOAD_SCRIPT_FROM_SOURCE", j11, j10 - j11));
            return;
        }
        if (str.equals(ReactMarkerConstants.RUN_JS_BUNDLE_END.toString())) {
            this.f39094A.add(0, e("SETUP_APP_TOTAL", 0L, j10));
        } else if (str.equals(ReactMarkerConstants.CONTENT_APPEARED.toString())) {
            this.f39094A.add(e("FIRST_RENDER", 0L, j10));
            this.f39112y = true;
            d();
        }
    }

    private void j(a aVar, long j10) {
        if (!this.f39095B.containsKey(aVar.f39114a)) {
            this.f39095B.put(aVar.f39114a, new long[]{j10, 0});
            return;
        }
        long[] jArr = this.f39095B.get(aVar.f39114a);
        jArr[1] = j10;
        long j11 = jArr[0];
        this.f39094A.add(e(aVar.f39114a, j11, j10 - j11));
    }

    private a k(ReactMarkerConstants reactMarkerConstants, String str) {
        return new a(reactMarkerConstants.toString(), str);
    }

    public Bundle[] f() {
        if (!this.f39113z) {
            return new Bundle[0];
        }
        return (Bundle[]) this.f39094A.toArray(new Bundle[this.f39094A.size()]);
    }

    public void l(long j10) {
        this.f39107q = j10;
    }

    @Override // com.facebook.react.bridge.ReactMarker.MarkerListener
    public void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i10) {
        long jNanoTime = this.f39111x + (System.nanoTime() - this.f39110w);
        this.f39111x = jNanoTime;
        long j10 = jNanoTime / 1000000;
        String string = reactMarkerConstants.toString();
        String str2 = string + "(" + str + ")";
        if (string.equals(ReactMarkerConstants.NATIVE_MODULE_SETUP_START.toString())) {
            if (this.f39099F.indexOf(str2) >= 0) {
                p185la.a.b("NativePerfWatcher", "[Marker] Ignore same module marker: " + str2);
                this.f39110w = System.nanoTime();
                return;
            }
            this.f39099F.add(str2);
        }
        a aVarK = k(reactMarkerConstants, str);
        if (!this.f39112y) {
            if (f39090O.contains(string)) {
                j(aVarK, j10);
            }
            h(aVarK.f39117d, j10);
        }
        this.f39110w = System.nanoTime();
    }

    public void m(long j10) {
        this.f39109v = j10 - (this.f39108u - this.f39107q);
    }
}
