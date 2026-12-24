package com.facebook.react.views.view;

import kotlin.Metadata;

/* JADX INFO: compiled from: ColorUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0007\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\f¨\u0006\r"}, d2 = {"Lcom/facebook/react/views/view/d;", "", "<init>", "()V", "", "r", "g", "b", "a", "", "(DDDD)I", "value", "(D)I", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26085a = new d();

    private d() {
    }

    private final int a(double value) {
        return Math.max(0, Math.min(255, Hc.a.b(value)));
    }

    public static final int b(double r10, double g10, double b10, double a10) {
        d dVar = f26085a;
        return (dVar.a(r10) << 16) | (dVar.a(a10 * ((double) 255)) << 24) | (dVar.a(g10) << 8) | dVar.a(b10);
    }
}
