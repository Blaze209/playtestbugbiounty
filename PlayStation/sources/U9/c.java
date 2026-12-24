package U9;

import android.view.View;
import com.facebook.react.uimanager.D0;
import com.facebook.react.views.view.g;

/* JADX INFO: compiled from: PortalViewGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends g {
    public c(D0 d10) {
        super(d10);
    }

    public void f(c cVar) {
        cVar.removeAllViews();
        View childAt = getChildAt(0);
        while (childAt != null) {
            removeView(childAt);
            cVar.addView(childAt);
            childAt = getChildAt(0);
        }
    }
}
