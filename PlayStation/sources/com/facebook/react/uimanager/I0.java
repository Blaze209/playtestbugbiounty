package com.facebook.react.uimanager;

import android.os.SystemClock;
import android.view.View;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: UIImplementation.java */
/* JADX INFO: loaded from: classes2.dex */
public class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f25118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final EventDispatcher f25119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ReactApplicationContext f25120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final A0 f25121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Y0 f25122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final P0 f25123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C1944b0 f25124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f25125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f25126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f25127j;

    /* JADX INFO: compiled from: UIImplementation.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC1975r0 f25128q;

        a(InterfaceC1975r0 interfaceC1975r0) {
            this.f25128q = interfaceC1975r0;
        }

        @Override // java.lang.Runnable
        public void run() {
            I0.this.f25121d.b(this.f25128q);
        }
    }

    I0(ReactApplicationContext reactApplicationContext, Y0 y10, EventDispatcher eventDispatcher, int i10) {
        this(reactApplicationContext, y10, new P0(reactApplicationContext, new C1942a0(y10), i10), eventDispatcher);
    }

    private void A(InterfaceC1975r0 interfaceC1975r0) {
        if (interfaceC1975r0.hasUpdates()) {
            for (int i10 = 0; i10 < interfaceC1975r0.getChildCount(); i10++) {
                A(interfaceC1975r0.getChildAt(i10));
            }
            interfaceC1975r0.onBeforeLayout(this.f25124g);
        }
    }

    private void L(InterfaceC1975r0 interfaceC1975r0) {
        C1944b0.j(interfaceC1975r0);
        this.f25121d.g(interfaceC1975r0.getReactTag());
        for (int childCount = interfaceC1975r0.getChildCount() - 1; childCount >= 0; childCount--) {
            L(interfaceC1975r0.getChildAt(childCount));
        }
        interfaceC1975r0.removeAndDisposeAllChildren();
    }

    private void c(InterfaceC1975r0 interfaceC1975r0) {
        NativeModule nativeModule = (ViewManager) p009a6.a.c(this.f25122e.c(interfaceC1975r0.getViewClass()));
        if (!(nativeModule instanceof N)) {
            throw new O("Trying to use view " + interfaceC1975r0.getViewClass() + " as a parent, but its Manager doesn't extends ViewGroupManager");
        }
        N n10 = (N) nativeModule;
        if (n10 == null || !n10.needsCustomLayoutForChildren()) {
            return;
        }
        throw new O("Trying to measure a view using measureLayout/measureLayoutRelativeToParent relative to an ancestor that requires custom layout for it's children (" + interfaceC1975r0.getViewClass() + "). Use measure instead.");
    }

    private boolean e(int i10, String str) {
        if (this.f25121d.c(i10) != null) {
            return true;
        }
        String str2 = "Unable to execute operation " + str + " on view with tag: " + i10 + ", since the view does not exist";
        if (p090f6.a.DEBUG) {
            throw new O(str2);
        }
        M4.a.J("ReactNative", str2);
        return false;
    }

    private void n() {
        if (this.f25123f.U()) {
            m(-1);
        }
    }

    private void y(int i10, int i11, int[] iArr) {
        InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
        InterfaceC1975r0 interfaceC1975r0C2 = this.f25121d.c(i11);
        if (interfaceC1975r0C == null || interfaceC1975r0C2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Tag ");
            if (interfaceC1975r0C != null) {
                i10 = i11;
            }
            sb2.append(i10);
            sb2.append(" does not exist");
            throw new O(sb2.toString());
        }
        if (interfaceC1975r0C != interfaceC1975r0C2) {
            for (InterfaceC1975r0 parent = interfaceC1975r0C.getParent(); parent != interfaceC1975r0C2; parent = parent.getParent()) {
                if (parent == null) {
                    throw new O("Tag " + i11 + " is not an ancestor of tag " + i10);
                }
            }
        }
        z(interfaceC1975r0C, interfaceC1975r0C2, iArr);
    }

    private void z(InterfaceC1975r0 interfaceC1975r0, InterfaceC1975r0 interfaceC1975r1, int[] iArr) {
        int iRound;
        int iRound2;
        if (interfaceC1975r0 == interfaceC1975r1 || interfaceC1975r0.isVirtual()) {
            iRound = 0;
            iRound2 = 0;
        } else {
            iRound = Math.round(interfaceC1975r0.getLayoutX());
            iRound2 = Math.round(interfaceC1975r0.getLayoutY());
            for (InterfaceC1975r0 parent = interfaceC1975r0.getParent(); parent != interfaceC1975r1; parent = parent.getParent()) {
                p009a6.a.c(parent);
                c(parent);
                iRound += Math.round(parent.getLayoutX());
                iRound2 += Math.round(parent.getLayoutY());
            }
            c(interfaceC1975r1);
        }
        iArr[0] = iRound;
        iArr[1] = iRound2;
        iArr[2] = interfaceC1975r0.getScreenWidth();
        iArr[3] = interfaceC1975r0.getScreenHeight();
    }

    public void B() {
        this.f25127j = false;
        this.f25122e.f();
    }

    public void D() {
        this.f25123f.V();
    }

    public void E() {
        this.f25123f.Y();
    }

    public void F(H0 h10) {
        this.f25123f.W(h10);
    }

    public void G() {
        this.f25123f.X();
    }

    public <T extends View> void H(T t10, int i10, D0 d10) {
        synchronized (this.f25118a) {
            InterfaceC1975r0 interfaceC1975r0H = h();
            interfaceC1975r0H.setReactTag(i10);
            interfaceC1975r0H.setThemedContext(d10);
            d10.runOnNativeModulesQueueThread(new a(interfaceC1975r0H));
            this.f25123f.y(i10, t10);
        }
    }

    public void I(int i10) {
        synchronized (this.f25118a) {
            this.f25121d.h(i10);
        }
    }

    public void J(int i10) {
        I(i10);
        this.f25123f.J(i10);
    }

    protected final void K(InterfaceC1975r0 interfaceC1975r0) {
        L(interfaceC1975r0);
        interfaceC1975r0.dispose();
    }

    public int M(int i10) {
        if (this.f25121d.f(i10)) {
            return i10;
        }
        InterfaceC1975r0 interfaceC1975r0N = N(i10);
        if (interfaceC1975r0N != null) {
            return interfaceC1975r0N.getRootTag();
        }
        M4.a.J("ReactNative", "Warning : attempted to resolve a non-existent react shadow node. reactTag=" + i10);
        return 0;
    }

    public final InterfaceC1975r0 N(int i10) {
        return this.f25121d.c(i10);
    }

    protected final ViewManager O(String str) {
        return this.f25122e.e(str);
    }

    public void P(int i10, int i11) {
        this.f25123f.K(i10, i11);
    }

    public void Q(int i10, ReadableArray readableArray) {
        if (this.f25127j) {
            synchronized (this.f25118a) {
                try {
                    InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
                    for (int i11 = 0; i11 < readableArray.size(); i11++) {
                        InterfaceC1975r0 interfaceC1975r0C2 = this.f25121d.c(readableArray.getInt(i11));
                        if (interfaceC1975r0C2 == null) {
                            throw new O("Trying to add unknown view tag: " + readableArray.getInt(i11));
                        }
                        interfaceC1975r0C.addChildAt(interfaceC1975r0C2, i11);
                    }
                    this.f25124g.k(interfaceC1975r0C, readableArray);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void R(int i10, boolean z10) {
        InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
        if (interfaceC1975r0C == null) {
            return;
        }
        while (interfaceC1975r0C.getNativeKind() == Z.NONE) {
            interfaceC1975r0C = interfaceC1975r0C.getParent();
        }
        this.f25123f.L(interfaceC1975r0C.getReactTag(), i10, z10);
    }

    public void S(boolean z10) {
        this.f25123f.M(z10);
    }

    public void T(H6.a aVar) {
        this.f25123f.Z(aVar);
    }

    public void U(int i10, Object obj) {
        InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
        if (interfaceC1975r0C != null) {
            interfaceC1975r0C.setLocalData(obj);
            n();
        } else {
            M4.a.J("ReactNative", "Attempt to set local data for view with unknown tag: " + i10);
        }
    }

    public void V(int i10, C1979t0 c1979t0) {
        UiThreadUtil.assertOnUiThread();
        this.f25123f.S().updateProperties(i10, c1979t0);
    }

    public void W(int i10, int i11, int i12, int i13, int i14) {
        InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
        if (interfaceC1975r0C == null) {
            M4.a.J("ReactNative", "Tried to update size of non-existent tag: " + i10);
            return;
        }
        interfaceC1975r0C.setPadding(4, i12);
        interfaceC1975r0C.setPadding(1, i11);
        interfaceC1975r0C.setPadding(5, i14);
        interfaceC1975r0C.setPadding(3, i13);
        n();
    }

    public void X(int i10, int i11, int i12) {
        InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
        if (interfaceC1975r0C != null) {
            interfaceC1975r0C.setStyleWidth(i11);
            interfaceC1975r0C.setStyleHeight(i12);
            n();
        } else {
            M4.a.J("ReactNative", "Tried to update size of non-existent tag: " + i10);
        }
    }

    public void Y(int i10, int i11, int i12) {
        InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
        if (interfaceC1975r0C != null) {
            Z(interfaceC1975r0C, i11, i12);
            return;
        }
        M4.a.J("ReactNative", "Tried to update non-existent root tag: " + i10);
    }

    public void Z(InterfaceC1975r0 interfaceC1975r0, int i10, int i11) {
        interfaceC1975r0.setMeasureSpecs(i10, i11);
    }

    public void a(H0 h10) {
        this.f25123f.N(h10);
    }

    public void a0(int i10, String str, ReadableMap readableMap) {
        if (this.f25127j) {
            if (this.f25122e.c(str) == null) {
                throw new O("Got unknown view type: " + str);
            }
            InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
            if (interfaceC1975r0C == null) {
                throw new O("Trying to update non-existent view with tag " + i10);
            }
            if (readableMap != null) {
                C1979t0 c1979t0 = new C1979t0(readableMap);
                interfaceC1975r0C.updateProperties(c1979t0);
                t(interfaceC1975r0C, str, c1979t0);
            }
        }
    }

    protected void b(InterfaceC1975r0 interfaceC1975r0, float f10, float f11, List<InterfaceC1975r0> list) {
        if (interfaceC1975r0.hasUpdates()) {
            if (interfaceC1975r0.dispatchUpdatesWillChangeLayout(f10, f11) && interfaceC1975r0.shouldNotifyOnLayout() && !this.f25121d.f(interfaceC1975r0.getReactTag())) {
                list.add(interfaceC1975r0);
            }
            Iterable<? extends InterfaceC1975r0> iterableCalculateLayoutOnChildren = interfaceC1975r0.calculateLayoutOnChildren();
            if (iterableCalculateLayoutOnChildren != null) {
                Iterator<? extends InterfaceC1975r0> it = iterableCalculateLayoutOnChildren.iterator();
                while (it.hasNext()) {
                    b(it.next(), interfaceC1975r0.getLayoutX() + f10, interfaceC1975r0.getLayoutY() + f11, list);
                }
            }
            interfaceC1975r0.dispatchUpdates(f10, f11, this.f25123f, this.f25124g);
            interfaceC1975r0.markUpdateSeen();
            this.f25124g.p(interfaceC1975r0);
        }
    }

    protected void b0() {
        X6.a.c(0L, "UIImplementation.updateViewHierarchy");
        for (int i10 = 0; i10 < this.f25121d.d(); i10++) {
            try {
                InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(this.f25121d.e(i10));
                if (interfaceC1975r0C.getWidthMeasureSpec() != null && interfaceC1975r0C.getHeightMeasureSpec() != null) {
                    X6.b.a(0L, "UIImplementation.notifyOnBeforeLayoutRecursive").a("rootTag", interfaceC1975r0C.getReactTag()).c();
                    try {
                        A(interfaceC1975r0C);
                        X6.a.i(0L);
                        d(interfaceC1975r0C);
                        X6.b.a(0L, "UIImplementation.applyUpdatesRecursive").a("rootTag", interfaceC1975r0C.getReactTag()).c();
                        try {
                            ArrayList arrayList = new ArrayList();
                            b(interfaceC1975r0C, 0.0f, 0.0f, arrayList);
                            for (InterfaceC1975r0 interfaceC1975r0 : arrayList) {
                                this.f25119b.c(C1948d0.d(-1, interfaceC1975r0.getReactTag(), interfaceC1975r0.getScreenX(), interfaceC1975r0.getScreenY(), interfaceC1975r0.getScreenWidth(), interfaceC1975r0.getScreenHeight()));
                            }
                            X6.a.i(0L);
                        } catch (Throwable th) {
                            X6.a.i(0L);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        X6.a.i(0L);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                X6.a.i(0L);
                throw th3;
            }
        }
        X6.a.i(0L);
    }

    @Deprecated
    public void c0(int i10, int i11, Callback callback) {
        InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
        InterfaceC1975r0 interfaceC1975r0C2 = this.f25121d.c(i11);
        if (interfaceC1975r0C == null || interfaceC1975r0C2 == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            callback.invoke(Boolean.valueOf(interfaceC1975r0C.isDescendantOf(interfaceC1975r0C2)));
        }
    }

    protected void d(InterfaceC1975r0 interfaceC1975r0) {
        X6.b.a(0L, "cssRoot.calculateLayout").a("rootTag", interfaceC1975r0.getReactTag()).c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            int iIntValue = interfaceC1975r0.getWidthMeasureSpec().intValue();
            int iIntValue2 = interfaceC1975r0.getHeightMeasureSpec().intValue();
            float size = Float.NaN;
            float size2 = View.MeasureSpec.getMode(iIntValue) == 0 ? Float.NaN : View.MeasureSpec.getSize(iIntValue);
            if (View.MeasureSpec.getMode(iIntValue2) != 0) {
                size = View.MeasureSpec.getSize(iIntValue2);
            }
            interfaceC1975r0.calculateLayout(size2, size);
        } finally {
            X6.a.i(0L);
            this.f25126i = SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }

    public void f() {
        this.f25123f.A();
    }

    public void g(ReadableMap readableMap, Callback callback) {
        this.f25123f.B(readableMap, callback);
    }

    protected InterfaceC1975r0 h() {
        C1977s0 c1977s0 = new C1977s0();
        if (com.facebook.react.modules.i18nmanager.a.f().i(this.f25120c)) {
            c1977s0.setLayoutDirection(com.facebook.yoga.h.RTL);
        }
        c1977s0.setViewClassName("Root");
        return c1977s0;
    }

    protected InterfaceC1975r0 i(String str) {
        return this.f25122e.c(str).createShadowNodeInstance(this.f25120c);
    }

    public void j(int i10, String str, int i11, ReadableMap readableMap) {
        C1979t0 c1979t0;
        if (this.f25127j) {
            synchronized (this.f25118a) {
                try {
                    InterfaceC1975r0 interfaceC1975r0I = i(str);
                    InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i11);
                    p009a6.a.d(interfaceC1975r0C, "Root node with tag " + i11 + " doesn't exist");
                    interfaceC1975r0I.setReactTag(i10);
                    interfaceC1975r0I.setViewClassName(str);
                    interfaceC1975r0I.setRootTag(interfaceC1975r0C.getReactTag());
                    interfaceC1975r0I.setThemedContext(interfaceC1975r0C.getThemedContext());
                    this.f25121d.a(interfaceC1975r0I);
                    if (readableMap != null) {
                        c1979t0 = new C1979t0(readableMap);
                        interfaceC1975r0I.updateProperties(c1979t0);
                    } else {
                        c1979t0 = null;
                    }
                    s(interfaceC1975r0I, i11, c1979t0);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Deprecated
    public void k(int i10, int i11, ReadableArray readableArray) {
        if (e(i10, "dispatchViewManagerCommand: " + i11)) {
            this.f25123f.D(i10, i11, readableArray);
        }
    }

    public void l(int i10, String str, ReadableArray readableArray) {
        if (e(i10, "dispatchViewManagerCommand: " + str)) {
            this.f25123f.E(i10, str, readableArray);
        }
    }

    public void m(int i10) {
        X6.b.a(0L, "UIImplementation.dispatchViewUpdates").a("batchId", i10).c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            b0();
            this.f25124g.o();
            this.f25123f.z(i10, jUptimeMillis, this.f25126i);
        } finally {
            X6.a.i(0L);
        }
    }

    public void o(int i10, float f10, float f11, Callback callback) {
        this.f25123f.F(i10, f10, f11, callback);
    }

    public Map<String, Long> p() {
        return this.f25123f.T();
    }

    public int q() {
        return this.f25123f.S().getRootViewNum();
    }

    P0 r() {
        return this.f25123f;
    }

    protected void s(InterfaceC1975r0 interfaceC1975r0, int i10, C1979t0 c1979t0) {
        if (interfaceC1975r0.isVirtual()) {
            return;
        }
        this.f25124g.g(interfaceC1975r0, interfaceC1975r0.getThemedContext(), c1979t0);
    }

    protected void t(InterfaceC1975r0 interfaceC1975r0, String str, C1979t0 c1979t0) {
        if (interfaceC1975r0.isVirtual()) {
            return;
        }
        this.f25124g.m(interfaceC1975r0, str, c1979t0);
    }

    public void u(int i10, ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3, ReadableArray readableArray4, ReadableArray readableArray5) throws Throwable {
        ReadableArray readableArray6 = readableArray;
        if (!this.f25127j) {
            return;
        }
        synchronized (this.f25118a) {
            try {
                InterfaceC1975r0 interfaceC1975r0C = this.f25121d.c(i10);
                int size = readableArray6 == null ? 0 : readableArray.size();
                int size2 = readableArray3 == null ? 0 : readableArray3.size();
                int size3 = readableArray5 == null ? 0 : readableArray5.size();
                if (size != 0 && (readableArray2 == null || size != readableArray2.size())) {
                    throw new O("Size of moveFrom != size of moveTo!");
                }
                if (size2 != 0 && (readableArray4 == null || size2 != readableArray4.size())) {
                    throw new O("Size of addChildTags != size of addAtIndices!");
                }
                int i11 = size + size2;
                R0[] r0Arr = new R0[i11];
                int i12 = size + size3;
                int[] iArr = new int[i12];
                try {
                    int[] iArr2 = new int[i12];
                    int[] iArr3 = new int[size3];
                    if (size > 0) {
                        p009a6.a.c(readableArray);
                        p009a6.a.c(readableArray2);
                        int i13 = 0;
                        while (i13 < size) {
                            int i14 = i12;
                            int i15 = readableArray6.getInt(i13);
                            int reactTag = interfaceC1975r0C.getChildAt(i15).getReactTag();
                            r0Arr[i13] = new R0(reactTag, readableArray2.getInt(i13));
                            iArr[i13] = i15;
                            iArr2[i13] = reactTag;
                            i13++;
                            readableArray6 = readableArray;
                            i12 = i14;
                            iArr3 = iArr3;
                            interfaceC1975r0C = interfaceC1975r0C;
                        }
                    }
                    InterfaceC1975r0 interfaceC1975r0 = interfaceC1975r0C;
                    int[] iArr4 = iArr3;
                    int i16 = i12;
                    if (size2 > 0) {
                        p009a6.a.c(readableArray3);
                        p009a6.a.c(readableArray4);
                        for (int i17 = 0; i17 < size2; i17++) {
                            r0Arr[size + i17] = new R0(readableArray3.getInt(i17), readableArray4.getInt(i17));
                        }
                    }
                    if (size3 > 0) {
                        p009a6.a.c(readableArray5);
                        int i18 = 0;
                        while (i18 < size3) {
                            int i19 = readableArray5.getInt(i18);
                            InterfaceC1975r0 interfaceC1975r1 = interfaceC1975r0;
                            int reactTag2 = interfaceC1975r1.getChildAt(i19).getReactTag();
                            int i20 = size + i18;
                            iArr[i20] = i19;
                            iArr2[i20] = reactTag2;
                            iArr4[i18] = reactTag2;
                            i18++;
                            interfaceC1975r0 = interfaceC1975r1;
                        }
                    }
                    InterfaceC1975r0 interfaceC1975r2 = interfaceC1975r0;
                    Arrays.sort(r0Arr, R0.f25243c);
                    Arrays.sort(iArr);
                    int i21 = -1;
                    for (int i22 = i16 - 1; i22 >= 0; i22--) {
                        int i23 = iArr[i22];
                        if (i23 == i21) {
                            throw new O("Repeated indices in Removal list for view tag: " + i10);
                        }
                        interfaceC1975r2.removeChildAt(i23);
                        i21 = iArr[i22];
                    }
                    int i24 = 0;
                    while (i24 < i11) {
                        R0 r10 = r0Arr[i24];
                        int[] iArr5 = iArr2;
                        InterfaceC1975r0 interfaceC1975r0C2 = this.f25121d.c(r10.f25244a);
                        if (interfaceC1975r0C2 == null) {
                            throw new O("Trying to add unknown view tag: " + r10.f25244a);
                        }
                        interfaceC1975r2.addChildAt(interfaceC1975r0C2, r10.f25245b);
                        i24++;
                        iArr2 = iArr5;
                    }
                    this.f25124g.i(interfaceC1975r2, iArr, iArr2, r0Arr, iArr4);
                    for (int i25 = 0; i25 < size3; i25++) {
                        K(this.f25121d.c(iArr4[i25]));
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public void v(int i10, Callback callback) {
        if (this.f25127j) {
            this.f25123f.H(i10, callback);
        }
    }

    public void w(int i10, Callback callback) {
        if (this.f25127j) {
            this.f25123f.I(i10, callback);
        }
    }

    public void x(int i10, int i11, Callback callback, Callback callback2) {
        if (this.f25127j) {
            try {
                y(i10, i11, this.f25125h);
                callback2.invoke(Float.valueOf(C1950e0.f(this.f25125h[0])), Float.valueOf(C1950e0.f(this.f25125h[1])), Float.valueOf(C1950e0.f(this.f25125h[2])), Float.valueOf(C1950e0.f(this.f25125h[3])));
            } catch (O e10) {
                callback.invoke(e10.getMessage());
            }
        }
    }

    protected I0(ReactApplicationContext reactApplicationContext, Y0 y10, P0 p10, EventDispatcher eventDispatcher) {
        this.f25118a = new Object();
        A0 a10 = new A0();
        this.f25121d = a10;
        this.f25125h = new int[4];
        this.f25126i = 0L;
        this.f25127j = true;
        this.f25120c = reactApplicationContext;
        this.f25122e = y10;
        this.f25123f = p10;
        this.f25124g = new C1944b0(p10, a10);
        this.f25119b = eventDispatcher;
    }

    public void C() {
    }
}
