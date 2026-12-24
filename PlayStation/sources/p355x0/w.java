package p355x0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f48773a;

    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w f48774a;

        a(w wVar) {
            this.f48774a = wVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            v vVarB = this.f48774a.b(i10);
            if (vVarB == null) {
                return null;
            }
            return vVarB.Q0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            List<v> listC = this.f48774a.c(str, i10);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(listC.get(i11).Q0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            v vVarD = this.f48774a.d(i10);
            if (vVarD == null) {
                return null;
            }
            return vVarD.Q0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f48774a.f(i10, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    static class b extends a {
        b(w wVar) {
            super(wVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f48774a.a(i10, v.R0(accessibilityNodeInfo), str, bundle);
        }
    }

    public w() {
        this.f48773a = new b(this);
    }

    public v b(int i10) {
        return null;
    }

    public List<v> c(String str, int i10) {
        return null;
    }

    public v d(int i10) {
        return null;
    }

    public Object e() {
        return this.f48773a;
    }

    public boolean f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public w(Object obj) {
        this.f48773a = obj;
    }

    public void a(int i10, v vVar, String str, Bundle bundle) {
    }
}
