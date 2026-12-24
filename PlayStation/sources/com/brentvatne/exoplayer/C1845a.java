package com.brentvatne.exoplayer;

import Z0.C1276u;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AspectRatioFrameLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0011\u0018\u0000 \"2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R*\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010!\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/brentvatne/exoplayer/a;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lqc/E;", "a", "()V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "LZ0/u;", "format", "b", "(LZ0/u;)V", "", "value", "q", "F", "getVideoAspectRatio", "()F", "setVideoAspectRatio", "(F)V", "videoAspectRatio", "u", "I", "getResizeMode", "()I", "setResizeMode", "(I)V", "resizeMode", "v", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1845a extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float videoAspectRatio;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int resizeMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1845a(Context context) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
    }

    public final void a() {
        setVideoAspectRatio(0.0f);
    }

    public final void b(C1276u format) {
        kotlin.jvm.internal.l.g(format, "format");
        int i10 = format.f12346w;
        if (i10 == 90 || i10 == 270) {
            int i11 = format.f12343t;
            setVideoAspectRatio(i11 != 0 ? (format.f12344u * format.f12347x) / i11 : 1.0f);
        } else {
            int i12 = format.f12344u;
            setVideoAspectRatio(i12 != 0 ? (format.f12343t * format.f12347x) / i12 : 1.0f);
        }
    }

    public final int getResizeMode() {
        return this.resizeMode;
    }

    public final float getVideoAspectRatio() {
        return this.videoAspectRatio;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float f10;
        float f11;
        float f12;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.videoAspectRatio == 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f13 = measuredWidth;
        float f14 = measuredHeight;
        float f15 = (this.videoAspectRatio / (f13 / f14)) - 1;
        if (Math.abs(f15) <= 0.01f) {
            return;
        }
        int i10 = this.resizeMode;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        int i11 = (int) (this.videoAspectRatio * f14);
                        if (i11 < measuredWidth) {
                            float f16 = i11;
                            float f17 = f13 / f16;
                            measuredWidth = (int) (f16 * f17);
                            f11 = f17 * f14;
                            measuredHeight = (int) f11;
                        } else {
                            measuredWidth = i11;
                        }
                    } else if (f15 > 0.0f) {
                        f10 = this.videoAspectRatio;
                    } else {
                        f12 = this.videoAspectRatio;
                    }
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            }
            f12 = this.videoAspectRatio;
            measuredWidth = (int) (f14 * f12);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
        f10 = this.videoAspectRatio;
        f11 = f13 / f10;
        measuredHeight = (int) f11;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public final void setResizeMode(int i10) {
        if (i10 != this.resizeMode) {
            this.resizeMode = i10;
            requestLayout();
        }
    }

    public final void setVideoAspectRatio(float f10) {
        if (f10 == this.videoAspectRatio) {
            return;
        }
        this.videoAspectRatio = f10;
        requestLayout();
    }
}
