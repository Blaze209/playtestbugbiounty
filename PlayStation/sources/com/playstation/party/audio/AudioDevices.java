package com.playstation.party.audio;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: AudioDevice.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/playstation/party/audio/AudioDevices;", "", "devices", "", "Lcom/playstation/party/audio/AudioDevice;", "<init>", "(Ljava/util/List;)V", "getDevices", "()Ljava/util/List;", "setDevices", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AudioDevices {
    private List<AudioDevice> devices;

    public AudioDevices(List<AudioDevice> devices) {
        l.g(devices, "devices");
        this.devices = devices;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AudioDevices copy$default(AudioDevices audioDevices, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = audioDevices.devices;
        }
        return audioDevices.copy(list);
    }

    public final List<AudioDevice> component1() {
        return this.devices;
    }

    public final AudioDevices copy(List<AudioDevice> devices) {
        l.g(devices, "devices");
        return new AudioDevices(devices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AudioDevices) && l.c(this.devices, ((AudioDevices) other).devices);
    }

    public final List<AudioDevice> getDevices() {
        return this.devices;
    }

    public int hashCode() {
        return this.devices.hashCode();
    }

    public final void setDevices(List<AudioDevice> list) {
        l.g(list, "<set-?>");
        this.devices = list;
    }

    public String toString() {
        return "AudioDevices(devices=" + this.devices + ")";
    }
}
