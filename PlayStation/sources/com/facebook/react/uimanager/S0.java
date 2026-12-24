package com.facebook.react.uimanager;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: ViewGroupDrawingOrderHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class S0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f25248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25249b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f25250c;

    /* JADX INFO: compiled from: ViewGroupDrawingOrderHelper.java */
    class a implements Comparator<View> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            Integer viewZIndex = ViewGroupManager.getViewZIndex(view);
            Integer num = 0;
            if (viewZIndex == null) {
                viewZIndex = num;
            }
            Integer viewZIndex2 = ViewGroupManager.getViewZIndex(view2);
            return viewZIndex.intValue() - (viewZIndex2 != null ? viewZIndex2 : 0).intValue();
        }
    }

    public S0(ViewGroup viewGroup) {
        this.f25248a = viewGroup;
    }

    public int a(int i10, int i11) {
        int[] iArr = this.f25250c;
        if (iArr != null && (i11 >= iArr.length || iArr[i11] >= i10)) {
            M4.a.L("ReactNative", "getChildDrawingOrder index out of bounds! Please check any custom view manipulations you may have done. childCount = %d, index = %d", Integer.valueOf(i10), Integer.valueOf(i11));
            e();
        }
        if (this.f25250c == null) {
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < i10; i12++) {
                arrayList.add(this.f25248a.getChildAt(i12));
            }
            Collections.sort(arrayList, new a());
            this.f25250c = new int[i10];
            for (int i13 = 0; i13 < i10; i13++) {
                this.f25250c[i13] = this.f25248a.indexOfChild((View) arrayList.get(i13));
            }
        }
        return this.f25250c[i11];
    }

    public void b(View view) {
        if (ViewGroupManager.getViewZIndex(view) != null) {
            this.f25249b++;
        }
        this.f25250c = null;
    }

    public void c(View view) {
        if (ViewGroupManager.getViewZIndex(view) != null) {
            this.f25249b--;
        }
        this.f25250c = null;
    }

    public boolean d() {
        return this.f25249b > 0;
    }

    public void e() {
        this.f25249b = 0;
        for (int i10 = 0; i10 < this.f25248a.getChildCount(); i10++) {
            if (ViewGroupManager.getViewZIndex(this.f25248a.getChildAt(i10)) != null) {
                this.f25249b++;
            }
        }
        this.f25250c = null;
    }
}
