package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.C1934n;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.react.uimanager.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NativeViewHierarchyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1942a0 {
    private static final String TAG = "a0";
    private final boolean DEBUG_MODE;
    private final RectF mBoundingBox;
    private final E6.a mJSResponderHandler;
    private volatile boolean mLayoutAnimationEnabled;
    private final J6.e mLayoutAnimator;
    private HashMap<Integer, Set<Integer>> mPendingDeletionsForTag;
    private final SparseBooleanArray mRootTags;
    private final RootViewManager mRootViewManager;
    private final SparseArray<ViewManager> mTagsToViewManagers;
    private final SparseArray<View> mTagsToViews;
    private final Y0 mViewManagers;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.a0$a */
    /* JADX INFO: compiled from: NativeViewHierarchyManager.java */
    class a implements J6.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroupManager f25296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f25297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f25298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Set f25299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f25300e;

        a(ViewGroupManager viewGroupManager, ViewGroup viewGroup, View view, Set set, int i10) {
            this.f25296a = viewGroupManager;
            this.f25297b = viewGroup;
            this.f25298c = view;
            this.f25299d = set;
            this.f25300e = i10;
        }

        @Override // J6.f
        public void a() {
            UiThreadUtil.assertOnUiThread();
            this.f25296a.removeView(this.f25297b, this.f25298c);
            C1942a0.this.dropView(this.f25298c);
            this.f25299d.remove(Integer.valueOf(this.f25298c.getId()));
            if (this.f25299d.isEmpty()) {
                C1942a0.this.mPendingDeletionsForTag.remove(Integer.valueOf(this.f25300e));
            }
        }
    }

    public C1942a0(Y0 y10) {
        this(y10, new RootViewManager());
    }

    private boolean arrayContains(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void computeBoundingBox(View view, int[] iArr) {
        this.mBoundingBox.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        mapRectFromViewToWindowCoords(view, this.mBoundingBox);
        iArr[0] = Math.round(this.mBoundingBox.left);
        iArr[1] = Math.round(this.mBoundingBox.top);
        RectF rectF = this.mBoundingBox;
        iArr[2] = Math.round(rectF.right - rectF.left);
        RectF rectF2 = this.mBoundingBox;
        iArr[3] = Math.round(rectF2.bottom - rectF2.top);
    }

    private static String constructManageChildrenErrorMessage(ViewGroup viewGroup, ViewGroupManager viewGroupManager, int[] iArr, R0[] r0Arr, int[] iArr2) {
        StringBuilder sb2 = new StringBuilder();
        if (viewGroup != null) {
            sb2.append("View tag:" + viewGroup.getId() + " View Type:" + viewGroup.getClass().toString() + "\n");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("  children(");
            sb3.append(viewGroupManager.getChildCount(viewGroup));
            sb3.append("): [\n");
            sb2.append(sb3.toString());
            for (int i10 = 0; viewGroupManager.getChildAt(viewGroup, i10) != null; i10 += 16) {
                int i11 = 0;
                while (true) {
                    int i12 = i10 + i11;
                    if (viewGroupManager.getChildAt(viewGroup, i12) == null || i11 >= 16) {
                        break;
                    }
                    sb2.append(viewGroupManager.getChildAt(viewGroup, i12).getId() + ",");
                    i11++;
                }
                sb2.append("\n");
            }
            sb2.append(" ],\n");
        }
        if (iArr != null) {
            sb2.append("  indicesToRemove(" + iArr.length + "): [\n");
            for (int i13 = 0; i13 < iArr.length; i13 += 16) {
                int i14 = 0;
                while (true) {
                    int i15 = i13 + i14;
                    if (i15 >= iArr.length || i14 >= 16) {
                        break;
                    }
                    sb2.append(iArr[i15] + ",");
                    i14++;
                }
                sb2.append("\n");
            }
            sb2.append(" ],\n");
        }
        if (r0Arr != null) {
            sb2.append("  viewsToAdd(" + r0Arr.length + "): [\n");
            for (int i16 = 0; i16 < r0Arr.length; i16 += 16) {
                int i17 = 0;
                while (true) {
                    int i18 = i16 + i17;
                    if (i18 >= r0Arr.length || i17 >= 16) {
                        break;
                    }
                    sb2.append("[" + r0Arr[i18].f25245b + "," + r0Arr[i18].f25244a + "],");
                    i17++;
                }
                sb2.append("\n");
            }
            sb2.append(" ],\n");
        }
        if (iArr2 != null) {
            sb2.append("  tagsToDelete(" + iArr2.length + "): [\n");
            for (int i19 = 0; i19 < iArr2.length; i19 += 16) {
                int i20 = 0;
                while (true) {
                    int i21 = i19 + i20;
                    if (i21 >= iArr2.length || i20 >= 16) {
                        break;
                    }
                    sb2.append(iArr2[i21] + ",");
                    i20++;
                }
                sb2.append("\n");
            }
            sb2.append(" ]\n");
        }
        return sb2.toString();
    }

    private static String constructSetChildrenErrorMessage(ViewGroup viewGroup, ViewGroupManager viewGroupManager, ReadableArray readableArray) {
        R0[] r0Arr = new R0[readableArray.size()];
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            r0Arr[i10] = new R0(readableArray.getInt(i10), i10);
        }
        return constructManageChildrenErrorMessage(viewGroup, viewGroupManager, null, r0Arr, null);
    }

    private Set<Integer> getPendingDeletionsForTag(int i10) {
        if (this.mPendingDeletionsForTag == null) {
            this.mPendingDeletionsForTag = new HashMap<>();
        }
        if (!this.mPendingDeletionsForTag.containsKey(Integer.valueOf(i10))) {
            this.mPendingDeletionsForTag.put(Integer.valueOf(i10), new HashSet());
        }
        return this.mPendingDeletionsForTag.get(Integer.valueOf(i10));
    }

    private D0 getReactContextForView(int i10) {
        View view = this.mTagsToViews.get(i10);
        if (view != null) {
            return (D0) view.getContext();
        }
        throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i10);
    }

    private void mapRectFromViewToWindowCoords(View view, RectF rectF) {
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF);
        }
        rectF.offset(view.getLeft(), view.getTop());
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            rectF.offset(-view2.getScrollX(), -view2.getScrollY());
            Matrix matrix2 = view2.getMatrix();
            if (!matrix2.isIdentity()) {
                matrix2.mapRect(rectF);
            }
            rectF.offset(view2.getLeft(), view2.getTop());
            parent = view2.getParent();
        }
    }

    public synchronized void addRootView(int i10, View view) {
        addRootViewGroup(i10, view);
    }

    protected final synchronized void addRootViewGroup(int i10, View view) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.d(TAG, "addRootViewGroup[%d]: %s", Integer.valueOf(i10), view != null ? view.toString() : "<null>");
            }
            if (view.getId() != -1) {
                M4.a.m(TAG, "Trying to add a root view with an explicit id (" + view.getId() + ") already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView.");
            }
            this.mTagsToViews.put(i10, view);
            this.mTagsToViewManagers.put(i10, this.mRootViewManager);
            this.mRootTags.put(i10, true);
            view.setId(i10);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clearJSResponder() {
        this.mJSResponderHandler.b();
    }

    synchronized void clearLayoutAnimation() {
        this.mLayoutAnimator.reset();
    }

    synchronized void configureLayoutAnimation(ReadableMap readableMap, Callback callback) {
        this.mLayoutAnimator.initializeFromConfig(readableMap, callback);
    }

    public synchronized void createView(D0 d10, int i10, String str, C1979t0 c1979t0) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.e(TAG, "createView[%d]: %s %s", Integer.valueOf(i10), str, c1979t0 != null ? c1979t0.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            X6.b.a(0L, "NativeViewHierarchyManager_createView").a("tag", i10).b("className", str).c();
            try {
                ViewManager viewManagerC = this.mViewManagers.c(str);
                this.mTagsToViews.put(i10, viewManagerC.createView(i10, d10, c1979t0, null, this.mJSResponderHandler));
                this.mTagsToViewManagers.put(i10, viewManagerC);
                X6.a.i(0L);
            } catch (Throwable th) {
                X6.a.i(0L);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Deprecated
    public synchronized void dispatchCommand(int i10, int i11, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.e(TAG, "dispatchCommand[%d]: %d %s", Integer.valueOf(i10), Integer.valueOf(i11), readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i10);
            if (view == null) {
                throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i10 + "] and command " + i11);
            }
            resolveViewManager(i10).receiveCommand(view, i11, readableArray);
        } catch (Throwable th) {
            throw th;
        }
    }

    protected synchronized void dropView(View view) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.c(TAG, "dropView[%d]", Integer.valueOf(view != null ? view.getId() : -1));
            }
            UiThreadUtil.assertOnUiThread();
            if (view == null) {
                return;
            }
            if (this.mTagsToViewManagers.get(view.getId()) == null) {
                return;
            }
            if (!this.mRootTags.get(view.getId())) {
                resolveViewManager(view.getId()).onDropViewInstance(view);
            }
            ViewManager viewManager = this.mTagsToViewManagers.get(view.getId());
            if ((view instanceof ViewGroup) && (viewManager instanceof ViewGroupManager)) {
                ViewGroup viewGroup = (ViewGroup) view;
                ViewGroupManager viewGroupManager = (ViewGroupManager) viewManager;
                for (int childCount = viewGroupManager.getChildCount(viewGroup) - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroupManager.getChildAt(viewGroup, childCount);
                    if (childAt == null) {
                        M4.a.m(TAG, "Unable to drop null child view");
                    } else if (this.mTagsToViews.get(childAt.getId()) != null) {
                        dropView(childAt);
                    }
                }
                viewGroupManager.removeAllViews(viewGroup);
            }
            this.mTagsToViews.remove(view.getId());
            this.mTagsToViewManagers.remove(view.getId());
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int findTargetTagForTouch(int i10, float f10, float f11) {
        View view;
        try {
            if (this.DEBUG_MODE) {
                M4.a.e(TAG, "findTargetTagForTouch[%d]: %f %f", Integer.valueOf(i10), Float.valueOf(f10), Float.valueOf(f11));
            }
            UiThreadUtil.assertOnUiThread();
            view = this.mTagsToViews.get(i10);
            if (view == null) {
                throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return E0.d(f10, f11, (ViewGroup) view);
    }

    public synchronized long getInstanceHandle(int i10) {
        Long l10;
        View view = this.mTagsToViews.get(i10);
        if (view == null) {
            throw new O("Unable to find view for tag: " + i10);
        }
        l10 = (Long) view.getTag(C1934n.f24948F);
        if (l10 == null) {
            throw new O("Unable to find instanceHandle for tag: " + i10);
        }
        return l10.longValue();
    }

    public synchronized int getRootViewNum() {
        return this.mRootTags.size();
    }

    public synchronized void manageChildren(int i10, int[] iArr, R0[] r0Arr, int[] iArr2) {
        int[] iArr3 = iArr;
        synchronized (this) {
            try {
                if (this.DEBUG_MODE) {
                    M4.a.f(TAG, "createView[%d]: %s %s %s", Integer.valueOf(i10), iArr3 != null ? iArr.toString() : "<null>", r0Arr != null ? r0Arr.toString() : "<null>", iArr2 != null ? iArr2.toString() : "<null>");
                }
                UiThreadUtil.assertOnUiThread();
                Set<Integer> pendingDeletionsForTag = getPendingDeletionsForTag(i10);
                ViewGroup viewGroup = (ViewGroup) this.mTagsToViews.get(i10);
                ViewGroupManager viewGroupManager = (ViewGroupManager) resolveViewManager(i10);
                if (viewGroup == null) {
                    throw new O("Trying to manageChildren view with tag " + i10 + " which doesn't exist\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr3, r0Arr, iArr2));
                }
                int childCount = viewGroupManager.getChildCount(viewGroup);
                if (iArr3 != null) {
                    int length = iArr3.length - 1;
                    while (length >= 0) {
                        int i11 = iArr3[length];
                        if (i11 < 0) {
                            throw new O("Trying to remove a negative view index:" + i11 + " view tag: " + i10 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr3, r0Arr, iArr2));
                        }
                        if (viewGroupManager.getChildAt(viewGroup, i11) == null) {
                            if (this.mRootTags.get(i10) && viewGroupManager.getChildCount(viewGroup) == 0) {
                                return;
                            }
                            throw new O("Trying to remove a view index above child count " + i11 + " view tag: " + i10 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr3, r0Arr, iArr2));
                        }
                        if (i11 >= childCount) {
                            throw new O("Trying to remove an out of order view index:" + i11 + " view tag: " + i10 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr3, r0Arr, iArr2));
                        }
                        View childAt = viewGroupManager.getChildAt(viewGroup, i11);
                        if (!this.mLayoutAnimationEnabled || !this.mLayoutAnimator.shouldAnimateLayout(childAt) || !arrayContains(iArr2, childAt.getId())) {
                            viewGroupManager.removeViewAt(viewGroup, i11);
                        }
                        length--;
                        childCount = i11;
                    }
                }
                if (iArr2 != null) {
                    int i12 = 0;
                    while (i12 < iArr2.length) {
                        int i13 = iArr2[i12];
                        View view = this.mTagsToViews.get(i13);
                        if (view == null) {
                            throw new O("Trying to destroy unknown view tag: " + i13 + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr, r0Arr, iArr2));
                        }
                        if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(view)) {
                            pendingDeletionsForTag.add(Integer.valueOf(i13));
                            this.mLayoutAnimator.deleteView(view, new a(viewGroupManager, viewGroup, view, pendingDeletionsForTag, i10));
                        } else {
                            dropView(view);
                        }
                        i12++;
                        iArr3 = iArr;
                    }
                }
                int[] iArr4 = iArr3;
                if (r0Arr != null) {
                    for (R0 r10 : r0Arr) {
                        View view2 = this.mTagsToViews.get(r10.f25244a);
                        if (view2 == null) {
                            throw new O("Trying to add unknown view tag: " + r10.f25244a + "\n detail: " + constructManageChildrenErrorMessage(viewGroup, viewGroupManager, iArr4, r0Arr, iArr2));
                        }
                        int i14 = r10.f25245b;
                        if (!pendingDeletionsForTag.isEmpty()) {
                            i14 = 0;
                            int i15 = 0;
                            while (i14 < viewGroup.getChildCount() && i15 != r10.f25245b) {
                                if (!pendingDeletionsForTag.contains(Integer.valueOf(viewGroup.getChildAt(i14).getId()))) {
                                    i15++;
                                }
                                i14++;
                            }
                        }
                        viewGroupManager.addView(viewGroup, view2, i14);
                    }
                }
                if (pendingDeletionsForTag.isEmpty()) {
                    this.mPendingDeletionsForTag.remove(Integer.valueOf(i10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void measure(int i10, int[] iArr) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.c(TAG, "measure[%d]", Integer.valueOf(i10));
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i10);
            if (view == null) {
                throw new C1946c0("No native view for " + i10 + " currently exists");
            }
            View view2 = (View) C1991z0.a(view);
            if (view2 == null) {
                throw new C1946c0("Native view " + i10 + " is no longer on screen");
            }
            computeBoundingBox(view2, iArr);
            int i11 = iArr[0];
            int i12 = iArr[1];
            computeBoundingBox(view, iArr);
            iArr[0] = iArr[0] - i11;
            iArr[1] = iArr[1] - i12;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void measureInWindow(int i10, int[] iArr) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.c(TAG, "measureInWindow[%d]", Integer.valueOf(i10));
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i10);
            if (view == null) {
                throw new C1946c0("No native view for " + i10 + " currently exists");
            }
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            iArr[0] = iArr[0] - rect.left;
            iArr[1] = iArr[1] - rect.top;
            iArr[2] = view.getWidth();
            iArr[3] = view.getHeight();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void removeRootView(int i10) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.c(TAG, "removeRootView[%d]", Integer.valueOf(i10));
            }
            UiThreadUtil.assertOnUiThread();
            if (!this.mRootTags.get(i10)) {
                SoftAssertions.assertUnreachable("View with tag " + i10 + " is not registered as a root view");
            }
            View view = this.mTagsToViews.get(i10);
            dropView(view);
            this.mRootTags.delete(i10);
            if (view != null) {
                view.setId(-1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized View resolveView(int i10) {
        View view;
        view = this.mTagsToViews.get(i10);
        if (view == null) {
            throw new O("Trying to resolve view with tag " + i10 + " which doesn't exist");
        }
        return view;
    }

    public final synchronized ViewManager resolveViewManager(int i10) {
        ViewManager viewManager;
        viewManager = this.mTagsToViewManagers.get(i10);
        if (viewManager == null) {
            throw new O("ViewManager for tag " + i10 + " could not be found.\n");
        }
        return viewManager;
    }

    public synchronized void sendAccessibilityEvent(int i10, int i11) {
        View view = this.mTagsToViews.get(i10);
        if (view == null) {
            throw new RetryableMountingLayerException("Could not find view with tag " + i10);
        }
        view.sendAccessibilityEvent(i11);
    }

    public synchronized void setChildren(int i10, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.d(TAG, "setChildren[%d]: %s", Integer.valueOf(i10), readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            ViewGroup viewGroup = (ViewGroup) this.mTagsToViews.get(i10);
            ViewGroupManager viewGroupManager = (ViewGroupManager) resolveViewManager(i10);
            for (int i11 = 0; i11 < readableArray.size(); i11++) {
                View view = this.mTagsToViews.get(readableArray.getInt(i11));
                if (view == null) {
                    throw new O("Trying to add unknown view tag: " + readableArray.getInt(i11) + "\n detail: " + constructSetChildrenErrorMessage(viewGroup, viewGroupManager, readableArray));
                }
                viewGroupManager.addView(viewGroup, view, i11);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void setJSResponder(int i10, int i11, boolean z10) {
        try {
            if (!z10) {
                this.mJSResponderHandler.d(i11, null);
                return;
            }
            View view = this.mTagsToViews.get(i10);
            if (i11 != i10 && (view instanceof ViewParent)) {
                this.mJSResponderHandler.d(i11, (ViewParent) view);
                return;
            }
            if (this.mRootTags.get(i10)) {
                SoftAssertions.assertUnreachable("Cannot block native responder on " + i10 + " that is a root view");
            }
            this.mJSResponderHandler.d(i11, view.getParent());
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setLayoutAnimationEnabled(boolean z10) {
        this.mLayoutAnimationEnabled = z10;
    }

    public synchronized void updateInstanceHandle(int i10, long j10) {
        UiThreadUtil.assertOnUiThread();
        try {
            updateInstanceHandle(resolveView(i10), j10);
        } catch (O e10) {
            M4.a.n(TAG, "Unable to update properties for view tag " + i10, e10);
        }
    }

    @Deprecated
    public void updateLayout(int i10, int i11, int i12, int i13, int i14) {
        updateLayout(i10, i10, i11, i12, i13, i14, com.facebook.yoga.h.INHERIT);
    }

    public synchronized void updateProperties(int i10, C1979t0 c1979t0) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.d(TAG, "updateProperties[%d]: %s", Integer.valueOf(i10), c1979t0.toString());
            }
            UiThreadUtil.assertOnUiThread();
            try {
                ViewManager viewManagerResolveViewManager = resolveViewManager(i10);
                View viewResolveView = resolveView(i10);
                if (c1979t0 != null) {
                    viewManagerResolveViewManager.updateProperties(viewResolveView, c1979t0);
                }
            } catch (O e10) {
                M4.a.n(TAG, "Unable to update properties for view tag " + i10, e10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updateViewExtraData(int i10, Object obj) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.d(TAG, "updateViewExtraData[%d]: %s", Integer.valueOf(i10), obj.toString());
            }
            UiThreadUtil.assertOnUiThread();
            resolveViewManager(i10).updateExtraData(resolveView(i10), obj);
        } catch (Throwable th) {
            throw th;
        }
    }

    public C1942a0(Y0 y10, RootViewManager rootViewManager) {
        p090f6.a aVar = p090f6.a.f32560a;
        this.DEBUG_MODE = false;
        this.mJSResponderHandler = new E6.a();
        this.mLayoutAnimator = new J6.e();
        this.mBoundingBox = new RectF();
        this.mViewManagers = y10;
        this.mTagsToViews = new SparseArray<>();
        this.mTagsToViewManagers = new SparseArray<>();
        this.mRootTags = new SparseBooleanArray();
        this.mRootViewManager = rootViewManager;
    }

    public synchronized void updateLayout(int i10, int i11, int i12, int i13, int i14, int i15, com.facebook.yoga.h hVar) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.h(TAG, "updateLayout[%d]->[%d]: %d %d %d %d", Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15));
            }
            UiThreadUtil.assertOnUiThread();
            X6.b.a(0L, "NativeViewHierarchyManager_updateLayout").a("parentTag", i10).a("tag", i11).c();
            try {
                View viewResolveView = resolveView(i11);
                viewResolveView.setLayoutDirection(S.a(hVar));
                viewResolveView.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
                ViewParent parent = viewResolveView.getParent();
                if (parent instanceof InterfaceC1989y0) {
                    parent.requestLayout();
                }
                if (this.mRootTags.get(i10)) {
                    updateLayout(viewResolveView, i12, i13, i14, i15);
                } else {
                    NativeModule nativeModule = (ViewManager) this.mTagsToViewManagers.get(i10);
                    if (!(nativeModule instanceof N)) {
                        throw new O("Trying to use view with tag " + i10 + " as a parent, but its Manager doesn't implement IViewManagerWithChildren");
                    }
                    N n10 = (N) nativeModule;
                    if (n10 != null && !n10.needsCustomLayoutForChildren()) {
                        updateLayout(viewResolveView, i12, i13, i14, i15);
                    }
                }
                X6.a.i(0L);
            } catch (Throwable th) {
                X6.a.i(0L);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void updateInstanceHandle(View view, long j10) {
        UiThreadUtil.assertOnUiThread();
        view.setTag(C1934n.f24948F, Long.valueOf(j10));
    }

    public synchronized void dispatchCommand(int i10, String str, ReadableArray readableArray) {
        try {
            if (this.DEBUG_MODE) {
                M4.a.e(TAG, "dispatchCommand[%d]: %s %s", Integer.valueOf(i10), str, readableArray != null ? readableArray.toString() : "<null>");
            }
            UiThreadUtil.assertOnUiThread();
            View view = this.mTagsToViews.get(i10);
            if (view != null) {
                resolveViewManager(i10).receiveCommand(view, str, readableArray);
            } else {
                throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i10 + "] and command " + str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void updateLayout(View view, int i10, int i11, int i12, int i13) {
        if (this.mLayoutAnimationEnabled && this.mLayoutAnimator.shouldAnimateLayout(view)) {
            this.mLayoutAnimator.applyLayoutUpdate(view, i10, i11, i12, i13);
        } else {
            view.layout(i10, i11, i12 + i10, i13 + i11);
        }
    }
}
