package com.bugsnag.android.internal;

import Fc.p;
import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.I;
import kotlin.jvm.internal.l;
import p262qc.E;
import p277rc.C3181o;

/* JADX INFO: compiled from: StringUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007H\u0082\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a¢\u0006\u0004\b\u0018\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/bugsnag/android/internal/StringUtils;", "", "<init>", "()V", "", "maxStringLength", "value", "Lkotlin/Function3;", "Lqc/E;", "update", "trimValue", "(ILjava/lang/Object;LFc/p;)V", "", "isDefinitelyMutableMap", "(Ljava/lang/Object;)Z", "isDefinitelyMutableList", "maxLength", "", "str", "stringTrimmedTo", "(ILjava/lang/String;)Ljava/lang/String;", "", "list", "Lcom/bugsnag/android/internal/TrimMetrics;", "trimStringValuesTo", "(ILjava/util/List;)Lcom/bugsnag/android/internal/TrimMetrics;", "", "map", "(ILjava/util/Map;)Lcom/bugsnag/android/internal/TrimMetrics;", "trimMessageLength", "I", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class StringUtils {
    public static final StringUtils INSTANCE = new StringUtils();
    private static final int trimMessageLength = 25;

    private StringUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDefinitelyMutableList(Object obj) {
        return (obj instanceof ArrayList) || (obj instanceof LinkedList) || (obj instanceof CopyOnWriteArrayList) || (obj instanceof Vector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDefinitelyMutableMap(Object obj) {
        return (obj instanceof HashMap) || (obj instanceof TreeMap) || (obj instanceof ConcurrentMap) || (obj instanceof EnumMap) || (obj instanceof Hashtable) || (obj instanceof WeakHashMap);
    }

    private final void trimValue(int maxStringLength, Object value, p<Object, ? super Integer, ? super Integer, E> update) {
        if (value instanceof String) {
            String str = (String) value;
            if (str.length() > maxStringLength) {
                update.j(stringTrimmedTo(maxStringLength, str), 1, Integer.valueOf(str.length() - maxStringLength));
                return;
            }
        }
        if (isDefinitelyMutableMap(value)) {
            if (value == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
            }
            TrimMetrics trimMetricsTrimStringValuesTo = trimStringValuesTo(maxStringLength, I.d(value));
            update.j(value, Integer.valueOf(trimMetricsTrimStringValuesTo.getItemsTrimmed()), Integer.valueOf(trimMetricsTrimStringValuesTo.getDataTrimmed()));
            return;
        }
        if (isDefinitelyMutableList(value)) {
            if (value == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
            }
            TrimMetrics trimMetricsTrimStringValuesTo2 = trimStringValuesTo(maxStringLength, I.c(value));
            update.j(value, Integer.valueOf(trimMetricsTrimStringValuesTo2.getItemsTrimmed()), Integer.valueOf(trimMetricsTrimStringValuesTo2.getDataTrimmed()));
            return;
        }
        if (value instanceof Map) {
            Map<String, Object> mapW = p277rc.I.w((Map) value);
            TrimMetrics trimMetricsTrimStringValuesTo3 = trimStringValuesTo(maxStringLength, mapW);
            update.j(mapW, Integer.valueOf(trimMetricsTrimStringValuesTo3.getItemsTrimmed()), Integer.valueOf(trimMetricsTrimStringValuesTo3.getDataTrimmed()));
            return;
        }
        if (value instanceof Collection) {
            List<Object> listR0 = C3181o.R0((Collection) value);
            TrimMetrics trimMetricsTrimStringValuesTo4 = trimStringValuesTo(maxStringLength, listR0);
            update.j(listR0, Integer.valueOf(trimMetricsTrimStringValuesTo4.getItemsTrimmed()), Integer.valueOf(trimMetricsTrimStringValuesTo4.getDataTrimmed()));
        }
    }

    public final String stringTrimmedTo(int maxLength, String str) {
        int length = str.length() - maxLength;
        if (length < trimMessageLength) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = str.substring(0, maxLength);
        l.f(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb2.append(strSubstring);
        sb2.append("***<");
        sb2.append(length);
        sb2.append("> CHARS TRUNCATED***");
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final TrimMetrics trimStringValuesTo(int maxStringLength, List<Object> list) {
        int itemsTrimmed;
        int dataTrimmed;
        Object obj;
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            StringUtils stringUtils = INSTANCE;
            Object obj2 = list.get(i12);
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if (str.length() > maxStringLength) {
                    Object objStringTrimmedTo = stringUtils.stringTrimmedTo(maxStringLength, str);
                    int length = str.length() - maxStringLength;
                    list.set(i12, objStringTrimmedTo);
                    i10++;
                    i11 += length;
                } else {
                    if (stringUtils.isDefinitelyMutableMap(obj2)) {
                        if (obj2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
                        }
                        TrimMetrics trimMetricsTrimStringValuesTo = stringUtils.trimStringValuesTo(maxStringLength, I.d(obj2));
                        itemsTrimmed = trimMetricsTrimStringValuesTo.getItemsTrimmed();
                        dataTrimmed = trimMetricsTrimStringValuesTo.getDataTrimmed();
                        obj = obj2;
                    } else if (stringUtils.isDefinitelyMutableList(obj2)) {
                        if (obj2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                        }
                        TrimMetrics trimMetricsTrimStringValuesTo2 = stringUtils.trimStringValuesTo(maxStringLength, I.c(obj2));
                        itemsTrimmed = trimMetricsTrimStringValuesTo2.getItemsTrimmed();
                        dataTrimmed = trimMetricsTrimStringValuesTo2.getDataTrimmed();
                        obj = obj2;
                    } else if (obj2 instanceof Map) {
                        Map<String, Object> mapW = p277rc.I.w((Map) obj2);
                        TrimMetrics trimMetricsTrimStringValuesTo3 = stringUtils.trimStringValuesTo(maxStringLength, mapW);
                        itemsTrimmed = trimMetricsTrimStringValuesTo3.getItemsTrimmed();
                        dataTrimmed = trimMetricsTrimStringValuesTo3.getDataTrimmed();
                        obj = mapW;
                    } else if (obj2 instanceof Collection) {
                        List<Object> listR0 = C3181o.R0((Collection) obj2);
                        TrimMetrics trimMetricsTrimStringValuesTo4 = stringUtils.trimStringValuesTo(maxStringLength, listR0);
                        itemsTrimmed = trimMetricsTrimStringValuesTo4.getItemsTrimmed();
                        dataTrimmed = trimMetricsTrimStringValuesTo4.getDataTrimmed();
                        obj = listR0;
                    }
                    list.set(i12, obj);
                    i10 += itemsTrimmed;
                    i11 += dataTrimmed;
                }
            } else {
                if (stringUtils.isDefinitelyMutableMap(obj2)) {
                    if (obj2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
                    }
                    TrimMetrics trimMetricsTrimStringValuesTo5 = stringUtils.trimStringValuesTo(maxStringLength, I.d(obj2));
                    itemsTrimmed = trimMetricsTrimStringValuesTo5.getItemsTrimmed();
                    dataTrimmed = trimMetricsTrimStringValuesTo5.getDataTrimmed();
                    obj = obj2;
                } else if (stringUtils.isDefinitelyMutableList(obj2)) {
                    if (obj2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                    }
                    TrimMetrics trimMetricsTrimStringValuesTo6 = stringUtils.trimStringValuesTo(maxStringLength, I.c(obj2));
                    itemsTrimmed = trimMetricsTrimStringValuesTo6.getItemsTrimmed();
                    dataTrimmed = trimMetricsTrimStringValuesTo6.getDataTrimmed();
                    obj = obj2;
                } else if (obj2 instanceof Map) {
                    Map<String, Object> mapW2 = p277rc.I.w((Map) obj2);
                    TrimMetrics trimMetricsTrimStringValuesTo7 = stringUtils.trimStringValuesTo(maxStringLength, mapW2);
                    itemsTrimmed = trimMetricsTrimStringValuesTo7.getItemsTrimmed();
                    dataTrimmed = trimMetricsTrimStringValuesTo7.getDataTrimmed();
                    obj = mapW2;
                } else if (obj2 instanceof Collection) {
                    List<Object> listR1 = C3181o.R0((Collection) obj2);
                    TrimMetrics trimMetricsTrimStringValuesTo8 = stringUtils.trimStringValuesTo(maxStringLength, listR1);
                    itemsTrimmed = trimMetricsTrimStringValuesTo8.getItemsTrimmed();
                    dataTrimmed = trimMetricsTrimStringValuesTo8.getDataTrimmed();
                    obj = listR1;
                }
                list.set(i12, obj);
                i10 += itemsTrimmed;
                i11 += dataTrimmed;
            }
        }
        return new TrimMetrics(i10, i11);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final TrimMetrics trimStringValuesTo(int maxStringLength, Map<String, Object> map) {
        int itemsTrimmed;
        int dataTrimmed;
        Object obj;
        Iterator<T> it = map.entrySet().iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            StringUtils stringUtils = INSTANCE;
            Object value = entry.getValue();
            if (value instanceof String) {
                String str = (String) value;
                if (str.length() > maxStringLength) {
                    String strStringTrimmedTo = stringUtils.stringTrimmedTo(maxStringLength, str);
                    int length = str.length() - maxStringLength;
                    entry.setValue(strStringTrimmedTo);
                    i10++;
                    i11 += length;
                }
            }
            if (stringUtils.isDefinitelyMutableMap(value)) {
                if (value != null) {
                    TrimMetrics trimMetricsTrimStringValuesTo = stringUtils.trimStringValuesTo(maxStringLength, I.d(value));
                    itemsTrimmed = trimMetricsTrimStringValuesTo.getItemsTrimmed();
                    dataTrimmed = trimMetricsTrimStringValuesTo.getDataTrimmed();
                    obj = value;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
                }
            } else if (stringUtils.isDefinitelyMutableList(value)) {
                if (value != null) {
                    TrimMetrics trimMetricsTrimStringValuesTo2 = stringUtils.trimStringValuesTo(maxStringLength, I.c(value));
                    itemsTrimmed = trimMetricsTrimStringValuesTo2.getItemsTrimmed();
                    dataTrimmed = trimMetricsTrimStringValuesTo2.getDataTrimmed();
                    obj = value;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                }
            } else if (value instanceof Map) {
                Map<String, Object> mapW = p277rc.I.w((Map) value);
                TrimMetrics trimMetricsTrimStringValuesTo3 = stringUtils.trimStringValuesTo(maxStringLength, mapW);
                itemsTrimmed = trimMetricsTrimStringValuesTo3.getItemsTrimmed();
                dataTrimmed = trimMetricsTrimStringValuesTo3.getDataTrimmed();
                obj = mapW;
            } else if (value instanceof Collection) {
                List<Object> listR0 = C3181o.R0((Collection) value);
                TrimMetrics trimMetricsTrimStringValuesTo4 = stringUtils.trimStringValuesTo(maxStringLength, listR0);
                itemsTrimmed = trimMetricsTrimStringValuesTo4.getItemsTrimmed();
                dataTrimmed = trimMetricsTrimStringValuesTo4.getDataTrimmed();
                obj = listR0;
            }
            entry.setValue(obj);
            i10 += itemsTrimmed;
            i11 += dataTrimmed;
        }
        return new TrimMetrics(i10, i11);
    }
}
