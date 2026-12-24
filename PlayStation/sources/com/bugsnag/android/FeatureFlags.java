package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p262qc.E;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: FeatureFlags.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f¨\u0006 "}, d2 = {"Lcom/bugsnag/android/FeatureFlags;", "Lcom/bugsnag/android/JsonStream$Streamable;", "Lcom/bugsnag/android/FeatureFlagAware;", "", "Lcom/bugsnag/android/FeatureFlag;", "flags", "<init>", "([Lcom/bugsnag/android/FeatureFlag;)V", "()V", "", "name", "Lqc/E;", "addFeatureFlag", "(Ljava/lang/String;)V", "variant", "(Ljava/lang/String;Ljava/lang/String;)V", "", "featureFlags", "addFeatureFlags", "(Ljava/lang/Iterable;)V", "clearFeatureFlag", "clearFeatureFlags", "Lcom/bugsnag/android/JsonStream;", "stream", "toStream", "(Lcom/bugsnag/android/JsonStream;)V", "", "toList", "()Ljava/util/List;", "copy", "()Lcom/bugsnag/android/FeatureFlags;", "[Lcom/bugsnag/android/FeatureFlag;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class FeatureFlags implements JsonStream.Streamable, FeatureFlagAware {
    private volatile FeatureFlag[] flags;

    private FeatureFlags(FeatureFlag[] featureFlagArr) {
        this.flags = featureFlagArr;
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String name) {
        addFeatureFlag(name, null);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlags(Iterable<FeatureFlag> featureFlags) {
        synchronized (this) {
            try {
                FeatureFlag[] featureFlagArr = this.flags;
                ArrayList arrayList = new ArrayList(featureFlags instanceof Collection ? featureFlagArr.length + ((Collection) featureFlags).size() : Math.max(featureFlagArr.length * 2, featureFlagArr.length));
                C3181o.D(arrayList, featureFlagArr);
                Iterator<FeatureFlag> it = featureFlags.iterator();
                while (true) {
                    int i10 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    FeatureFlag next = it.next();
                    String key = next.getKey();
                    String value = next.getValue();
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            i10 = -1;
                            break;
                        } else if (kotlin.jvm.internal.l.c(((FeatureFlag) it2.next()).getName(), key)) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        arrayList.add(new FeatureFlag(key, value));
                    } else {
                        arrayList.set(i10, new FeatureFlag(key, value));
                    }
                }
                Object[] array = arrayList.toArray(new FeatureFlag[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                this.flags = (FeatureFlag[]) array;
                E e10 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlag(String name) {
        synchronized (this) {
            FeatureFlag[] featureFlagArr = this.flags;
            int length = featureFlagArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (kotlin.jvm.internal.l.c(featureFlagArr[i10].getName(), name)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            FeatureFlag[] featureFlagArr2 = new FeatureFlag[featureFlagArr.length - 1];
            C3175i.i(featureFlagArr, featureFlagArr2, 0, 0, i10);
            C3175i.l(featureFlagArr, featureFlagArr2, i10, i10 + 1, 0, 8, null);
            this.flags = featureFlagArr2;
            E e10 = E.f45250a;
        }
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlags() {
        synchronized (this) {
            this.flags = new FeatureFlag[0];
            E e10 = E.f45250a;
        }
    }

    public final FeatureFlags copy() {
        return new FeatureFlags(this.flags);
    }

    public final List<FeatureFlag> toList() {
        FeatureFlag[] featureFlagArr = this.flags;
        ArrayList arrayList = new ArrayList(featureFlagArr.length);
        for (FeatureFlag featureFlag : featureFlagArr) {
            arrayList.add(new FeatureFlag(featureFlag.getKey(), featureFlag.getValue()));
        }
        return arrayList;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream stream) {
        FeatureFlag[] featureFlagArr = this.flags;
        stream.beginArray();
        for (FeatureFlag featureFlag : featureFlagArr) {
            String key = featureFlag.getKey();
            String value = featureFlag.getValue();
            stream.beginObject();
            stream.name("featureFlag").value(key);
            if (value != null) {
                stream.name("variant").value(value);
            }
            stream.endObject();
        }
        stream.endArray();
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String name, String variant) {
        FeatureFlag[] featureFlagArr;
        synchronized (this) {
            try {
                FeatureFlag[] featureFlagArr2 = this.flags;
                int length = featureFlagArr2.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (kotlin.jvm.internal.l.c(featureFlagArr2[i10].getName(), name)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 == -1) {
                    featureFlagArr = (FeatureFlag[]) C3175i.q(featureFlagArr2, new FeatureFlag(name, variant));
                } else {
                    if (kotlin.jvm.internal.l.c(featureFlagArr2[i10].getVariant(), variant)) {
                        return;
                    }
                    Object[] objArrCopyOf = Arrays.copyOf(featureFlagArr2, featureFlagArr2.length);
                    kotlin.jvm.internal.l.f(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                    ((FeatureFlag[]) objArrCopyOf)[i10] = new FeatureFlag(name, variant);
                    E e10 = E.f45250a;
                    featureFlagArr = (FeatureFlag[]) objArrCopyOf;
                }
                this.flags = featureFlagArr;
                E e11 = E.f45250a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public FeatureFlags() {
        this(new FeatureFlag[0]);
    }
}
