package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.Map;

/* JADX INFO: compiled from: AppSerializer.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/AppSerializer;", "Lcom/bugsnag/android/MapSerializer;", "Lcom/bugsnag/android/AppWithState;", "<init>", "()V", "", "", "", "map", "app", "Lqc/E;", "serialize", "(Ljava/util/Map;Lcom/bugsnag/android/AppWithState;)V", "bugsnag-plugin-react-native_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class AppSerializer implements MapSerializer<AppWithState> {
    @Override // com.bugsnag.android.MapSerializer
    public /* bridge */ /* synthetic */ void serialize(Map map, AppWithState appWithState) {
        serialize2((Map<String, Object>) map, appWithState);
    }

    /* JADX INFO: renamed from: serialize, reason: avoid collision after fix types in other method */
    public void serialize2(Map<String, Object> map, AppWithState app2) {
        map.put("type", app2.getType());
        map.put("binaryArch", app2.getBinaryArch());
        map.put("buildUuid", app2.getBuildUuid());
        map.put("codeBundleId", app2.getCodeBundleId());
        map.put("duration", app2.getDuration());
        map.put("durationInForeground", app2.getDurationInForeground());
        map.put("id", app2.getId());
        map.put("inForeground", app2.getInForeground());
        map.put("isLaunching", app2.getIsLaunching());
        map.put("releaseStage", app2.getReleaseStage());
        map.put("version", app2.getVersion());
        map.put("versionCode", app2.getVersionCode());
    }
}
