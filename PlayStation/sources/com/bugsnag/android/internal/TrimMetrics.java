package com.bugsnag.android.internal;

import app.notifee.core.event.BlockStateEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: InternalMetrics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bugsnag/android/internal/TrimMetrics;", "", "itemsTrimmed", "", "dataTrimmed", "(II)V", "getDataTrimmed", "()I", "getItemsTrimmed", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final /* data */ class TrimMetrics {
    private final int dataTrimmed;
    private final int itemsTrimmed;

    public TrimMetrics(int i10, int i11) {
        this.itemsTrimmed = i10;
        this.dataTrimmed = i11;
    }

    public static /* synthetic */ TrimMetrics copy$default(TrimMetrics trimMetrics, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = trimMetrics.itemsTrimmed;
        }
        if ((i12 & 2) != 0) {
            i11 = trimMetrics.dataTrimmed;
        }
        return trimMetrics.copy(i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getItemsTrimmed() {
        return this.itemsTrimmed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDataTrimmed() {
        return this.dataTrimmed;
    }

    public final TrimMetrics copy(int itemsTrimmed, int dataTrimmed) {
        return new TrimMetrics(itemsTrimmed, dataTrimmed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrimMetrics)) {
            return false;
        }
        TrimMetrics trimMetrics = (TrimMetrics) other;
        return this.itemsTrimmed == trimMetrics.itemsTrimmed && this.dataTrimmed == trimMetrics.dataTrimmed;
    }

    public final int getDataTrimmed() {
        return this.dataTrimmed;
    }

    public final int getItemsTrimmed() {
        return this.itemsTrimmed;
    }

    public int hashCode() {
        return (Integer.hashCode(this.itemsTrimmed) * 31) + Integer.hashCode(this.dataTrimmed);
    }

    public String toString() {
        return "TrimMetrics(itemsTrimmed=" + this.itemsTrimmed + ", dataTrimmed=" + this.dataTrimmed + ')';
    }
}
