package com.playstation.party.audio;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: AudioDevice.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J;\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006&"}, d2 = {"Lcom/playstation/party/audio/AudioDevice;", "", "id", "", "name", "", "input", "", "output", "builtinSpeaker", "<init>", "(ILjava/lang/String;ZZZ)V", "getId", "()I", "setId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getInput", "()Z", "setInput", "(Z)V", "getOutput", "setOutput", "getBuiltinSpeaker", "setBuiltinSpeaker", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AudioDevice {
    private boolean builtinSpeaker;
    private int id;
    private boolean input;
    private String name;
    private boolean output;

    public AudioDevice(int i10, String name, boolean z10, boolean z11, boolean z12) {
        l.g(name, "name");
        this.id = i10;
        this.name = name;
        this.input = z10;
        this.output = z11;
        this.builtinSpeaker = z12;
    }

    public static /* synthetic */ AudioDevice copy$default(AudioDevice audioDevice, int i10, String str, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = audioDevice.id;
        }
        if ((i11 & 2) != 0) {
            str = audioDevice.name;
        }
        String str2 = str;
        if ((i11 & 4) != 0) {
            z10 = audioDevice.input;
        }
        boolean z13 = z10;
        if ((i11 & 8) != 0) {
            z11 = audioDevice.output;
        }
        boolean z14 = z11;
        if ((i11 & 16) != 0) {
            z12 = audioDevice.builtinSpeaker;
        }
        return audioDevice.copy(i10, str2, z13, z14, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getBuiltinSpeaker() {
        return this.builtinSpeaker;
    }

    public final AudioDevice copy(int id2, String name, boolean input, boolean output, boolean builtinSpeaker) {
        l.g(name, "name");
        return new AudioDevice(id2, name, input, output, builtinSpeaker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioDevice)) {
            return false;
        }
        AudioDevice audioDevice = (AudioDevice) other;
        return this.id == audioDevice.id && l.c(this.name, audioDevice.name) && this.input == audioDevice.input && this.output == audioDevice.output && this.builtinSpeaker == audioDevice.builtinSpeaker;
    }

    public final boolean getBuiltinSpeaker() {
        return this.builtinSpeaker;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getInput() {
        return this.input;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getOutput() {
        return this.output;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.input)) * 31) + Boolean.hashCode(this.output)) * 31) + Boolean.hashCode(this.builtinSpeaker);
    }

    public final void setBuiltinSpeaker(boolean z10) {
        this.builtinSpeaker = z10;
    }

    public final void setId(int i10) {
        this.id = i10;
    }

    public final void setInput(boolean z10) {
        this.input = z10;
    }

    public final void setName(String str) {
        l.g(str, "<set-?>");
        this.name = str;
    }

    public final void setOutput(boolean z10) {
        this.output = z10;
    }

    public String toString() {
        return "AudioDevice(id=" + this.id + ", name=" + this.name + ", input=" + this.input + ", output=" + this.output + ", builtinSpeaker=" + this.builtinSpeaker + ")";
    }
}
