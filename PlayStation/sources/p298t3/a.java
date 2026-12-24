package p298t3;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: FocusUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(ViewGroup viewGroup) {
        if (viewGroup.isImportantForAccessibility()) {
            viewGroup.sendAccessibilityEvent(8);
            return;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null || !childAt.isImportantForAccessibility()) {
            return;
        }
        childAt.sendAccessibilityEvent(8);
    }
}
