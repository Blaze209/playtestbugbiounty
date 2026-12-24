package com.bugsnag.android;

import com.bugsnag.android.internal.DateUtils;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class BreadcrumbDeserializer implements MapDeserializer<Breadcrumb> {
    private final Logger logger;

    BreadcrumbDeserializer(Logger logger) {
        this.logger = logger;
    }

    @Override // com.bugsnag.android.MapDeserializer
    public /* bridge */ /* synthetic */ Breadcrumb deserialize(Map map) {
        return deserialize((Map<String, Object>) map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bugsnag.android.MapDeserializer
    public Breadcrumb deserialize(Map<String, Object> map) {
        return new Breadcrumb((String) MapUtils.getOrThrow(map, "message"), BreadcrumbType.valueOf(((String) MapUtils.getOrThrow(map, "type")).toUpperCase(Locale.US)), (Map) MapUtils.getOrNull(map, "metadata"), DateUtils.fromIso8601((String) MapUtils.getOrThrow(map, "timestamp")), this.logger);
    }
}
