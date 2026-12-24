package com.facebook.react.animated;

import android.util.SparseArray;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: NativeAnimatedNodesManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class o implements com.facebook.react.uimanager.events.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReactApplicationContext f24405e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<b> f24401a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<e> f24402b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<b> f24403c = new SparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<EventAnimationDriver> f24404d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24406f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f24407g = new LinkedList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24408h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24409i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24410j = false;

    /* JADX INFO: compiled from: NativeAnimatedNodesManager.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ com.facebook.react.uimanager.events.d f24411q;

        a(com.facebook.react.uimanager.events.d dVar) {
            this.f24411q = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.n(this.f24411q);
        }
    }

    public o(ReactApplicationContext reactApplicationContext) {
        this.f24405e = reactApplicationContext;
    }

    private void C(List<b> list) {
        int i10 = this.f24406f;
        int i11 = i10 + 1;
        this.f24406f = i11;
        if (i11 == 0) {
            this.f24406f = i10 + 2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i12 = 0;
        for (b bVar : list) {
            int i13 = bVar.BFSColor;
            int i14 = this.f24406f;
            if (i13 != i14) {
                bVar.BFSColor = i14;
                i12++;
                arrayDeque.add(bVar);
            }
        }
        while (!arrayDeque.isEmpty()) {
            b bVar2 = (b) arrayDeque.poll();
            if (bVar2.children != null) {
                for (int i15 = 0; i15 < bVar2.children.size(); i15++) {
                    b bVar3 = bVar2.children.get(i15);
                    bVar3.activeIncomingNodes++;
                    int i16 = bVar3.BFSColor;
                    int i17 = this.f24406f;
                    if (i16 != i17) {
                        bVar3.BFSColor = i17;
                        i12++;
                        arrayDeque.add(bVar3);
                    }
                }
            }
        }
        int i18 = this.f24406f;
        int i19 = i18 + 1;
        this.f24406f = i19;
        if (i19 == 0) {
            this.f24406f = i18 + 2;
        }
        int i20 = 0;
        for (b bVar4 : list) {
            if (bVar4.activeIncomingNodes == 0) {
                int i21 = bVar4.BFSColor;
                int i22 = this.f24406f;
                if (i21 != i22) {
                    bVar4.BFSColor = i22;
                    i20++;
                    arrayDeque.add(bVar4);
                }
            }
        }
        int i23 = 0;
        while (!arrayDeque.isEmpty()) {
            b bVar5 = (b) arrayDeque.poll();
            try {
                bVar5.h();
                if (bVar5 instanceof q) {
                    ((q) bVar5).m();
                }
            } catch (JSApplicationCausedNativeException e10) {
                M4.a.n("NativeAnimatedNodesManager", "Native animation workaround, frame lost as result of race condition", e10);
            }
            if (bVar5 instanceof w) {
                ((w) bVar5).m();
            }
            if (bVar5.children != null) {
                for (int i24 = 0; i24 < bVar5.children.size(); i24++) {
                    b bVar6 = bVar5.children.get(i24);
                    int i25 = bVar6.activeIncomingNodes - 1;
                    bVar6.activeIncomingNodes = i25;
                    int i26 = bVar6.BFSColor;
                    int i27 = this.f24406f;
                    if (i26 != i27 && i25 == 0) {
                        bVar6.BFSColor = i27;
                        i20++;
                        arrayDeque.add(bVar6);
                    } else if (i26 == i27) {
                        i23++;
                    }
                }
            }
        }
        if (i12 == i20) {
            this.f24410j = false;
            return;
        }
        if (this.f24410j) {
            return;
        }
        this.f24410j = true;
        M4.a.m("NativeAnimatedNodesManager", "Detected animation cycle or disconnected graph. ");
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            M4.a.m("NativeAnimatedNodesManager", it.next().f());
        }
        IllegalStateException illegalStateException = new IllegalStateException("Looks like animated nodes graph has " + (i23 > 0 ? "cycles (" + i23 + ")" : "disconnected regions") + ", there are " + i12 + " but toposort visited only " + i20);
        boolean z10 = this.f24408h;
        if (z10 && i23 == 0) {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        } else {
            if (!z10) {
                throw illegalStateException;
            }
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(com.facebook.react.uimanager.events.d dVar) {
        if (this.f24404d.isEmpty()) {
            return;
        }
        com.facebook.react.uimanager.events.d.b eventAnimationDriverMatchSpec = dVar.getEventAnimationDriverMatchSpec();
        boolean z10 = false;
        for (EventAnimationDriver eventAnimationDriver : this.f24404d) {
            if (eventAnimationDriverMatchSpec.a(eventAnimationDriver.viewTag, eventAnimationDriver.eventName)) {
                z(eventAnimationDriver.valueNode);
                dVar.dispatchModern(eventAnimationDriver);
                this.f24407g.add(eventAnimationDriver.valueNode);
                z10 = true;
            }
        }
        if (z10) {
            C(this.f24407g);
            this.f24407g.clear();
        }
    }

    private String q(String str) {
        if (!str.startsWith("on")) {
            return str;
        }
        return "top" + str.substring(2);
    }

    private void z(b bVar) {
        WritableArray writableArrayCreateArray = null;
        int i10 = 0;
        while (i10 < this.f24402b.size()) {
            e eVarValueAt = this.f24402b.valueAt(i10);
            if (bVar.equals(eVarValueAt.animatedValue)) {
                if (eVarValueAt.endCallback != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putBoolean("finished", false);
                    writableMapCreateMap.putDouble("value", eVarValueAt.animatedValue.nodeValue);
                    eVarValueAt.endCallback.invoke(writableMapCreateMap);
                } else if (this.f24405e != null) {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    writableMapCreateMap2.putInt("animationId", eVarValueAt.id);
                    writableMapCreateMap2.putBoolean("finished", false);
                    writableMapCreateMap2.putDouble("value", eVarValueAt.animatedValue.nodeValue);
                    if (writableArrayCreateArray == null) {
                        writableArrayCreateArray = Arguments.createArray();
                    }
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                this.f24402b.removeAt(i10);
                i10--;
            }
            i10++;
        }
        if (writableArrayCreateArray != null) {
            this.f24405e.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
        }
    }

    public void A(int i10) {
        b bVar = this.f24401a.get(i10);
        if (bVar != null && (bVar instanceof w)) {
            ((w) bVar).n(null);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void B(int i10, ReadableMap readableMap) {
        b bVar = this.f24401a.get(i10);
        if (bVar == 0) {
            throw new JSApplicationIllegalArgumentException("updateAnimatedNode: Animated node [" + i10 + "] does not exist");
        }
        if (bVar instanceof d) {
            z(bVar);
            ((d) bVar).a(readableMap);
            this.f24403c.put(i10, bVar);
        }
    }

    public void b(int i10, String str, ReadableMap readableMap) {
        int i11 = readableMap.getInt("animatedValueTag");
        b bVar = this.f24401a.get(i11);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node with tag [" + i11 + "] does not exist");
        }
        if (!(bVar instanceof w)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + i10 + "] connected to event handler (" + str + ") should be of type " + w.class.getName());
        }
        ReadableArray array = readableMap.getArray("nativeEventPath");
        ArrayList arrayList = new ArrayList(array.size());
        for (int i12 = 0; i12 < array.size(); i12++) {
            arrayList.add(array.getString(i12));
        }
        String strQ = q(str);
        this.f24404d.add(new EventAnimationDriver(strQ, i10, arrayList, (w) bVar));
        if (strQ.equals("topScroll")) {
            b(i10, "topScrollEnded", readableMap);
        }
    }

    public void c(int i10, int i11) {
        b bVar = this.f24401a.get(i10);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node with tag [" + i10 + "] does not exist");
        }
        if (!(bVar instanceof q)) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node connected to view [" + i11 + "] should be of type " + q.class.getName());
        }
        ReactApplicationContext reactApplicationContext = this.f24405e;
        if (reactApplicationContext == null) {
            throw new IllegalStateException("connectAnimatedNodeToView: Animated node could not be connected, no ReactApplicationContext: " + i11);
        }
        UIManager uIManagerI = J0.i(reactApplicationContext, i11);
        if (uIManagerI != null) {
            ((q) bVar).i(i11, uIManagerI);
            this.f24403c.put(i10, bVar);
        } else {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException("connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: " + i11));
        }
    }

    public void d(int i10, int i11) {
        b bVar = this.f24401a.get(i10);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (parent) [" + i10 + "] does not exist");
        }
        b bVar2 = this.f24401a.get(i11);
        if (bVar2 != null) {
            bVar.b(bVar2);
            this.f24403c.put(i11, bVar2);
        } else {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (child) [" + i11 + "] does not exist");
        }
    }

    public void e(int i10, ReadableMap readableMap) {
        b pVar;
        if (this.f24401a.get(i10) != null) {
            throw new JSApplicationIllegalArgumentException("createAnimatedNode: Animated node [" + i10 + "] already exists");
        }
        String string = readableMap.getString("type");
        if ("style".equals(string)) {
            pVar = new s(readableMap, this);
        } else if ("value".equals(string)) {
            pVar = new w(readableMap);
        } else if ("color".equals(string)) {
            pVar = new f(readableMap, this, this.f24405e);
        } else if ("props".equals(string)) {
            pVar = new q(readableMap, this);
        } else if ("interpolation".equals(string)) {
            pVar = new k(readableMap);
        } else if ("addition".equals(string)) {
            pVar = new com.facebook.react.animated.a(readableMap, this);
        } else if ("subtraction".equals(string)) {
            pVar = new t(readableMap, this);
        } else if ("division".equals(string)) {
            pVar = new i(readableMap, this);
        } else if ("multiplication".equals(string)) {
            pVar = new m(readableMap, this);
        } else if ("modulus".equals(string)) {
            pVar = new l(readableMap, this);
        } else if ("diffclamp".equals(string)) {
            pVar = new h(readableMap, this);
        } else if ("transform".equals(string)) {
            pVar = new v(readableMap, this);
        } else if ("tracking".equals(string)) {
            pVar = new u(readableMap, this);
        } else {
            if (!"object".equals(string)) {
                throw new JSApplicationIllegalArgumentException("Unsupported node type: " + string);
            }
            pVar = new p(readableMap, this);
        }
        pVar.tag = i10;
        this.f24401a.put(i10, pVar);
        this.f24403c.put(i10, pVar);
    }

    public void f(int i10, int i11) {
        b bVar = this.f24401a.get(i10);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node with tag [" + i10 + "] does not exist");
        }
        if (bVar instanceof q) {
            ((q) bVar).j(i11);
            return;
        }
        throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node connected to view [" + i11 + "] should be of type " + q.class.getName());
    }

    public void g(int i10, int i11) {
        b bVar = this.f24401a.get(i10);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (parent) [" + i10 + "] does not exist");
        }
        b bVar2 = this.f24401a.get(i11);
        if (bVar2 != null) {
            bVar.g(bVar2);
            this.f24403c.put(i11, bVar2);
        } else {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (child) [" + i11 + "] does not exist");
        }
    }

    public void h(int i10) {
        this.f24401a.remove(i10);
        this.f24403c.remove(i10);
    }

    public void i(int i10) {
        b bVar = this.f24401a.get(i10);
        if (bVar != null && (bVar instanceof w)) {
            ((w) bVar).i();
            return;
        }
        throw new JSApplicationIllegalArgumentException("extractAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    public void j(int i10) {
        b bVar = this.f24401a.get(i10);
        if (bVar != null && (bVar instanceof w)) {
            ((w) bVar).j();
            return;
        }
        throw new JSApplicationIllegalArgumentException("flattenAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    public b k(int i10) {
        return this.f24401a.get(i10);
    }

    Set<Integer> l(int i10, String str) {
        int i11;
        List<b> list;
        HashSet hashSet = new HashSet();
        ListIterator<EventAnimationDriver> listIterator = this.f24404d.listIterator();
        while (listIterator.hasNext()) {
            EventAnimationDriver next = listIterator.next();
            if (next != null && str.equals(next.eventName) && i10 == (i11 = next.viewTag)) {
                hashSet.add(Integer.valueOf(i11));
                w wVar = next.valueNode;
                if (wVar != null && (list = wVar.children) != null) {
                    Iterator<b> it = list.iterator();
                    while (it.hasNext()) {
                        hashSet.add(Integer.valueOf(it.next().tag));
                    }
                }
            }
        }
        return hashSet;
    }

    public void m(int i10, Callback callback) {
        b bVar = this.f24401a.get(i10);
        if (bVar == null || !(bVar instanceof w)) {
            throw new JSApplicationIllegalArgumentException("getValue: Animated node with tag [" + i10 + "] does not exist or is not a 'value' node");
        }
        double dL = ((w) bVar).l();
        if (callback != null) {
            callback.invoke(Double.valueOf(dL));
        } else {
            if (this.f24405e == null) {
                return;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("tag", i10);
            writableMapCreateMap.putDouble("value", dL);
            this.f24405e.emitDeviceEvent("onNativeAnimatedModuleGetValue", writableMapCreateMap);
        }
    }

    public boolean o() {
        return this.f24402b.size() > 0 || this.f24403c.size() > 0;
    }

    @Override // com.facebook.react.uimanager.events.g
    public void onEventDispatch(com.facebook.react.uimanager.events.d dVar) {
        if (UiThreadUtil.isOnUiThread()) {
            n(dVar);
        } else {
            UiThreadUtil.runOnUiThread(new a(dVar));
        }
    }

    public void p(int i10) {
        if (i10 == 2) {
            if (this.f24408h) {
                return;
            }
        } else if (this.f24409i) {
            return;
        }
        UIManager uIManagerG = J0.g(this.f24405e, i10);
        if (uIManagerG != null) {
            uIManagerG.getEventDispatcher().b(this);
            if (i10 == 2) {
                this.f24408h = true;
            } else {
                this.f24409i = true;
            }
        }
    }

    public void r(int i10, String str, int i11) {
        String strQ = q(str);
        ListIterator<EventAnimationDriver> listIterator = this.f24404d.listIterator();
        while (listIterator.hasNext()) {
            EventAnimationDriver next = listIterator.next();
            if (strQ.equals(next.eventName) && i10 == next.viewTag && i11 == next.valueNode.tag) {
                listIterator.remove();
                break;
            }
        }
        if (strQ.equals("topScroll")) {
            r(i10, "topScrollEnded", i11);
        }
    }

    public void s(int i10) {
        b bVar = this.f24401a.get(i10);
        if (bVar == null) {
            return;
        }
        if (bVar instanceof q) {
            ((q) bVar).l();
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node connected to view [?] should be of type " + q.class.getName());
    }

    public void t(long j10) {
        UiThreadUtil.assertOnUiThread();
        for (int i10 = 0; i10 < this.f24403c.size(); i10++) {
            this.f24407g.add(this.f24403c.valueAt(i10));
        }
        this.f24403c.clear();
        boolean z10 = false;
        for (int i11 = 0; i11 < this.f24402b.size(); i11++) {
            e eVarValueAt = this.f24402b.valueAt(i11);
            eVarValueAt.b(j10);
            this.f24407g.add(eVarValueAt.animatedValue);
            if (eVarValueAt.hasFinished) {
                z10 = true;
            }
        }
        C(this.f24407g);
        this.f24407g.clear();
        if (z10) {
            WritableArray writableArrayCreateArray = null;
            for (int size = this.f24402b.size() - 1; size >= 0; size--) {
                e eVarValueAt2 = this.f24402b.valueAt(size);
                if (eVarValueAt2.hasFinished) {
                    if (eVarValueAt2.endCallback != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putBoolean("finished", true);
                        writableMapCreateMap.putDouble("value", eVarValueAt2.animatedValue.nodeValue);
                        eVarValueAt2.endCallback.invoke(writableMapCreateMap);
                    } else if (this.f24405e != null) {
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        writableMapCreateMap2.putInt("animationId", eVarValueAt2.id);
                        writableMapCreateMap2.putBoolean("finished", true);
                        writableMapCreateMap2.putDouble("value", eVarValueAt2.animatedValue.nodeValue);
                        if (writableArrayCreateArray == null) {
                            writableArrayCreateArray = Arguments.createArray();
                        }
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                    this.f24402b.removeAt(size);
                }
            }
            if (writableArrayCreateArray != null) {
                this.f24405e.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
            }
        }
    }

    public void u(int i10, double d10) {
        b bVar = this.f24401a.get(i10);
        if (bVar != null && (bVar instanceof w)) {
            ((w) bVar).offset = d10;
            this.f24403c.put(i10, bVar);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
        }
    }

    public void v(int i10, double d10) {
        b bVar = this.f24401a.get(i10);
        if (bVar != null && (bVar instanceof w)) {
            z(bVar);
            ((w) bVar).nodeValue = d10;
            this.f24403c.put(i10, bVar);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
        }
    }

    public void w(int i10, int i11, ReadableMap readableMap, Callback callback) {
        e gVar;
        b bVar = this.f24401a.get(i11);
        if (bVar == null) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i11 + "] does not exist");
        }
        if (!(bVar instanceof w)) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i11 + "] should be of type " + w.class.getName());
        }
        e eVar = this.f24402b.get(i10);
        if (eVar != null) {
            eVar.a(readableMap);
            return;
        }
        String string = readableMap.getString("type");
        if ("frames".equals(string)) {
            gVar = new j(readableMap);
        } else if ("spring".equals(string)) {
            gVar = new r(readableMap);
        } else {
            if (!"decay".equals(string)) {
                throw new JSApplicationIllegalArgumentException("startAnimatingNode: Unsupported animation type [" + i11 + "]: " + string);
            }
            gVar = new g(readableMap);
        }
        gVar.id = i10;
        gVar.endCallback = callback;
        gVar.animatedValue = (w) bVar;
        this.f24402b.put(i10, gVar);
    }

    public void x(int i10, c cVar) {
        b bVar = this.f24401a.get(i10);
        if (bVar != null && (bVar instanceof w)) {
            ((w) bVar).n(cVar);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    public void y(int i10) {
        WritableArray writableArrayCreateArray;
        int i11 = 0;
        while (true) {
            writableArrayCreateArray = null;
            if (i11 >= this.f24402b.size()) {
                break;
            }
            e eVarValueAt = this.f24402b.valueAt(i11);
            if (eVarValueAt.id == i10) {
                if (eVarValueAt.endCallback != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putBoolean("finished", false);
                    writableMapCreateMap.putDouble("value", eVarValueAt.animatedValue.nodeValue);
                    eVarValueAt.endCallback.invoke(writableMapCreateMap);
                } else if (this.f24405e != null) {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    writableMapCreateMap2.putInt("animationId", eVarValueAt.id);
                    writableMapCreateMap2.putBoolean("finished", false);
                    writableMapCreateMap2.putDouble("value", eVarValueAt.animatedValue.nodeValue);
                    writableArrayCreateArray = Arguments.createArray();
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                this.f24402b.removeAt(i11);
                break;
            }
            i11++;
        }
        if (writableArrayCreateArray != null) {
            this.f24405e.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
        }
    }
}
