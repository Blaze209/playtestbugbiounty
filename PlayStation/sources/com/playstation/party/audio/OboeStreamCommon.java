package com.playstation.party.audio;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p215na.C3028c;
import p230oa.d;
import p230oa.e;

/* JADX INFO: compiled from: OboeStreamCommon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0086 ¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/playstation/party/audio/OboeStreamCommon;", "Loa/e;", "", "nativeHandle", "<init>", "(J)V", "Lqc/E;", "start", "()V", "stop", "", "input", "", "getDeviceId", "(Z)I", "isCallStateBusy", "()Z", "inputDeviceId", "outputDeviceId", "nativeRestart", "(JII)V", "callNativeRestart", "", "deviceJson", "onChangeAudioDevice", "(Ljava/lang/String;)V", "onMicrophoneLost", "J", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OboeStreamCommon implements e {
    private final long nativeHandle;

    public OboeStreamCommon(long j10) {
        this.nativeHandle = j10;
    }

    public final void callNativeRestart(long nativeHandle, int inputDeviceId, int outputDeviceId) {
        nativeRestart(nativeHandle, inputDeviceId, outputDeviceId);
    }

    public final int getDeviceId(boolean input) {
        return input ? d.f41723a.i() : d.f41723a.j();
    }

    public final boolean isCallStateBusy() {
        return d.f41723a.n();
    }

    public final native void nativeRestart(long nativeHandle, int inputDeviceId, int outputDeviceId);

    @Override // p230oa.e
    public void onChangeAudioDevice(String deviceJson) {
        l.g(deviceJson, "deviceJson");
        C3028c.f40820a.a("VoicePort Kt onChangeAudioDevice " + deviceJson);
    }

    public final void start() throws InterruptedException {
        C3028c.f40820a.a("OboeStreamCommon start");
        d.e(d.f41723a, this, false, 2, null);
    }

    public final void stop() {
        C3028c.f40820a.a("OboeStreamCommon stop");
        d.f41723a.x(this);
    }

    @Override // p230oa.e
    public void onMicrophoneLost() {
    }
}
