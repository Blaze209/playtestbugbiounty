package Ub;

import android.view.View;
import com.swmansion.rnscreens.C2101t;
import com.swmansion.rnscreens.C2104w;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: SheetUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/swmansion/rnscreens/t;", "", "b", "(Lcom/swmansion/rnscreens/t;)Z", "d", "c", "Landroid/view/View;", "a", "(Landroid/view/View;)Z", "react-native-screens_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j {
    public static final boolean a(View view) {
        l.g(view, "<this>");
        return view.isLaidOut() || view.getHeight() > 0 || view.getWidth() > 0;
    }

    public static final boolean b(C2101t c2101t) {
        l.g(c2101t, "<this>");
        return c2101t.getStackPresentation() == C2101t.e.FORM_SHEET && c2101t.getSheetDetents().size() == 1 && ((Number) C3181o.g0(c2101t.getSheetDetents())).doubleValue() == -1.0d;
    }

    public static final boolean c(C2101t c2101t) {
        C2104w contentWrapper;
        l.g(c2101t, "<this>");
        if (d(c2101t)) {
            return (a(c2101t) && (contentWrapper = c2101t.getContentWrapper()) != null && a(contentWrapper)) ? false : true;
        }
        return false;
    }

    public static final boolean d(C2101t c2101t) {
        l.g(c2101t, "<this>");
        return c2101t.getStackPresentation() == C2101t.e.FORM_SHEET;
    }
}
