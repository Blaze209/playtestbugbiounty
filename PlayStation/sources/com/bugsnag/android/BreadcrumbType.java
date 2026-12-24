package com.bugsnag.android;

import app.notifee.core.event.BlockStateEvent;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BreadcrumbType.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/bugsnag/android/BreadcrumbType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "ERROR", "LOG", "MANUAL", "NAVIGATION", "PROCESS", "REQUEST", "STATE", "USER", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public enum BreadcrumbType {
    ERROR("error"),
    LOG("log"),
    MANUAL("manual"),
    NAVIGATION("navigation"),
    PROCESS("process"),
    REQUEST("request"),
    STATE("state"),
    USER("user");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String type;

    /* JADX INFO: compiled from: BreadcrumbType.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/bugsnag/android/BreadcrumbType$Companion;", "", "()V", "fromDescriptor", "Lcom/bugsnag/android/BreadcrumbType;", "type", "", "fromDescriptor$bugsnag_android_core_release", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BreadcrumbType fromDescriptor$bugsnag_android_core_release(String type) {
            BreadcrumbType breadcrumbType = null;
            boolean z10 = false;
            for (BreadcrumbType breadcrumbType2 : BreadcrumbType.valuesCustom()) {
                if (kotlin.jvm.internal.l.c(breadcrumbType2.type, type)) {
                    if (z10) {
                        return null;
                    }
                    z10 = true;
                    breadcrumbType = breadcrumbType2;
                }
            }
            if (z10) {
                return breadcrumbType;
            }
            return null;
        }

        private Companion() {
        }
    }

    BreadcrumbType(String str) {
        this.type = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static BreadcrumbType[] valuesCustom() {
        BreadcrumbType[] breadcrumbTypeArrValuesCustom = values();
        return (BreadcrumbType[]) Arrays.copyOf(breadcrumbTypeArrValuesCustom, breadcrumbTypeArrValuesCustom.length);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }
}
