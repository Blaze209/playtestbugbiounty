package com.bugsnag.android;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class MetadataDeserializer implements MapDeserializer<Metadata> {
    MetadataDeserializer() {
    }

    @Override // com.bugsnag.android.MapDeserializer
    public /* bridge */ /* synthetic */ Metadata deserialize(Map map) {
        return deserialize((Map<String, Object>) map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bugsnag.android.MapDeserializer
    public Metadata deserialize(Map<String, Object> map) {
        return new Metadata(new ConcurrentHashMap(map));
    }
}
