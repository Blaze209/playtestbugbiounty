package com.bugsnag.android;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ThreadDeserializer implements MapDeserializer<Thread> {
    private final Logger logger;
    private final StackframeDeserializer stackframeDeserializer;

    ThreadDeserializer(StackframeDeserializer stackframeDeserializer, Logger logger) {
        this.stackframeDeserializer = stackframeDeserializer;
        this.logger = logger;
    }

    @Override // com.bugsnag.android.MapDeserializer
    public /* bridge */ /* synthetic */ Thread deserialize(Map map) {
        return deserialize((Map<String, Object>) map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bugsnag.android.MapDeserializer
    public Thread deserialize(Map<String, Object> map) {
        String str = (String) MapUtils.getOrThrow(map, "type");
        List list = (List) MapUtils.getOrThrow(map, "stacktrace");
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.stackframeDeserializer.deserialize((Map<String, Object>) it.next()));
        }
        Boolean bool = (Boolean) MapUtils.getOrNull(map, "errorReportingThread");
        return new Thread(MapUtils.getOrThrow(map, "id").toString(), (String) MapUtils.getOrThrow(map, "name"), ErrorType.valueOf(str.toUpperCase(Locale.US)), bool == null ? false : bool.booleanValue(), Thread.State.byDescriptor((String) MapUtils.getOrThrow(map, "state")), new Stacktrace(arrayList), this.logger);
    }
}
