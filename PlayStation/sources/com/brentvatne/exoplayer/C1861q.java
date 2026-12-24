package com.brentvatne.exoplayer;

import android.content.Context;
import android.content.ContextWrapper;
import kotlin.Metadata;
import p002a.ActivityC1291j;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PictureInPictureUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/content/Context;", "La/j;", "a", "(Landroid/content/Context;)La/j;", "react-native-video_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1861q {
    public static final ActivityC1291j a(Context context) {
        kotlin.jvm.internal.l.g(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof ActivityC1291j) {
                return (ActivityC1291j) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        throw new IllegalStateException("Picture in picture should be called in the context of an Activity");
    }
}
