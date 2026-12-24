package com.facebook.react.uimanager;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: MeasureSpecAssertions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/Y;", "", "<init>", "()V", "", "widthMeasureSpec", "heightMeasureSpec", "Lqc/E;", "a", "(II)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y f25285a = new Y();

    private Y() {
    }

    public static final void a(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode == 0 || mode2 == 0) {
            throw new IllegalStateException("A catalyst view must have an explicit width and height given to it. This should normally happen as part of the standard catalyst UI framework.");
        }
    }
}
