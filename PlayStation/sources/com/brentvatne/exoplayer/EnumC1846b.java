package com.brentvatne.exoplayer;

import android.annotation.SuppressLint;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioOutput.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/brentvatne/exoplayer/b;", "", "", "outputName", "", "streamType", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "q", "Ljava/lang/String;", "u", "I", "e", "()I", "v", "a", "w", "x", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"InlinedApi"})
public enum EnumC1846b {
    SPEAKER("speaker", 3),
    EARPIECE("earpiece", 0);


    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String outputName;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final int streamType;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f23152z = p382yc.a.a(b());

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AudioOutput.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/brentvatne/exoplayer/b$a;", "", "<init>", "()V", "", "name", "Lcom/brentvatne/exoplayer/b;", "a", "(Ljava/lang/String;)Lcom/brentvatne/exoplayer/b;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC1846b a(String name) {
            kotlin.jvm.internal.l.g(name, "name");
            for (EnumC1846b enumC1846b : EnumC1846b.values()) {
                if (Zd.l.t(enumC1846b.outputName, name, true)) {
                    return enumC1846b;
                }
            }
            return EnumC1846b.SPEAKER;
        }

        private Companion() {
        }
    }

    EnumC1846b(String str, int i10) {
        this.outputName = str;
        this.streamType = i10;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getStreamType() {
        return this.streamType;
    }

    @Override // java.lang.Enum
    public String toString() {
        return EnumC1846b.class.getSimpleName() + "(" + this.outputName + ", " + this.streamType + ")";
    }
}
