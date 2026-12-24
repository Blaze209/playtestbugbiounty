package com.bugsnag.android;

import com.bugsnag.android.internal.dag.ValueProvider;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class AppDeserializer implements MapDeserializer<AppWithState> {
    AppDeserializer() {
    }

    @Override // com.bugsnag.android.MapDeserializer
    public /* bridge */ /* synthetic */ AppWithState deserialize(Map map) {
        return deserialize((Map<String, Object>) map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bugsnag.android.MapDeserializer
    public AppWithState deserialize(Map<String, Object> map) {
        return new AppWithState((String) MapUtils.getOrNull(map, "binaryArch"), (String) MapUtils.getOrNull(map, "id"), (String) MapUtils.getOrNull(map, "releaseStage"), (String) MapUtils.getOrNull(map, "version"), (String) MapUtils.getOrNull(map, "codeBundleId"), new ValueProvider((String) MapUtils.getOrNull(map, "buildUuid")), (String) MapUtils.getOrNull(map, "type"), (Number) MapUtils.getOrNull(map, "versionCode"), (Number) MapUtils.getOrNull(map, "duration"), (Number) MapUtils.getOrNull(map, "durationInForeground"), (Boolean) MapUtils.getOrNull(map, "inForeground"), (Boolean) MapUtils.getOrNull(map, "isLaunching"));
    }
}
