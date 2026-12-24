package com.facebook.react.uimanager;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JSPointerDispatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public class P {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f25134j = {0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<Integer, List<E0.b>> f25135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, float[]> f25136b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ViewGroup f25143i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<Integer> f25138d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25139e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25140f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25141g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f25142h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Integer, List<E0.b>> f25137c = new HashMap();

    public P(ViewGroup viewGroup) {
        this.f25143i = viewGroup;
    }

    private MotionEvent a(View view, MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr = new int[2];
        this.f25143i.getLocationOnScreen(iArr);
        motionEventObtain.setLocation(motionEvent.getRawX() - iArr[0], motionEvent.getRawY() - iArr[1]);
        return motionEventObtain;
    }

    private com.facebook.react.uimanager.events.l.b b(int i10, MotionEvent motionEvent) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        for (int i11 = 0; i11 < motionEvent.getPointerCount(); i11++) {
            float[] fArr = new float[2];
            float[] fArr2 = {motionEvent.getX(i11), motionEvent.getY(i11)};
            List<E0.b> listB = E0.b(fArr2[0], fArr2[1], this.f25143i, fArr);
            int pointerId = motionEvent.getPointerId(i11);
            map.put(Integer.valueOf(pointerId), fArr);
            map2.put(Integer.valueOf(pointerId), listB);
            map3.put(Integer.valueOf(pointerId), fArr2);
            map4.put(Integer.valueOf(pointerId), e(fArr2));
        }
        return new com.facebook.react.uimanager.events.l.b(this.f25140f, i10, this.f25142h, J0.f(this.f25143i), map, map2, map3, map4, this.f25138d);
    }

    private void c(View view, com.facebook.react.uimanager.events.l.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        p009a6.a.b(this.f25139e == -1, "Expected to not have already sent a cancel for this gesture");
        List<E0.b> list = bVar.d().get(Integer.valueOf(bVar.b()));
        if (list.isEmpty() || view == null) {
            return;
        }
        if (m(list, com.facebook.react.uimanager.events.m.b.CANCEL, com.facebook.react.uimanager.events.m.b.CANCEL_CAPTURE)) {
            int iB = list.get(0).b();
            int[] iArrH = h(view);
            ((EventDispatcher) p009a6.a.c(eventDispatcher)).c(com.facebook.react.uimanager.events.l.j("topPointerCancel", iB, n(bVar, iArrH[0], iArrH[1]), motionEvent));
        }
        l();
        this.f25140f = -1;
    }

    private static void d(String str, com.facebook.react.uimanager.events.l.b bVar, MotionEvent motionEvent, List<E0.b> list, EventDispatcher eventDispatcher) {
        Iterator<E0.b> it = list.iterator();
        while (it.hasNext()) {
            eventDispatcher.c(com.facebook.react.uimanager.events.l.j(str, it.next().b(), bVar, motionEvent));
        }
    }

    private float[] e(float[] fArr) {
        ViewGroup viewGroup = this.f25143i;
        int[] iArr = f25134j;
        viewGroup.getLocationOnScreen(iArr);
        return new float[]{fArr[0] + iArr[0], fArr[1] + iArr[1]};
    }

    private static List<E0.b> f(List<E0.b> list, com.facebook.react.uimanager.events.m.b bVar, com.facebook.react.uimanager.events.m.b bVar2, boolean z10) {
        ArrayList arrayList = new ArrayList(list);
        if (z10) {
            return arrayList;
        }
        boolean z11 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            View viewA = list.get(size).a();
            if (!z11 && !com.facebook.react.uimanager.events.m.h(viewA, bVar2) && !com.facebook.react.uimanager.events.m.h(viewA, bVar)) {
                arrayList.remove(size);
            } else if (!z11 && com.facebook.react.uimanager.events.m.h(viewA, bVar2)) {
                z11 = true;
            }
        }
        return arrayList;
    }

    private static List<E0.b> g(List<E0.b> list, List<E0.b> list2) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list2.isEmpty()) {
            return new ArrayList();
        }
        HashSet hashSet = new HashSet(list);
        ArrayList arrayList = new ArrayList();
        for (E0.b bVar : list2) {
            if (hashSet.contains(bVar)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    private int[] h(View view) {
        Rect rect = new Rect(0, 0, 1, 1);
        this.f25143i.offsetDescendantRectToMyCoords(view, rect);
        return new int[]{rect.top, rect.left};
    }

    private short i() {
        return (short) (65535 & this.f25141g);
    }

    private void j(int i10, com.facebook.react.uimanager.events.l.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int iB = bVar.b();
        List<E0.b> arrayList = i10 != -1 ? bVar.d().get(Integer.valueOf(iB)) : new ArrayList<>();
        Map<Integer, List<E0.b>> map = this.f25135a;
        List<E0.b> arrayList2 = (map == null || !map.containsKey(Integer.valueOf(iB))) ? new ArrayList<>() : this.f25135a.get(Integer.valueOf(iB));
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        while (i11 < Math.min(arrayList.size(), arrayList2.size()) && arrayList.get((arrayList.size() - 1) - i11).equals(arrayList2.get((arrayList2.size() - 1) - i11))) {
            View viewA = arrayList.get((arrayList.size() - 1) - i11).a();
            if (!z10 && com.facebook.react.uimanager.events.m.h(viewA, com.facebook.react.uimanager.events.m.b.ENTER_CAPTURE)) {
                z10 = true;
            }
            if (!z11 && com.facebook.react.uimanager.events.m.h(viewA, com.facebook.react.uimanager.events.m.b.LEAVE_CAPTURE)) {
                z11 = true;
            }
            i11++;
        }
        if (i11 < Math.max(arrayList.size(), arrayList2.size())) {
            l();
            if (arrayList2.size() > 0) {
                int iB2 = arrayList2.get(0).b();
                if (m(arrayList2, com.facebook.react.uimanager.events.m.b.OUT, com.facebook.react.uimanager.events.m.b.OUT_CAPTURE)) {
                    eventDispatcher.c(com.facebook.react.uimanager.events.l.j("topPointerOut", iB2, bVar, motionEvent));
                }
                List<E0.b> listF = f(arrayList2.subList(0, arrayList2.size() - i11), com.facebook.react.uimanager.events.m.b.LEAVE, com.facebook.react.uimanager.events.m.b.LEAVE_CAPTURE, z11);
                if (listF.size() > 0) {
                    d("topPointerLeave", bVar, motionEvent, listF, eventDispatcher);
                }
            }
            if (m(arrayList, com.facebook.react.uimanager.events.m.b.OVER, com.facebook.react.uimanager.events.m.b.OVER_CAPTURE)) {
                eventDispatcher.c(com.facebook.react.uimanager.events.l.j("topPointerOver", i10, bVar, motionEvent));
            }
            List<E0.b> listF2 = f(arrayList.subList(0, arrayList.size() - i11), com.facebook.react.uimanager.events.m.b.ENTER, com.facebook.react.uimanager.events.m.b.ENTER_CAPTURE, z10);
            if (listF2.size() > 0) {
                Collections.reverse(listF2);
                d("topPointerEnter", bVar, motionEvent, listF2, eventDispatcher);
            }
        }
        HashMap map2 = new HashMap(bVar.d());
        if (i10 == -1) {
            map2.remove(Integer.valueOf(iB));
        }
        this.f25135a = map2;
    }

    private void l() {
        this.f25141g = (this.f25141g + 1) % Integer.MAX_VALUE;
    }

    private static boolean m(List<E0.b> list, com.facebook.react.uimanager.events.m.b bVar, com.facebook.react.uimanager.events.m.b bVar2) {
        for (E0.b bVar3 : list) {
            if (com.facebook.react.uimanager.events.m.h(bVar3.a(), bVar) || com.facebook.react.uimanager.events.m.h(bVar3.a(), bVar2)) {
                return true;
            }
        }
        return false;
    }

    private com.facebook.react.uimanager.events.l.b n(com.facebook.react.uimanager.events.l.b bVar, float f10, float f11) {
        HashMap map = new HashMap(bVar.h());
        HashMap map2 = new HashMap(bVar.c());
        HashMap map3 = new HashMap(bVar.j());
        float[] fArr = {f10, f11};
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((Map.Entry) it.next()).setValue(fArr);
        }
        float[] fArr2 = {0.0f, 0.0f};
        Iterator it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            ((Map.Entry) it2.next()).setValue(fArr2);
        }
        float[] fArrE = e(fArr);
        Iterator it3 = map3.entrySet().iterator();
        while (it3.hasNext()) {
            ((Map.Entry) it3.next()).setValue(fArrE);
        }
        return new com.facebook.react.uimanager.events.l.b(bVar.i(), bVar.b(), bVar.g(), bVar.k(), map, new HashMap(bVar.d()), map2, map3, new HashSet(bVar.f()));
    }

    private void q(int i10, com.facebook.react.uimanager.events.l.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        List<E0.b> list = bVar.d().get(Integer.valueOf(bVar.b()));
        l();
        if (!this.f25138d.contains(Integer.valueOf(bVar.b()))) {
            if (m(list, com.facebook.react.uimanager.events.m.b.OVER, com.facebook.react.uimanager.events.m.b.OVER_CAPTURE)) {
                eventDispatcher.c(com.facebook.react.uimanager.events.l.j("topPointerOver", i10, bVar, motionEvent));
            }
            List<E0.b> listF = f(list, com.facebook.react.uimanager.events.m.b.ENTER, com.facebook.react.uimanager.events.m.b.ENTER_CAPTURE, false);
            Collections.reverse(listF);
            d("topPointerEnter", bVar, motionEvent, listF, eventDispatcher);
        }
        if (m(list, com.facebook.react.uimanager.events.m.b.CLICK, com.facebook.react.uimanager.events.m.b.CLICK_CAPTURE)) {
            this.f25137c.put(Integer.valueOf(bVar.b()), new ArrayList(list));
        }
        if (m(list, com.facebook.react.uimanager.events.m.b.DOWN, com.facebook.react.uimanager.events.m.b.DOWN_CAPTURE)) {
            eventDispatcher.c(com.facebook.react.uimanager.events.l.j("topPointerDown", i10, bVar, motionEvent));
        }
    }

    private void r(int i10, com.facebook.react.uimanager.events.l.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (m(bVar.d().get(Integer.valueOf(bVar.b())), com.facebook.react.uimanager.events.m.b.MOVE, com.facebook.react.uimanager.events.m.b.MOVE_CAPTURE)) {
            eventDispatcher.c(com.facebook.react.uimanager.events.l.k("topPointerMove", i10, bVar, motionEvent, i()));
        }
    }

    private void s(int i10, com.facebook.react.uimanager.events.l.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int iB = bVar.b();
        List<E0.b> list = bVar.d().get(Integer.valueOf(iB));
        if (m(list, com.facebook.react.uimanager.events.m.b.UP, com.facebook.react.uimanager.events.m.b.UP_CAPTURE)) {
            eventDispatcher.c(com.facebook.react.uimanager.events.l.j("topPointerUp", i10, bVar, motionEvent));
        }
        if (!this.f25138d.contains(Integer.valueOf(iB))) {
            if (m(list, com.facebook.react.uimanager.events.m.b.OUT, com.facebook.react.uimanager.events.m.b.OUT_CAPTURE)) {
                eventDispatcher.c(com.facebook.react.uimanager.events.l.j("topPointerOut", i10, bVar, motionEvent));
            }
            d("topPointerLeave", bVar, motionEvent, f(list, com.facebook.react.uimanager.events.m.b.LEAVE, com.facebook.react.uimanager.events.m.b.LEAVE_CAPTURE, false), eventDispatcher);
        }
        List<E0.b> listRemove = this.f25137c.remove(Integer.valueOf(iB));
        if (listRemove != null && m(list, com.facebook.react.uimanager.events.m.b.CLICK, com.facebook.react.uimanager.events.m.b.CLICK_CAPTURE)) {
            List<E0.b> listG = g(listRemove, list);
            if (!listG.isEmpty()) {
                eventDispatcher.c(com.facebook.react.uimanager.events.l.j("topClick", listG.get(0).b(), bVar, motionEvent));
            }
        }
        if (motionEvent.getActionMasked() == 1) {
            this.f25140f = -1;
        }
        this.f25138d.remove(Integer.valueOf(iB));
    }

    private static boolean t(float[] fArr, float[] fArr2) {
        return Math.abs(fArr2[0] - fArr[0]) > 0.1f || Math.abs(fArr2[1] - fArr[1]) > 0.1f;
    }

    public void k(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z10) {
        int iB;
        View viewA;
        if (this.f25139e != -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (actionMasked == 0) {
            this.f25140f = motionEvent.getPointerId(0);
        } else if (actionMasked == 7) {
            this.f25138d.add(Integer.valueOf(pointerId));
        }
        com.facebook.react.uimanager.events.l.b bVarB = b(pointerId, motionEvent);
        boolean z11 = z10 && motionEvent.getActionMasked() == 10;
        if (z11) {
            Map<Integer, List<E0.b>> map = this.f25135a;
            List<E0.b> list = map != null ? map.get(Integer.valueOf(bVarB.b())) : null;
            if (list == null || list.isEmpty()) {
                return;
            }
            E0.b bVar = list.get(list.size() - 1);
            iB = bVar.b();
            viewA = bVar.a();
            bVarB.d().put(Integer.valueOf(pointerId), new ArrayList());
        } else {
            List<E0.b> list2 = bVarB.d().get(Integer.valueOf(pointerId));
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            E0.b bVar2 = list2.get(0);
            iB = bVar2.b();
            viewA = bVar2.a();
        }
        j(iB, bVarB, motionEvent, eventDispatcher);
        switch (actionMasked) {
            case 0:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                q(iB, bVarB, motionEvent, eventDispatcher);
                break;
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                l();
                s(iB, bVarB, motionEvent, eventDispatcher);
                break;
            case 2:
                r(iB, bVarB, motionEvent, eventDispatcher);
                break;
            case 3:
                c(viewA, bVarB, motionEvent, eventDispatcher);
                j(-1, bVarB, motionEvent, eventDispatcher);
                break;
            case 4:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            default:
                M4.a.J("ReactNative", "Motion Event was ignored. Action=" + actionMasked + " Target=" + iB);
                return;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                float[] fArr = bVarB.c().get(Integer.valueOf(pointerId));
                Map<Integer, float[]> map2 = this.f25136b;
                if (!t(fArr, (map2 == null || !map2.containsKey(Integer.valueOf(pointerId))) ? new float[]{0.0f, 0.0f} : this.f25136b.get(Integer.valueOf(pointerId)))) {
                    return;
                } else {
                    r(iB, bVarB, motionEvent, eventDispatcher);
                }
                break;
            case 9:
                return;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                if (z11) {
                    r(iB, bVarB, motionEvent, eventDispatcher);
                }
                break;
        }
        this.f25136b = new HashMap(bVarB.c());
        this.f25142h = motionEvent.getButtonState();
        this.f25138d.retainAll(this.f25136b.keySet());
    }

    public void o() {
        this.f25139e = -1;
    }

    public void p(View view, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f25139e != -1 || view == null) {
            return;
        }
        MotionEvent motionEventA = a(view, motionEvent);
        motionEventA.setAction(3);
        k(motionEventA, eventDispatcher, false);
        this.f25139e = view.getId();
    }
}
