package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import p243p8.h;

/* JADX INFO: loaded from: classes2.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final Chip f28423Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Chip f28424R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final ClockHandView f28425S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final ClockFaceView f28426T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final MaterialButtonToggleGroup f28427U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final View.OnClickListener f28428V;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.u(TimePickerView.this);
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.v(TimePickerView.this);
            return false;
        }
    }

    class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ GestureDetector f28431q;

        c(GestureDetector gestureDetector) {
            this.f28431q = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f28431q.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface d {
    }

    interface e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static /* synthetic */ e u(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    static /* synthetic */ d v(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    private void x() {
        this.f28423Q.setTag(p243p8.f.f42642O, 12);
        this.f28424R.setTag(p243p8.f.f42642O, 10);
        this.f28423Q.setOnClickListener(this.f28428V);
        this.f28424R.setOnClickListener(this.f28428V);
        this.f28423Q.setAccessibilityClassName("android.view.View");
        this.f28424R.setAccessibilityClassName("android.view.View");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void y() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.f28423Q.setOnTouchListener(cVar);
        this.f28424R.setOnTouchListener(cVar);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.f28424R.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f28428V = new a();
        LayoutInflater.from(context).inflate(h.f42692j, this);
        this.f28426T = (ClockFaceView) findViewById(p243p8.f.f42662i);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(p243p8.f.f42665l);
        this.f28427U = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new MaterialButtonToggleGroup.d() { // from class: com.google.android.material.timepicker.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                this.f28446a.w(materialButtonToggleGroup2, i11, z10);
            }
        });
        this.f28423Q = (Chip) findViewById(p243p8.f.f42668o);
        this.f28424R = (Chip) findViewById(p243p8.f.f42666m);
        this.f28425S = (ClockHandView) findViewById(p243p8.f.f42663j);
        y();
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
    }
}
