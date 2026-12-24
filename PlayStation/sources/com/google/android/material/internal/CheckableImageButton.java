package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.widget.C1361p;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;

/* JADX INFO: loaded from: classes2.dex */
public class CheckableImageButton extends C1361p implements Checkable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f27757z = {R.attr.state_checked};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f27758w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f27759x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f27760y;

    class a extends C1371a {
        a() {
        }

        @Override // androidx.core.view.C1371a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, p355x0.v vVar) {
            super.g(view, vVar);
            vVar.i0(CheckableImageButton.this.a());
            vVar.j0(CheckableImageButton.this.isChecked());
        }
    }

    static class b extends I0.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f27762v;

        class a implements Parcelable.ClassLoaderCreator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel) {
            this.f27762v = parcel.readInt() == 1;
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f27762v ? 1 : 0);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            b(parcel);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p067e.a.f31235D);
    }

    public boolean a() {
        return this.f27759x;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f27758w;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (!this.f27758w) {
            return super.onCreateDrawableState(i10);
        }
        int[] iArr = f27757z;
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + iArr.length), iArr);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.a());
        setChecked(bVar.f27762v);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f27762v = this.f27758w;
        return bVar;
    }

    public void setCheckable(boolean z10) {
        if (this.f27759x != z10) {
            this.f27759x = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f27759x || this.f27758w == z10) {
            return;
        }
        this.f27758w = z10;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z10) {
        this.f27760y = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f27760y) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f27758w);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27759x = true;
        this.f27760y = true;
        C1382f0.n0(this, new a());
    }
}
