package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.I;
import p277rc.C3181o;

/* JADX INFO: compiled from: EventDeserializer.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\u00020\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\u00020\u00022\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/bugsnag/android/EventDeserializer;", "Lcom/bugsnag/android/MapDeserializer;", "Lcom/bugsnag/android/Event;", "Lcom/bugsnag/android/Client;", "client", "", "", "projectPackages", "<init>", "(Lcom/bugsnag/android/Client;Ljava/util/Collection;)V", "", "", "correlation", "event", "Lqc/E;", "deserializeCorrelation", "(Ljava/util/Map;Lcom/bugsnag/android/Event;)V", "map", "", "unhandled", "getOriginalUnhandled", "(Ljava/util/Map;Z)Z", "", "hexToLong", "(Ljava/lang/String;)Ljava/lang/Long;", "", "deserialize", "(Ljava/util/Map;)Lcom/bugsnag/android/Event;", "Lcom/bugsnag/android/Client;", "Ljava/util/Collection;", "Lcom/bugsnag/android/AppDeserializer;", "appDeserializer", "Lcom/bugsnag/android/AppDeserializer;", "Lcom/bugsnag/android/DeviceDeserializer;", "deviceDeserializer", "Lcom/bugsnag/android/DeviceDeserializer;", "Lcom/bugsnag/android/StackframeDeserializer;", "stackframeDeserializer", "Lcom/bugsnag/android/StackframeDeserializer;", "Lcom/bugsnag/android/ErrorDeserializer;", "errorDeserializer", "Lcom/bugsnag/android/ErrorDeserializer;", "Lcom/bugsnag/android/ThreadDeserializer;", "threadDeserializer", "Lcom/bugsnag/android/ThreadDeserializer;", "Lcom/bugsnag/android/BreadcrumbDeserializer;", "breadcrumbDeserializer", "Lcom/bugsnag/android/BreadcrumbDeserializer;", "Companion", "bugsnag-plugin-react-native_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class EventDeserializer implements MapDeserializer<Event> {
    private static final int HEX_LONG_LENGTH = 16;
    private static final int TRACE_ID_LENGTH = 32;
    private final BreadcrumbDeserializer breadcrumbDeserializer;
    private final Client client;
    private final ErrorDeserializer errorDeserializer;
    private final Collection<String> projectPackages;
    private final StackframeDeserializer stackframeDeserializer;
    private final ThreadDeserializer threadDeserializer;
    private final AppDeserializer appDeserializer = new AppDeserializer();
    private final DeviceDeserializer deviceDeserializer = new DeviceDeserializer();

    public EventDeserializer(Client client, Collection<String> collection) {
        this.client = client;
        this.projectPackages = collection;
        StackframeDeserializer stackframeDeserializer = new StackframeDeserializer();
        this.stackframeDeserializer = stackframeDeserializer;
        this.errorDeserializer = new ErrorDeserializer(stackframeDeserializer, client.getLogger());
        this.threadDeserializer = new ThreadDeserializer(stackframeDeserializer, client.getLogger());
        this.breadcrumbDeserializer = new BreadcrumbDeserializer(client.getLogger());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    private final void deserializeCorrelation(Map<String, ? extends Object> correlation, Event event) {
        UUID uuid;
        Object obj = correlation.get("traceId");
        Long lHexToLong = null;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            if (str.length() != 32) {
                str = null;
            }
            if (str == null) {
                uuid = null;
            } else {
                String strSubstring = str.substring(0, HEX_LONG_LENGTH);
                kotlin.jvm.internal.l.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                Long lHexToLong2 = hexToLong(strSubstring);
                String strSubstring2 = str.substring(HEX_LONG_LENGTH);
                kotlin.jvm.internal.l.f(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                Long lHexToLong3 = hexToLong(strSubstring2);
                if (lHexToLong2 == null || lHexToLong3 == null) {
                    uuid = null;
                } else {
                    uuid = new UUID(lHexToLong2.longValue(), lHexToLong3.longValue());
                }
            }
        } else {
            uuid = null;
        }
        Object obj2 = correlation.get("spanId");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 != null) {
            if (str2.length() != HEX_LONG_LENGTH) {
                str2 = null;
            }
            if (str2 != null) {
                lHexToLong = hexToLong(str2);
            }
        }
        if (uuid == null || lHexToLong == null) {
            return;
        }
        event.setTraceCorrelation(uuid, lHexToLong.longValue());
    }

    private final boolean getOriginalUnhandled(Map<String, ? extends Object> map, boolean unhandled) {
        Object obj = map.get("unhandledOverridden");
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        if (((Boolean) obj).booleanValue()) {
            return !unhandled;
        }
        return unhandled;
    }

    private final Long hexToLong(String str) {
        if (str.length() != HEX_LONG_LENGTH || str.charAt(0) == '-' || str.charAt(3) == '-') {
            return null;
        }
        String strSubstring = str.substring(0, 2);
        kotlin.jvm.internal.l.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        Long lM = Zd.l.m(strSubstring, HEX_LONG_LENGTH);
        if (lM == null) {
            return null;
        }
        long jLongValue = lM.longValue();
        String strSubstring2 = str.substring(2);
        kotlin.jvm.internal.l.f(strSubstring2, "(this as java.lang.String).substring(startIndex)");
        Long lM2 = Zd.l.m(strSubstring2, HEX_LONG_LENGTH);
        if (lM2 == null) {
            return null;
        }
        return Long.valueOf(lM2.longValue() | (jLongValue << 56));
    }

    @Override // com.bugsnag.android.MapDeserializer
    public /* bridge */ /* synthetic */ Event deserialize(Map map) {
        return deserialize((Map<String, Object>) map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bugsnag.android.MapDeserializer
    public Event deserialize(Map<String, Object> map) {
        Object obj = map.get("severityReason");
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        }
        Map<String, ? extends Object> map2 = (Map) obj;
        Object obj2 = map.get("featureFlags");
        List<Map> list = obj2 instanceof List ? (List) obj2 : null;
        Object obj3 = map2.get("type");
        if (obj3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String str = (String) obj3;
        Object obj4 = map.get("severity");
        if (obj4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String str2 = (String) obj4;
        Object obj5 = map.get("unhandled");
        if (obj5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        boolean originalUnhandled = getOriginalUnhandled(map2, zBooleanValue);
        String upperCase = str2.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(upperCase, "(this as java.lang.Strin….toUpperCase(Locale.ROOT)");
        Event eventCreateEvent = NativeInterface.createEvent(null, this.client, new SeverityReason(str, Severity.valueOf(upperCase), zBooleanValue, originalUnhandled, null, null));
        eventCreateEvent.setContext((String) map.get("context"));
        eventCreateEvent.setGroupingHash((String) map.get("groupingHash"));
        Object obj6 = map.get("apiKey");
        String str3 = obj6 instanceof String ? (String) obj6 : null;
        if (str3 == null || str3.length() <= 0) {
            str3 = null;
        }
        if (str3 != null) {
            eventCreateEvent.setApiKey(str3);
        }
        AppDeserializer appDeserializer = this.appDeserializer;
        Object obj7 = map.get("app");
        if (obj7 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        }
        eventCreateEvent.setApp(appDeserializer.deserialize(I.d(obj7)));
        DeviceDeserializer deviceDeserializer = this.deviceDeserializer;
        Object obj8 = map.get("device");
        if (obj8 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        }
        eventCreateEvent.setDevice(deviceDeserializer.deserialize(I.d(obj8)));
        UserDeserializer userDeserializer = new UserDeserializer();
        Object obj9 = map.get("user");
        if (obj9 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        }
        User userDeserialize = userDeserializer.deserialize(I.d(obj9));
        eventCreateEvent.setUser(userDeserialize.getId(), userDeserialize.getEmail(), userDeserialize.getName());
        eventCreateEvent.clearFeatureFlags();
        if (list != null) {
            for (Map map3 : list) {
                Object obj10 = map3.get("featureFlag");
                if (obj10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                eventCreateEvent.addFeatureFlag((String) obj10, (String) map3.get("variant"));
            }
        }
        Object obj11 = map.get("errors");
        if (obj11 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
        }
        List list2 = (List) obj11;
        eventCreateEvent.getErrors().clear();
        List<Error> errors = eventCreateEvent.getErrors();
        ErrorDeserializer errorDeserializer = this.errorDeserializer;
        ArrayList arrayList = new ArrayList(C3181o.w(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(errorDeserializer.deserialize((Map<String, Object>) it.next()));
        }
        errors.addAll(arrayList);
        if (map.containsKey("nativeStack") && !eventCreateEvent.getErrors().isEmpty()) {
            try {
                p262qc.o.Companion companion = p262qc.o.INSTANCE;
                p262qc.o.b(Boolean.valueOf(((Error) C3181o.g0(eventCreateEvent.getErrors())).getStacktrace().addAll(0, new NativeStackDeserializer(this.projectPackages, this.client.getConfig()).deserialize2(map))));
            } catch (Throwable th) {
                p262qc.o.Companion companion2 = p262qc.o.INSTANCE;
                p262qc.o.b(p262qc.p.a(th));
            }
        }
        Object obj12 = map.get("threads");
        if (obj12 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
        }
        List list3 = (List) obj12;
        eventCreateEvent.getThreads().clear();
        List<Thread> threads = eventCreateEvent.getThreads();
        ThreadDeserializer threadDeserializer = this.threadDeserializer;
        ArrayList arrayList2 = new ArrayList(C3181o.w(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(threadDeserializer.deserialize((Map<String, Object>) it2.next()));
        }
        threads.addAll(arrayList2);
        Object obj13 = map.get("breadcrumbs");
        if (obj13 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
        }
        List list4 = (List) obj13;
        eventCreateEvent.getBreadcrumbs().clear();
        List<Breadcrumb> breadcrumbs = eventCreateEvent.getBreadcrumbs();
        BreadcrumbDeserializer breadcrumbDeserializer = this.breadcrumbDeserializer;
        ArrayList arrayList3 = new ArrayList(C3181o.w(list4, 10));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(breadcrumbDeserializer.deserialize((Map<String, Object>) it3.next()));
        }
        breadcrumbs.addAll(arrayList3);
        Object obj14 = map.get("metadata");
        if (obj14 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        }
        for (Map.Entry entry : ((Map) obj14).entrySet()) {
            String str4 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            }
            eventCreateEvent.addMetadata(str4, (Map) value);
        }
        Object obj15 = map.get("correlation");
        Map<String, ? extends Object> map4 = obj15 instanceof Map ? (Map) obj15 : null;
        if (map4 != null) {
            deserializeCorrelation(map4, eventCreateEvent);
        }
        return eventCreateEvent;
    }
}
