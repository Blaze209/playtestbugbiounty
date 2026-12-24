package com.swmansion.reanimated.keyboard;

import androidx.core.view.C1411u0;
import androidx.core.view.H0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class KeyboardAnimationCallback extends C1411u0.b {
    private static final int CONTENT_TYPE_MASK = H0.m.b();
    private final boolean mIsNavigationBarTranslucent;
    private final Keyboard mKeyboard;
    private final NotifyAboutKeyboardChangeFunction mNotifyAboutKeyboardChange;

    public KeyboardAnimationCallback(Keyboard keyboard, NotifyAboutKeyboardChangeFunction notifyAboutKeyboardChangeFunction, boolean z10) {
        super(1);
        this.mNotifyAboutKeyboardChange = notifyAboutKeyboardChangeFunction;
        this.mIsNavigationBarTranslucent = z10;
        this.mKeyboard = keyboard;
    }

    private static boolean isKeyboardAnimation(C1411u0 c1411u0) {
        return (c1411u0.c() & CONTENT_TYPE_MASK) != 0;
    }

    @Override // androidx.core.view.C1411u0.b
    public void onEnd(C1411u0 c1411u0) {
        if (isKeyboardAnimation(c1411u0)) {
            this.mKeyboard.onAnimationEnd();
            this.mNotifyAboutKeyboardChange.call();
        }
    }

    @Override // androidx.core.view.C1411u0.b
    public H0 onProgress(H0 h10, List<C1411u0> list) {
        Iterator<C1411u0> it = list.iterator();
        while (it.hasNext()) {
            if (isKeyboardAnimation(it.next())) {
                this.mKeyboard.updateHeight(h10, this.mIsNavigationBarTranslucent);
                this.mNotifyAboutKeyboardChange.call();
                break;
            }
        }
        return h10;
    }

    @Override // androidx.core.view.C1411u0.b
    public C1411u0.a onStart(C1411u0 c1411u0, C1411u0.a aVar) {
        if (!isKeyboardAnimation(c1411u0)) {
            return aVar;
        }
        this.mKeyboard.onAnimationStart();
        this.mNotifyAboutKeyboardChange.call();
        return super.onStart(c1411u0, aVar);
    }
}
