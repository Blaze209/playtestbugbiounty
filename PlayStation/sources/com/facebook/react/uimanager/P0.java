package com.facebook.react.uimanager;

import android.os.SystemClock;
import android.view.View;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: UIViewOperationQueue.java */
/* JADX INFO: loaded from: classes2.dex */
public class P0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f25144A = "P0";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1942a0 f25146b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f25149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ReactApplicationContext f25150f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private H6.a f25155k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f25159o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f25160p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f25161q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f25162r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f25163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f25164t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f25165u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f25166v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f25167w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f25168x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f25169y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f25170z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f25145a = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f25147c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f25148d = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<g> f25151g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<r> f25152h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<Runnable> f25153i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayDeque<r> f25154j = new ArrayDeque<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f25156l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f25157m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f25158n = false;

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ long f25171A;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f25173q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ArrayList f25174u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ArrayDeque f25175v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ArrayList f25176w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f25177x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ long f25178y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ long f25179z;

        a(int i10, ArrayList arrayList, ArrayDeque arrayDeque, ArrayList arrayList2, long j10, long j11, long j12, long j13) {
            this.f25173q = i10;
            this.f25174u = arrayList;
            this.f25175v = arrayDeque;
            this.f25176w = arrayList2;
            this.f25177x = j10;
            this.f25178y = j11;
            this.f25179z = j12;
            this.f25171A = j13;
        }

        @Override // java.lang.Runnable
        public void run() {
            X6.b.a(0L, "DispatchUI").a("BatchId", this.f25173q).c();
            try {
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    ArrayList<g> arrayList = this.f25174u;
                    if (arrayList != null) {
                        for (g gVar : arrayList) {
                            try {
                                gVar.d();
                            } catch (RetryableMountingLayerException e10) {
                                if (gVar.a() == 0) {
                                    gVar.b();
                                    P0.this.f25151g.add(gVar);
                                } else {
                                    ReactSoftExceptionLogger.logSoftException(P0.f25144A, new ReactNoCrashSoftException(e10));
                                }
                            } catch (Throwable th) {
                                ReactSoftExceptionLogger.logSoftException(P0.f25144A, th);
                            }
                        }
                    }
                    ArrayDeque arrayDeque = this.f25175v;
                    if (arrayDeque != null) {
                        Iterator it = arrayDeque.iterator();
                        while (it.hasNext()) {
                            ((r) it.next()).c();
                        }
                    }
                    ArrayList arrayList2 = this.f25176w;
                    if (arrayList2 != null) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((r) it2.next()).c();
                        }
                    }
                    if (P0.this.f25158n && P0.this.f25160p == 0) {
                        P0.this.f25160p = this.f25177x;
                        P0.this.f25161q = SystemClock.uptimeMillis();
                        P0.this.f25162r = this.f25178y;
                        P0.this.f25163s = this.f25179z;
                        P0.this.f25164t = jUptimeMillis;
                        P0 p10 = P0.this;
                        p10.f25165u = p10.f25161q;
                        P0.this.f25168x = this.f25171A;
                        X6.a.b(0L, "delayBeforeDispatchViewUpdates", 0, P0.this.f25160p * 1000000);
                        X6.a.h(0L, "delayBeforeDispatchViewUpdates", 0, P0.this.f25163s * 1000000);
                        X6.a.b(0L, "delayBeforeBatchRunStart", 0, P0.this.f25163s * 1000000);
                        X6.a.h(0L, "delayBeforeBatchRunStart", 0, P0.this.f25164t * 1000000);
                    }
                    P0.this.f25146b.clearLayoutAnimation();
                    if (P0.this.f25155k != null) {
                        P0.this.f25155k.b();
                    }
                    X6.a.i(0L);
                } catch (Exception e11) {
                    P0.this.f25157m = true;
                    throw e11;
                }
            } catch (Throwable th2) {
                X6.a.i(0L);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    class b extends GuardedRunnable {
        b(ReactContext reactContext) {
            super(reactContext);
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            P0.this.R();
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class c extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25181c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f25182d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f25183e;

        public c(int i10, int i11, boolean z10, boolean z11) {
            super(i10);
            this.f25181c = i11;
            this.f25183e = z10;
            this.f25182d = z11;
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            if (this.f25183e) {
                P0.this.f25146b.clearJSResponder();
            } else {
                P0.this.f25146b.setJSResponder(this.f25235a, this.f25181c, this.f25182d);
            }
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private class d implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReadableMap f25185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f25186b;

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            P0.this.f25146b.configureLayoutAnimation(this.f25185a, this.f25186b);
        }

        private d(ReadableMap readableMap, Callback callback) {
            this.f25185a = readableMap;
            this.f25186b = callback;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class e extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final D0 f25188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f25189d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final C1979t0 f25190e;

        public e(D0 d10, int i10, String str, C1979t0 c1979t0) {
            super(i10);
            this.f25188c = d10;
            this.f25189d = str;
            this.f25190e = c1979t0;
            X6.a.l(0L, "createView", this.f25235a);
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            X6.a.f(0L, "createView", this.f25235a);
            P0.this.f25146b.createView(this.f25188c, this.f25235a, this.f25189d, this.f25190e);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    @Deprecated
    private final class f extends v implements g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ReadableArray f25193d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f25194e;

        public f(int i10, int i11, ReadableArray readableArray) {
            super(i10);
            this.f25194e = 0;
            this.f25192c = i11;
            this.f25193d = readableArray;
        }

        @Override // com.facebook.react.uimanager.P0.g
        public int a() {
            return this.f25194e;
        }

        @Override // com.facebook.react.uimanager.P0.g
        public void b() {
            this.f25194e++;
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            try {
                P0.this.f25146b.dispatchCommand(this.f25235a, this.f25192c, this.f25193d);
            } catch (Throwable th) {
                ReactSoftExceptionLogger.logSoftException(P0.f25144A, new RuntimeException("Error dispatching View Command", th));
            }
        }

        @Override // com.facebook.react.uimanager.P0.g
        public void d() {
            P0.this.f25146b.dispatchCommand(this.f25235a, this.f25192c, this.f25193d);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private interface g {
        int a();

        void b();

        void d();
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class h extends v implements g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f25196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ReadableArray f25197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f25198e;

        public h(int i10, String str, ReadableArray readableArray) {
            super(i10);
            this.f25198e = 0;
            this.f25196c = str;
            this.f25197d = readableArray;
        }

        @Override // com.facebook.react.uimanager.P0.g
        public int a() {
            return this.f25198e;
        }

        @Override // com.facebook.react.uimanager.P0.g
        public void b() {
            this.f25198e++;
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            try {
                P0.this.f25146b.dispatchCommand(this.f25235a, this.f25196c, this.f25197d);
            } catch (Throwable th) {
                ReactSoftExceptionLogger.logSoftException(P0.f25144A, new RuntimeException("Error dispatching View Command", th));
            }
        }

        @Override // com.facebook.react.uimanager.P0.g
        public void d() {
            P0.this.f25146b.dispatchCommand(this.f25235a, this.f25196c, this.f25197d);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private class i extends L {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f25200q;

        private void a(long j10) throws Exception {
            r rVar;
            while (16 - ((System.nanoTime() - j10) / 1000000) >= this.f25200q) {
                synchronized (P0.this.f25148d) {
                    try {
                        if (P0.this.f25154j.isEmpty()) {
                            return;
                        } else {
                            rVar = (r) P0.this.f25154j.pollFirst();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    rVar.c();
                    P0.this.f25159o += SystemClock.uptimeMillis() - jUptimeMillis;
                } catch (Exception e10) {
                    P0.this.f25157m = true;
                    throw e10;
                }
            }
        }

        @Override // com.facebook.react.uimanager.L
        public void doFrameGuarded(long j10) {
            if (P0.this.f25157m) {
                M4.a.J("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
                return;
            }
            X6.a.c(0L, "dispatchNonBatchedUIOperations");
            try {
                a(j10);
                X6.a.i(0L);
                P0.this.R();
                com.facebook.react.modules.core.b.h().k(com.facebook.react.modules.core.b.a.DISPATCH_UI, this);
            } catch (Throwable th) {
                X6.a.i(0L);
                throw th;
            }
        }

        private i(ReactContext reactContext, int i10) {
            super(reactContext);
            this.f25200q = i10;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class j implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f25203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f25204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Callback f25205d;

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            try {
                P0.this.f25146b.measure(this.f25202a, P0.this.f25145a);
                float f10 = P0.this.f25145a[0];
                float f11 = P0.this.f25145a[1];
                int iFindTargetTagForTouch = P0.this.f25146b.findTargetTagForTouch(this.f25202a, this.f25203b, this.f25204c);
                try {
                    P0.this.f25146b.measure(iFindTargetTagForTouch, P0.this.f25145a);
                    this.f25205d.invoke(Integer.valueOf(iFindTargetTagForTouch), Float.valueOf(C1950e0.f(P0.this.f25145a[0] - f10)), Float.valueOf(C1950e0.f(P0.this.f25145a[1] - f11)), Float.valueOf(C1950e0.f(P0.this.f25145a[2])), Float.valueOf(C1950e0.f(P0.this.f25145a[3])));
                } catch (O unused) {
                    this.f25205d.invoke(new Object[0]);
                }
            } catch (O unused2) {
                this.f25205d.invoke(new Object[0]);
            }
        }

        private j(int i10, float f10, float f11, Callback callback) {
            this.f25202a = i10;
            this.f25203b = f10;
            this.f25204c = f11;
            this.f25205d = callback;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class k extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f25207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final R0[] f25208d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f25209e;

        public k(int i10, int[] iArr, R0[] r0Arr, int[] iArr2) {
            super(i10);
            this.f25207c = iArr;
            this.f25208d = r0Arr;
            this.f25209e = iArr2;
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            P0.this.f25146b.manageChildren(this.f25235a, this.f25207c, this.f25208d, this.f25209e);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class l implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f25212b;

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            try {
                P0.this.f25146b.measureInWindow(this.f25211a, P0.this.f25145a);
                this.f25212b.invoke(Float.valueOf(C1950e0.f(P0.this.f25145a[0])), Float.valueOf(C1950e0.f(P0.this.f25145a[1])), Float.valueOf(C1950e0.f(P0.this.f25145a[2])), Float.valueOf(C1950e0.f(P0.this.f25145a[3])));
            } catch (C1946c0 unused) {
                this.f25212b.invoke(new Object[0]);
            }
        }

        private l(int i10, Callback callback) {
            this.f25211a = i10;
            this.f25212b = callback;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class m implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f25215b;

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            try {
                P0.this.f25146b.measure(this.f25214a, P0.this.f25145a);
                this.f25215b.invoke(0, 0, Float.valueOf(C1950e0.f(P0.this.f25145a[2])), Float.valueOf(C1950e0.f(P0.this.f25145a[3])), Float.valueOf(C1950e0.f(P0.this.f25145a[0])), Float.valueOf(C1950e0.f(P0.this.f25145a[1])));
            } catch (C1946c0 unused) {
                this.f25215b.invoke(new Object[0]);
            }
        }

        private m(int i10, Callback callback) {
            this.f25214a = i10;
            this.f25215b = callback;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class n extends v {
        public n(int i10) {
            super(i10);
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            P0.this.f25146b.removeRootView(this.f25235a);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class o extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25218c;

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            try {
                P0.this.f25146b.sendAccessibilityEvent(this.f25235a, this.f25218c);
            } catch (RetryableMountingLayerException e10) {
                ReactSoftExceptionLogger.logSoftException(P0.f25144A, e10);
            }
        }

        private o(int i10, int i11) {
            super(i10);
            this.f25218c = i11;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private class p implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f25220a;

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            P0.this.f25146b.setLayoutAnimationEnabled(this.f25220a);
        }

        private p(boolean z10) {
            this.f25220a = z10;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private class q implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H0 f25222a;

        public q(H0 h10) {
            this.f25222a = h10;
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            this.f25222a.a(P0.this.f25146b);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    public interface r {
        void c();
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class s extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f25225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f25226e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f25227f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f25228g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final com.facebook.yoga.h f25229h;

        public s(int i10, int i11, int i12, int i13, int i14, int i15, com.facebook.yoga.h hVar) {
            super(i11);
            this.f25224c = i10;
            this.f25225d = i12;
            this.f25226e = i13;
            this.f25227f = i14;
            this.f25228g = i15;
            this.f25229h = hVar;
            X6.a.l(0L, "updateLayout", this.f25235a);
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            X6.a.f(0L, "updateLayout", this.f25235a);
            P0.this.f25146b.updateLayout(this.f25224c, this.f25235a, this.f25225d, this.f25226e, this.f25227f, this.f25228g, this.f25229h);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class t extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C1979t0 f25231c;

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            P0.this.f25146b.updateProperties(this.f25235a, this.f25231c);
        }

        private t(int i10, C1979t0 c1979t0) {
            super(i10);
            this.f25231c = c1979t0;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class u extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f25233c;

        public u(int i10, Object obj) {
            super(i10);
            this.f25233c = obj;
        }

        @Override // com.facebook.react.uimanager.P0.r
        public void c() {
            P0.this.f25146b.updateViewExtraData(this.f25235a, this.f25233c);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private abstract class v implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25235a;

        public v(int i10) {
            this.f25235a = i10;
        }
    }

    public P0(ReactApplicationContext reactApplicationContext, C1942a0 c1942a0, int i10) {
        this.f25146b = c1942a0;
        this.f25149e = new i(reactApplicationContext, i10 == -1 ? 8 : i10);
        this.f25150f = reactApplicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        if (this.f25157m) {
            M4.a.J("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
            return;
        }
        synchronized (this.f25147c) {
            if (this.f25153i.isEmpty()) {
                return;
            }
            ArrayList<Runnable> arrayList = this.f25153i;
            this.f25153i = new ArrayList<>();
            long jUptimeMillis = SystemClock.uptimeMillis();
            Iterator<Runnable> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            if (this.f25158n) {
                this.f25166v = SystemClock.uptimeMillis() - jUptimeMillis;
                this.f25167w = this.f25159o;
                this.f25158n = false;
                X6.a.b(0L, "batchedExecutionTime", 0, jUptimeMillis * 1000000);
                X6.a.g(0L, "batchedExecutionTime", 0);
            }
            this.f25159o = 0L;
        }
    }

    public void A() {
        this.f25152h.add(new c(0, 0, true, false));
    }

    public void B(ReadableMap readableMap, Callback callback) {
        this.f25152h.add(new d(readableMap, callback));
    }

    public void C(D0 d10, int i10, String str, C1979t0 c1979t0) {
        synchronized (this.f25148d) {
            this.f25169y++;
            this.f25154j.addLast(new e(d10, i10, str, c1979t0));
        }
    }

    @Deprecated
    public void D(int i10, int i11, ReadableArray readableArray) {
        this.f25151g.add(new f(i10, i11, readableArray));
    }

    public void E(int i10, String str, ReadableArray readableArray) {
        this.f25151g.add(new h(i10, str, readableArray));
    }

    public void F(int i10, float f10, float f11, Callback callback) {
        this.f25152h.add(new j(i10, f10, f11, callback));
    }

    public void G(int i10, int[] iArr, R0[] r0Arr, int[] iArr2) {
        this.f25152h.add(new k(i10, iArr, r0Arr, iArr2));
    }

    public void H(int i10, Callback callback) {
        this.f25152h.add(new m(i10, callback));
    }

    public void I(int i10, Callback callback) {
        this.f25152h.add(new l(i10, callback));
    }

    public void J(int i10) {
        this.f25152h.add(new n(i10));
    }

    public void K(int i10, int i11) {
        this.f25152h.add(new o(i10, i11));
    }

    public void L(int i10, int i11, boolean z10) {
        this.f25152h.add(new c(i10, i11, false, z10));
    }

    public void M(boolean z10) {
        this.f25152h.add(new p(z10));
    }

    public void N(H0 h10) {
        this.f25152h.add(new q(h10));
    }

    public void O(int i10, Object obj) {
        this.f25152h.add(new u(i10, obj));
    }

    public void P(int i10, int i11, int i12, int i13, int i14, int i15, com.facebook.yoga.h hVar) {
        this.f25152h.add(new s(i10, i11, i12, i13, i14, i15, hVar));
    }

    public void Q(int i10, String str, C1979t0 c1979t0) {
        this.f25170z++;
        this.f25152h.add(new t(i10, c1979t0));
    }

    C1942a0 S() {
        return this.f25146b;
    }

    public Map<String, Long> T() {
        HashMap map = new HashMap();
        map.put("CommitStartTime", Long.valueOf(this.f25160p));
        map.put("CommitEndTime", Long.valueOf(this.f25161q));
        map.put("LayoutTime", Long.valueOf(this.f25162r));
        map.put("DispatchViewUpdatesTime", Long.valueOf(this.f25163s));
        map.put("RunStartTime", Long.valueOf(this.f25164t));
        map.put("RunEndTime", Long.valueOf(this.f25165u));
        map.put("BatchedExecutionTime", Long.valueOf(this.f25166v));
        map.put("NonBatchedExecutionTime", Long.valueOf(this.f25167w));
        map.put("NativeModulesThreadCpuTime", Long.valueOf(this.f25168x));
        map.put("CreateViewCount", Long.valueOf(this.f25169y));
        map.put("UpdatePropsCount", Long.valueOf(this.f25170z));
        return map;
    }

    public boolean U() {
        return this.f25152h.isEmpty() && this.f25151g.isEmpty();
    }

    void V() {
        this.f25156l = false;
        com.facebook.react.modules.core.b.h().n(com.facebook.react.modules.core.b.a.DISPATCH_UI, this.f25149e);
        R();
    }

    public void W(H0 h10) {
        this.f25152h.add(0, new q(h10));
    }

    public void X() {
        this.f25158n = true;
        this.f25160p = 0L;
        this.f25169y = 0L;
        this.f25170z = 0L;
    }

    void Y() {
        this.f25156l = true;
        if (p211n6.b.j()) {
            return;
        }
        com.facebook.react.modules.core.b.h().k(com.facebook.react.modules.core.b.a.DISPATCH_UI, this.f25149e);
    }

    public void Z(H6.a aVar) {
        this.f25155k = aVar;
    }

    public void y(int i10, View view) {
        this.f25146b.addRootView(i10, view);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00ba */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z(int r20, long r21, long r23) throws java.lang.Throwable {
        /*
            r19 = this;
            r15 = r19
            r0 = r20
            java.lang.String r1 = "UIViewOperationQueue.dispatchViewUpdates"
            r13 = 0
            X6.b$a r1 = X6.b.a(r13, r1)
            java.lang.String r2 = "batchId"
            X6.b$a r1 = r1.a(r2, r0)
            r1.c()
            long r11 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L31
            long r16 = android.os.SystemClock.currentThreadTimeMillis()     // Catch: java.lang.Throwable -> L31
            java.util.ArrayList<com.facebook.react.uimanager.P0$g> r1 = r15.f25151g     // Catch: java.lang.Throwable -> L31
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L31
            r2 = 0
            if (r1 != 0) goto L35
            java.util.ArrayList<com.facebook.react.uimanager.P0$g> r1 = r15.f25151g     // Catch: java.lang.Throwable -> L31
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L31
            r3.<init>()     // Catch: java.lang.Throwable -> L31
            r15.f25151g = r3     // Catch: java.lang.Throwable -> L31
            r4 = r1
            goto L36
        L31:
            r0 = move-exception
            r2 = r13
            goto Lbc
        L35:
            r4 = r2
        L36:
            java.util.ArrayList<com.facebook.react.uimanager.P0$r> r1 = r15.f25152h     // Catch: java.lang.Throwable -> L31
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L49
            java.util.ArrayList<com.facebook.react.uimanager.P0$r> r1 = r15.f25152h     // Catch: java.lang.Throwable -> L31
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L31
            r3.<init>()     // Catch: java.lang.Throwable -> L31
            r15.f25152h = r3     // Catch: java.lang.Throwable -> L31
            r6 = r1
            goto L4a
        L49:
            r6 = r2
        L4a:
            java.lang.Object r1 = r15.f25148d     // Catch: java.lang.Throwable -> L31
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L31
            java.util.ArrayDeque<com.facebook.react.uimanager.P0$r> r3 = r15.f25154j     // Catch: java.lang.Throwable -> L60
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L60
            if (r3 != 0) goto L5e
            java.util.ArrayDeque<com.facebook.react.uimanager.P0$r> r2 = r15.f25154j     // Catch: java.lang.Throwable -> L60
            java.util.ArrayDeque r3 = new java.util.ArrayDeque     // Catch: java.lang.Throwable -> L60
            r3.<init>()     // Catch: java.lang.Throwable -> L60
            r15.f25154j = r3     // Catch: java.lang.Throwable -> L60
        L5e:
            r5 = r2
            goto L63
        L60:
            r0 = move-exception
            r2 = r13
            goto Lb8
        L63:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L60
            H6.a r1 = r15.f25155k     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L6b
            r1.a()     // Catch: java.lang.Throwable -> L31
        L6b:
            com.facebook.react.uimanager.P0$a r9 = new com.facebook.react.uimanager.P0$a     // Catch: java.lang.Throwable -> L31
            r1 = r9
            r2 = r19
            r3 = r20
            r7 = r21
            r18 = r9
            r9 = r23
            r13 = r16
            r1.<init>(r3, r4, r5, r6, r7, r9, r11, r13)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = "acquiring mDispatchRunnablesLock"
            r2 = 0
            X6.b$a r1 = X6.b.a(r2, r1)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r4 = "batchId"
            X6.b$a r0 = r1.a(r4, r0)     // Catch: java.lang.Throwable -> Lab
            r0.c()     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r1 = r15.f25147c     // Catch: java.lang.Throwable -> Lab
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lab
            X6.a.i(r2)     // Catch: java.lang.Throwable -> Lb1
            java.util.ArrayList<java.lang.Runnable> r0 = r15.f25153i     // Catch: java.lang.Throwable -> Lb1
            r4 = r18
            r0.add(r4)     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb1
            boolean r0 = r15.f25156l     // Catch: java.lang.Throwable -> Lab
            if (r0 != 0) goto Lad
            com.facebook.react.uimanager.P0$b r0 = new com.facebook.react.uimanager.P0$b     // Catch: java.lang.Throwable -> Lab
            com.facebook.react.bridge.ReactApplicationContext r1 = r15.f25150f     // Catch: java.lang.Throwable -> Lab
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lab
            com.facebook.react.bridge.UiThreadUtil.runOnUiThread(r0)     // Catch: java.lang.Throwable -> Lab
            goto Lad
        Lab:
            r0 = move-exception
            goto Lbc
        Lad:
            X6.a.i(r2)
            return
        Lb1:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb1
            throw r0     // Catch: java.lang.Throwable -> Lab
        Lb4:
            r0 = move-exception
            r2 = 0
            goto Lbc
        Lb8:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lba
            throw r0     // Catch: java.lang.Throwable -> Lab
        Lba:
            r0 = move-exception
            goto Lb8
        Lbc:
            X6.a.i(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.P0.z(int, long, long):void");
    }
}
