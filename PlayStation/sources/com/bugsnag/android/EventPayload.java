package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.JsonHelper;
import com.bugsnag.android.internal.TrimMetrics;
import java.io.File;
import java.io.IOException;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.E;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: EventPayload.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;B;\b\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)R.\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00058\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010.R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010*\u001a\u0004\u0018\u00010\u00078\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/bugsnag/android/EventPayload;", "Lcom/bugsnag/android/JsonStream$Streamable;", "Lcom/bugsnag/android/Deliverable;", "", "apiKey", "Lcom/bugsnag/android/Event;", "event", "Ljava/io/File;", "eventFile", "Lcom/bugsnag/android/Notifier;", "notifier", "Lcom/bugsnag/android/internal/ImmutableConfig;", "config", "<init>", "(Ljava/lang/String;Lcom/bugsnag/android/Event;Ljava/io/File;Lcom/bugsnag/android/Notifier;Lcom/bugsnag/android/internal/ImmutableConfig;)V", "decodedEvent", "()Lcom/bugsnag/android/Event;", "", "Lcom/bugsnag/android/ErrorType;", "getErrorTypes$bugsnag_android_core_release", "()Ljava/util/Set;", "getErrorTypes", "", "maxSizeBytes", "trimToSize", "(I)Lcom/bugsnag/android/EventPayload;", "Lcom/bugsnag/android/JsonStream;", "writer", "Lqc/E;", "toStream", "(Lcom/bugsnag/android/JsonStream;)V", "", "toByteArray", "()[B", "rebuildPayloadCache$bugsnag_android_core_release", "rebuildPayloadCache", "Ljava/lang/String;", "getApiKey", "()Ljava/lang/String;", "setApiKey", "(Ljava/lang/String;)V", "Lcom/bugsnag/android/internal/ImmutableConfig;", "<set-?>", "Lcom/bugsnag/android/Event;", "getEvent", "setEvent$bugsnag_android_core_release", "(Lcom/bugsnag/android/Event;)V", "Ljava/io/File;", "getEventFile$bugsnag_android_core_release", "()Ljava/io/File;", "cachedBytes", "[B", "Lcom/bugsnag/android/Notifier;", "getNotifier$bugsnag_android_core_release", "()Lcom/bugsnag/android/Notifier;", "Lcom/bugsnag/android/Logger;", "getLogger", "()Lcom/bugsnag/android/Logger;", "logger", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class EventPayload implements JsonStream.Streamable, Deliverable {
    public static final int DEFAULT_MAX_PAYLOAD_SIZE = 999700;
    private String apiKey;
    private byte[] cachedBytes;
    private final ImmutableConfig config;
    private Event event;
    private File eventFile;
    private final Notifier notifier;

    public EventPayload(String str, Event event, Notifier notifier, ImmutableConfig immutableConfig) {
        this(str, event, null, notifier, immutableConfig, 4, null);
    }

    private final Event decodedEvent() {
        Event event = this.event;
        if (event != null) {
            return event;
        }
        File file = this.eventFile;
        kotlin.jvm.internal.l.d(file);
        String apiKey = this.apiKey;
        if (apiKey == null) {
            apiKey = this.config.getApiKey();
        }
        Event eventInvoke = new MarshalledEventSource(file, apiKey, getLogger()).invoke();
        this.event = eventInvoke;
        return eventInvoke;
    }

    private final Logger getLogger() {
        return this.config.getLogger();
    }

    public static /* synthetic */ EventPayload trimToSize$default(EventPayload eventPayload, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = DEFAULT_MAX_PAYLOAD_SIZE;
        }
        return eventPayload.trimToSize(i10);
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final Set<ErrorType> getErrorTypes$bugsnag_android_core_release() {
        EventInternal impl;
        Event event = this.event;
        Set<ErrorType> errorTypesFromStackframes$bugsnag_android_core_release = (event == null || (impl = event.getImpl()) == null) ? null : impl.getErrorTypesFromStackframes$bugsnag_android_core_release();
        if (errorTypesFromStackframes$bugsnag_android_core_release != null) {
            return errorTypesFromStackframes$bugsnag_android_core_release;
        }
        File file = this.eventFile;
        Set<ErrorType> errorTypes = file != null ? EventFilenameInfo.INSTANCE.fromFile(file, this.config).getErrorTypes() : null;
        return errorTypes == null ? Q.d() : errorTypes;
    }

    public final Event getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: getEventFile$bugsnag_android_core_release, reason: from getter */
    public final File getEventFile() {
        return this.eventFile;
    }

    @Override // com.bugsnag.android.Deliverable
    public String getIntegrityToken() {
        return Deliverable.DefaultImpls.getIntegrityToken(this);
    }

    /* JADX INFO: renamed from: getNotifier$bugsnag_android_core_release, reason: from getter */
    public final Notifier getNotifier() {
        return this.notifier;
    }

    public final byte[] rebuildPayloadCache$bugsnag_android_core_release() {
        this.cachedBytes = null;
        return toByteArray();
    }

    public final void setApiKey(String str) {
        this.apiKey = str;
    }

    public final void setEvent$bugsnag_android_core_release(Event event) {
        this.event = event;
    }

    @Override // com.bugsnag.android.Deliverable
    public byte[] toByteArray() throws IOException {
        byte[] bArr = this.cachedBytes;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArrSerialize = JsonHelper.INSTANCE.serialize((JsonStream.Streamable) this);
        this.cachedBytes = bArrSerialize;
        return bArrSerialize;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream writer) throws Throwable {
        writer.beginObject();
        writer.name("apiKey").value(this.apiKey);
        writer.name("payloadVersion").value("4.0");
        writer.name("notifier").value(this.notifier);
        writer.name("events").beginArray();
        Event event = this.event;
        if (event != null) {
            writer.value(event);
        } else {
            File file = this.eventFile;
            if (file != null) {
                writer.value((Object) file);
            }
        }
        writer.endArray();
        writer.endObject();
    }

    public final EventPayload trimToSize() {
        return trimToSize$default(this, 0, 1, null);
    }

    public EventPayload(String str, Notifier notifier, ImmutableConfig immutableConfig) {
        this(str, null, null, notifier, immutableConfig, 6, null);
    }

    public final EventPayload trimToSize(int maxSizeBytes) {
        if (toByteArray().length <= maxSizeBytes) {
            return this;
        }
        Event eventDecodedEvent = decodedEvent();
        TrimMetrics trimMetricsTrimMetadataStringsTo = eventDecodedEvent.getImpl().trimMetadataStringsTo(this.config.getMaxStringValueLength());
        eventDecodedEvent.getImpl().getInternalMetrics().setMetadataTrimMetrics(trimMetricsTrimMetadataStringsTo.getItemsTrimmed(), trimMetricsTrimMetadataStringsTo.getDataTrimmed());
        byte[] bArrRebuildPayloadCache$bugsnag_android_core_release = rebuildPayloadCache$bugsnag_android_core_release();
        if (bArrRebuildPayloadCache$bugsnag_android_core_release.length <= maxSizeBytes) {
            return this;
        }
        TrimMetrics trimMetricsTrimBreadcrumbsBy = eventDecodedEvent.getImpl().trimBreadcrumbsBy(bArrRebuildPayloadCache$bugsnag_android_core_release.length - maxSizeBytes);
        eventDecodedEvent.getImpl().getInternalMetrics().setBreadcrumbTrimMetrics(trimMetricsTrimBreadcrumbsBy.getItemsTrimmed(), trimMetricsTrimBreadcrumbsBy.getDataTrimmed());
        rebuildPayloadCache$bugsnag_android_core_release();
        return this;
    }

    public EventPayload(String str, Event event, File file, Notifier notifier, ImmutableConfig immutableConfig) {
        this.apiKey = str;
        this.config = immutableConfig;
        this.event = event;
        this.eventFile = file;
        Notifier notifier2 = new Notifier(notifier.getName(), notifier.getVersion(), notifier.getUrl());
        notifier2.setDependencies(C3181o.R0(notifier.getDependencies()));
        E e10 = E.f45250a;
        this.notifier = notifier2;
    }

    public /* synthetic */ EventPayload(String str, Event event, File file, Notifier notifier, ImmutableConfig immutableConfig, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : event, (i10 & 4) != 0 ? null : file, notifier, immutableConfig);
    }
}
