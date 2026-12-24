package com.facebook.react.views.switchview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.appcompat.widget.SwitchCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ReactSwitch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u0017R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006%"}, d2 = {"Lcom/facebook/react/views/switchview/a;", "Landroidx/appcompat/widget/SwitchCompat;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "checked", "Lqc/E;", "setTrackColor", "(Z)V", "", "color", "Landroid/content/res/ColorStateList;", "r", "(I)Landroid/content/res/ColorStateList;", "setChecked", "setBackgroundColor", "(I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "s", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;)V", "(Ljava/lang/Integer;)V", "setThumbColor", "on", "setOn", "setTrackColorForTrue", "setTrackColorForFalse", "q0", "Z", "allowChange", "r0", "Ljava/lang/Integer;", "trackColorForFalse", "s0", "trackColorForTrue", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a extends SwitchCompat {

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private boolean allowChange;

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    private Integer trackColorForFalse;

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    private Integer trackColorForTrue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        l.g(context, "context");
        this.allowChange = true;
    }

    private final ColorStateList r(int color) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{color});
    }

    public final void s(Drawable drawable, Integer color) {
        l.g(drawable, "drawable");
        if (color == null) {
            drawable.clearColorFilter();
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(color.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        setBackground(new RippleDrawable(r(color), new ColorDrawable(color), null));
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        if (!this.allowChange || isChecked() == checked) {
            super.setChecked(isChecked());
            return;
        }
        this.allowChange = false;
        super.setChecked(checked);
        setTrackColor(checked);
    }

    public final void setOn(boolean on) {
        if (isChecked() != on) {
            super.setChecked(on);
            setTrackColor(on);
        }
        this.allowChange = true;
    }

    public final void setThumbColor(Integer color) {
        Drawable thumbDrawable = super.getThumbDrawable();
        l.f(thumbDrawable, "getThumbDrawable(...)");
        s(thumbDrawable, color);
        if (color == null || !(super.getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateListR = r(color.intValue());
        Drawable background = super.getBackground();
        l.e(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        ((RippleDrawable) background).setColor(colorStateListR);
    }

    public final void setTrackColor(Integer color) {
        Drawable trackDrawable = super.getTrackDrawable();
        l.f(trackDrawable, "getTrackDrawable(...)");
        s(trackDrawable, color);
    }

    public final void setTrackColorForFalse(Integer color) {
        if (l.c(color, this.trackColorForFalse)) {
            return;
        }
        this.trackColorForFalse = color;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.trackColorForFalse);
    }

    public final void setTrackColorForTrue(Integer color) {
        if (l.c(color, this.trackColorForTrue)) {
            return;
        }
        this.trackColorForTrue = color;
        if (isChecked()) {
            setTrackColor(this.trackColorForTrue);
        }
    }

    private final void setTrackColor(boolean checked) {
        Integer num = this.trackColorForTrue;
        if (num == null && this.trackColorForFalse == null) {
            return;
        }
        if (!checked) {
            num = this.trackColorForFalse;
        }
        setTrackColor(num);
    }
}
