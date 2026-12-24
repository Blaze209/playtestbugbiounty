package com.sony.sie.np.android.session.client;

import androidx.annotation.Keep;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class PushTimerTask extends TimerTask {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f30052q = false;

    @Keep
    private void stopTask() {
        this.f30052q = true;
    }

    @Keep
    private native void timerCallback();

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (this.f30052q) {
            return;
        }
        timerCallback();
    }
}
