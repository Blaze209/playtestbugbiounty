package com.playstation.party.audio;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import kotlin.Metadata;
import p215na.C3028c;
import p262qc.o;
import p262qc.p;

/* JADX INFO: compiled from: PartyAudioEffects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/playstation/party/audio/PartyAudioEffects;", "", "<init>", "()V", "", "sessionId", "Lqc/E;", "enable", "(I)V", "release", "Landroid/media/audiofx/NoiseSuppressor;", "noiseSuppressor", "Landroid/media/audiofx/NoiseSuppressor;", "Landroid/media/audiofx/AcousticEchoCanceler;", "acousticEchoCanceler", "Landroid/media/audiofx/AcousticEchoCanceler;", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PartyAudioEffects {
    private AcousticEchoCanceler acousticEchoCanceler;
    private NoiseSuppressor noiseSuppressor;

    public PartyAudioEffects() {
        C3028c.f40820a.a("instance is created");
    }

    public final void enable(int sessionId) {
        Object objB;
        Object objB2;
        C3028c c3028c = C3028c.f40820a;
        c3028c.a("sessionId: " + sessionId);
        if (NoiseSuppressor.isAvailable()) {
            try {
                o.Companion companion = o.INSTANCE;
                NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(sessionId);
                this.noiseSuppressor = noiseSuppressorCreate;
                objB = o.b(Integer.valueOf(noiseSuppressorCreate != null ? noiseSuppressorCreate.setEnabled(true) : -1));
            } catch (Throwable th) {
                o.Companion companion2 = o.INSTANCE;
                objB = o.b(p.a(th));
            }
            Throwable thD = o.d(objB);
            if (thD != null) {
                C3028c c3028c2 = C3028c.f40820a;
                c3028c2.a("Warning enable NoiseSuppressor failed with exception");
                c3028c2.a(String.valueOf(thD.getMessage()));
            } else if (((Number) objB).intValue() != 0) {
                C3028c.f40820a.a("enable NoiseSuppressor failed");
            }
        } else {
            c3028c.a("NoiseSuppressor is not available");
        }
        if (!AcousticEchoCanceler.isAvailable()) {
            C3028c.f40820a.a("AcousticEchoCanceler is not available");
            return;
        }
        try {
            o.Companion companion3 = o.INSTANCE;
            AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(sessionId);
            this.acousticEchoCanceler = acousticEchoCancelerCreate;
            objB2 = o.b(Integer.valueOf(acousticEchoCancelerCreate != null ? acousticEchoCancelerCreate.setEnabled(true) : -1));
        } catch (Throwable th2) {
            o.Companion companion4 = o.INSTANCE;
            objB2 = o.b(p.a(th2));
        }
        Throwable thD2 = o.d(objB2);
        if (thD2 == null) {
            if (((Number) objB2).intValue() != 0) {
                C3028c.f40820a.a("enable AcousticEchoCanceler failed");
            }
        } else {
            C3028c c3028c3 = C3028c.f40820a;
            c3028c3.a("Warning enable AcousticEchoCanceler failed with exception");
            c3028c3.a(String.valueOf(thD2.getMessage()));
        }
    }

    public final void release() {
        AcousticEchoCanceler acousticEchoCanceler = this.acousticEchoCanceler;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
        }
        NoiseSuppressor noiseSuppressor = this.noiseSuppressor;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
        }
    }
}
