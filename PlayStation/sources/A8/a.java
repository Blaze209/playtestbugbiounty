package A8;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: InsetDialogOnTouchListener.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Dialog f528q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f529u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f530v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f531w;

    public a(Dialog dialog, Rect rect) {
        this.f528q = dialog;
        this.f529u = rect.left;
        this.f530v = rect.top;
        this.f531w = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f529u + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f530v + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i10 = this.f531w;
            motionEventObtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f528q.onTouchEvent(motionEventObtain);
    }
}
