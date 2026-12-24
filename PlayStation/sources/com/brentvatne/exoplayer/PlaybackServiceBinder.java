package com.brentvatne.exoplayer;

import android.os.Binder;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoPlaybackService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/brentvatne/exoplayer/PlaybackServiceBinder;", "Landroid/os/Binder;", "Lcom/brentvatne/exoplayer/W;", "service", "<init>", "(Lcom/brentvatne/exoplayer/W;)V", "q", "Lcom/brentvatne/exoplayer/W;", "a", "()Lcom/brentvatne/exoplayer/W;", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlaybackServiceBinder extends Binder {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final W service;

    public PlaybackServiceBinder(W service) {
        kotlin.jvm.internal.l.g(service, "service");
        this.service = service;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final W getService() {
        return this.service;
    }
}
