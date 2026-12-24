package com.bugsnag.android;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ErrorDeserializer implements MapDeserializer<Error> {
    private final Logger logger;
    private final StackframeDeserializer stackframeDeserializer;

    ErrorDeserializer(StackframeDeserializer stackframeDeserializer, Logger logger) {
        this.stackframeDeserializer = stackframeDeserializer;
        this.logger = logger;
    }

    @Override // com.bugsnag.android.MapDeserializer
    public /* bridge */ /* synthetic */ Error deserialize(Map map) {
        return deserialize((Map<String, Object>) map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bugsnag.android.MapDeserializer
    public Error deserialize(Map<String, Object> map) {
        String str = (String) MapUtils.getOrThrow(map, "type");
        List list = (List) MapUtils.getOrThrow(map, "stacktrace");
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.stackframeDeserializer.deserialize((Map<String, Object>) it.next()));
        }
        return new Error(new ErrorInternal((String) MapUtils.getOrThrow(map, "errorClass"), (String) MapUtils.getOrNull(map, "errorMessage"), new Stacktrace(arrayList), ErrorType.valueOf(str.toUpperCase(Locale.US))), this.logger);
    }
}
