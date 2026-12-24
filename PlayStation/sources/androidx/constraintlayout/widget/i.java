package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: compiled from: Placeholder.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends View {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f15508q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f15509u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f15510v;

    public void a(ConstraintLayout constraintLayout) {
        if (this.f15509u == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f15509u.getLayoutParams();
        bVar2.f15328n0.D0(0);
        o0.e.b bVarY = bVar.f15328n0.y();
        o0.e.b bVar3 = o0.e.b.FIXED;
        if (bVarY != bVar3) {
            bVar.f15328n0.E0(bVar2.f15328n0.P());
        }
        if (bVar.f15328n0.M() != bVar3) {
            bVar.f15328n0.h0(bVar2.f15328n0.v());
        }
        bVar2.f15328n0.D0(8);
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f15508q == -1 && !isInEditMode()) {
            setVisibility(this.f15510v);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f15508q);
        this.f15509u = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.b) viewFindViewById.getLayoutParams()).f15304b0 = true;
            this.f15509u.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f15509u;
    }

    public int getEmptyVisibility() {
        return this.f15510v;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f15508q == i10) {
            return;
        }
        View view = this.f15509u;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f15509u.getLayoutParams()).f15304b0 = false;
            this.f15509u = null;
        }
        this.f15508q = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f15510v = i10;
    }
}
