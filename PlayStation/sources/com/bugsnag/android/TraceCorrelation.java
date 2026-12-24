package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: TraceCorrelation.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\t\u001a\u00020\b*\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0014¨\u0006%"}, d2 = {"Lcom/bugsnag/android/TraceCorrelation;", "Lcom/bugsnag/android/JsonStream$Streamable;", "Ljava/util/UUID;", "traceId", "", "spanId", "<init>", "(Ljava/util/UUID;J)V", "", "toHexString", "(Ljava/util/UUID;)Ljava/lang/String;", "(J)Ljava/lang/String;", "Lcom/bugsnag/android/JsonStream;", "writer", "Lqc/E;", "toStream", "(Lcom/bugsnag/android/JsonStream;)V", "component1", "()Ljava/util/UUID;", "component2", "()J", "copy", "(Ljava/util/UUID;J)Lcom/bugsnag/android/TraceCorrelation;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/UUID;", "getTraceId", "J", "getSpanId", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final /* data */ class TraceCorrelation implements JsonStream.Streamable {
    private final long spanId;
    private final UUID traceId;

    public TraceCorrelation(UUID uuid, long j10) {
        this.traceId = uuid;
        this.spanId = j10;
    }

    public static /* synthetic */ TraceCorrelation copy$default(TraceCorrelation traceCorrelation, UUID uuid, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uuid = traceCorrelation.traceId;
        }
        if ((i10 & 2) != 0) {
            j10 = traceCorrelation.spanId;
        }
        return traceCorrelation.copy(uuid, j10);
    }

    private final String toHexString(UUID uuid) {
        String str = String.format("%016x%016x", Arrays.copyOf(new Object[]{Long.valueOf(uuid.getMostSignificantBits()), Long.valueOf(uuid.getLeastSignificantBits())}, 2));
        kotlin.jvm.internal.l.f(str, "java.lang.String.format(this, *args)");
        return str;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getTraceId() {
        return this.traceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSpanId() {
        return this.spanId;
    }

    public final TraceCorrelation copy(UUID traceId, long spanId) {
        return new TraceCorrelation(traceId, spanId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TraceCorrelation)) {
            return false;
        }
        TraceCorrelation traceCorrelation = (TraceCorrelation) other;
        return kotlin.jvm.internal.l.c(this.traceId, traceCorrelation.traceId) && this.spanId == traceCorrelation.spanId;
    }

    public final long getSpanId() {
        return this.spanId;
    }

    public final UUID getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        return (this.traceId.hashCode() * 31) + Long.hashCode(this.spanId);
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public void toStream(JsonStream writer) throws IOException {
        writer.beginObject().name("traceId").value(toHexString(this.traceId)).name("spanId").value(toHexString(this.spanId));
        writer.endObject();
    }

    public String toString() {
        return "TraceCorrelation(traceId=" + this.traceId + ", spanId=" + this.spanId + ')';
    }

    private final String toHexString(long j10) {
        String str = String.format("%016x", Arrays.copyOf(new Object[]{Long.valueOf(j10)}, 1));
        kotlin.jvm.internal.l.f(str, "java.lang.String.format(this, *args)");
        return str;
    }
}
