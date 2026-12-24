package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.Date;
import java.util.Map;

/* JADX INFO: compiled from: DeviceWithState.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001Bu\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0010¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/bugsnag/android/DeviceWithState;", "Lcom/bugsnag/android/Device;", "Lcom/bugsnag/android/DeviceBuildInfo;", "buildInfo", "", "jailbroken", "", "id", "locale", "", "totalMemory", "", "", "runtimeVersions", "freeDisk", "freeMemory", "orientation", "Ljava/util/Date;", "time", "<init>", "(Lcom/bugsnag/android/DeviceBuildInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Date;)V", "Lcom/bugsnag/android/JsonStream;", "writer", "Lqc/E;", "serializeFields$bugsnag_android_core_release", "(Lcom/bugsnag/android/JsonStream;)V", "serializeFields", "Ljava/lang/Long;", "getFreeDisk", "()Ljava/lang/Long;", "setFreeDisk", "(Ljava/lang/Long;)V", "getFreeMemory", "setFreeMemory", "Ljava/lang/String;", "getOrientation", "()Ljava/lang/String;", "setOrientation", "(Ljava/lang/String;)V", "Ljava/util/Date;", "getTime", "()Ljava/util/Date;", "setTime", "(Ljava/util/Date;)V", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class DeviceWithState extends Device {
    private Long freeDisk;
    private Long freeMemory;
    private String orientation;
    private Date time;

    public DeviceWithState(DeviceBuildInfo deviceBuildInfo, Boolean bool, String str, String str2, Long l10, Map<String, Object> map, Long l11, Long l12, String str3, Date date) {
        super(deviceBuildInfo, deviceBuildInfo.getCpuAbis(), bool, str, str2, l10, map);
        this.freeDisk = l11;
        this.freeMemory = l12;
        this.orientation = str3;
        this.time = date;
    }

    public final Long getFreeDisk() {
        return this.freeDisk;
    }

    public final Long getFreeMemory() {
        return this.freeMemory;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final Date getTime() {
        return this.time;
    }

    @Override // com.bugsnag.android.Device
    public void serializeFields$bugsnag_android_core_release(JsonStream writer) throws Throwable {
        super.serializeFields$bugsnag_android_core_release(writer);
        writer.name("freeDisk").value((Number) this.freeDisk);
        writer.name("freeMemory").value((Number) this.freeMemory);
        writer.name("orientation").value(this.orientation);
        if (this.time != null) {
            writer.name("time").value(this.time);
        }
    }

    public final void setFreeDisk(Long l10) {
        this.freeDisk = l10;
    }

    public final void setFreeMemory(Long l10) {
        this.freeMemory = l10;
    }

    public final void setOrientation(String str) {
        this.orientation = str;
    }

    public final void setTime(Date date) {
        this.time = date;
    }
}
