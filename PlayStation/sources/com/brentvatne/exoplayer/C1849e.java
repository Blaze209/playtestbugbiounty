package com.brentvatne.exoplayer;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConfigurationUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/brentvatne/exoplayer/e;", "", "<init>", "()V", "LO3/b;", "bufferConfig", "LZ0/A$g$a;", "b", "(LO3/b;)LZ0/A$g$a;", "LO3/i$b;", "metadata", "LZ0/G;", "a", "(LO3/i$b;)LZ0/G;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1849e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1849e f23158a = new C1849e();

    private C1849e() {
    }

    public static final Z0.G a(O3.i.b metadata) {
        if (metadata != null) {
            return new Z0.G.b().o0(metadata.getTitle()).n0(metadata.getSubtitle()).V(metadata.getDescription()).P(metadata.getArtist()).R(metadata.getImageUri()).I();
        }
        return null;
    }

    public static final Z0.A.g.a b(O3.b bufferConfig) {
        kotlin.jvm.internal.l.g(bufferConfig, "bufferConfig");
        Z0.A.g.a aVar = new Z0.A.g.a();
        O3.b.C0094b live = bufferConfig.getLive();
        if (bufferConfig.getLive().getMaxOffsetMs() >= 0) {
            aVar.g(live.getMaxOffsetMs());
        }
        if (bufferConfig.getLive().getMaxPlaybackSpeed() >= 0.0f) {
            aVar.h(live.getMaxPlaybackSpeed());
        }
        if (bufferConfig.getLive().getTargetOffsetMs() >= 0) {
            aVar.k(live.getTargetOffsetMs());
        }
        if (bufferConfig.getLive().getMinOffsetMs() >= 0) {
            aVar.i(live.getMinOffsetMs());
        }
        if (bufferConfig.getLive().getMinPlaybackSpeed() >= 0.0f) {
            aVar.j(live.getMinPlaybackSpeed());
        }
        return aVar;
    }
}
