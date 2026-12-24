package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.DateUtils;
import java.util.Date;
import java.util.Map;
import p277rc.C3175i;

/* JADX INFO: compiled from: DeviceSerializer.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/DeviceSerializer;", "Lcom/bugsnag/android/MapSerializer;", "Lcom/bugsnag/android/DeviceWithState;", "<init>", "()V", "", "", "", "map", "device", "Lqc/E;", "serialize", "(Ljava/util/Map;Lcom/bugsnag/android/DeviceWithState;)V", "bugsnag-plugin-react-native_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class DeviceSerializer implements MapSerializer<DeviceWithState> {
    @Override // com.bugsnag.android.MapSerializer
    public /* bridge */ /* synthetic */ void serialize(Map map, DeviceWithState deviceWithState) {
        serialize2((Map<String, Object>) map, deviceWithState);
    }

    /* JADX INFO: renamed from: serialize, reason: avoid collision after fix types in other method */
    public void serialize2(Map<String, Object> map, DeviceWithState device) {
        String[] cpuAbi = device.getCpuAbi();
        map.put("cpuAbi", cpuAbi == null ? null : C3175i.q0(cpuAbi));
        map.put("jailbroken", device.getJailbroken());
        map.put("id", device.getId());
        map.put("locale", device.getLocale());
        map.put("manufacturer", device.getManufacturer());
        map.put("model", device.getModel());
        map.put("osName", device.getOsName());
        map.put("osVersion", device.getOsVersion());
        map.put("totalMemory", device.getTotalMemory());
        map.put("freeDisk", device.getFreeDisk());
        map.put("freeMemory", device.getFreeMemory());
        map.put("orientation", device.getOrientation());
        if (device.getTime() != null) {
            DateUtils dateUtils = DateUtils.INSTANCE;
            Date time = device.getTime();
            kotlin.jvm.internal.l.d(time);
            map.put("time", DateUtils.toIso8601(time));
        }
        map.put("runtimeVersions", device.getRuntimeVersions());
    }
}
