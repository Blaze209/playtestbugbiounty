package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.DateUtils;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: BreadcrumbSerializer.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/BreadcrumbSerializer;", "Lcom/bugsnag/android/MapSerializer;", "Lcom/bugsnag/android/Breadcrumb;", "<init>", "()V", "", "", "", "map", "crumb", "Lqc/E;", "serialize", "(Ljava/util/Map;Lcom/bugsnag/android/Breadcrumb;)V", "bugsnag-plugin-react-native_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class BreadcrumbSerializer implements MapSerializer<Breadcrumb> {
    @Override // com.bugsnag.android.MapSerializer
    public /* bridge */ /* synthetic */ void serialize(Map map, Breadcrumb breadcrumb) {
        serialize2((Map<String, Object>) map, breadcrumb);
    }

    /* JADX INFO: renamed from: serialize, reason: avoid collision after fix types in other method */
    public void serialize2(Map<String, Object> map, Breadcrumb crumb) {
        DateUtils dateUtils = DateUtils.INSTANCE;
        map.put("timestamp", DateUtils.toIso8601(crumb.getTimestamp()));
        map.put("message", crumb.getMessage());
        String string = crumb.getType().toString();
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(lowerCase, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
        map.put("type", lowerCase);
        map.put("metadata", crumb.getMetadata());
    }
}
