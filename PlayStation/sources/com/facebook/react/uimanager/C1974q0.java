package com.facebook.react.uimanager;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.react.uimanager.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactRootViewTagGenerator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/q0;", "", "<init>", "()V", "", "a", "()I", "b", "I", "nextRootViewTag", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1974q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1974q0 f25569a = new C1974q0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static int nextRootViewTag = 1;

    private C1974q0() {
    }

    public static final synchronized int a() {
        int i10;
        i10 = nextRootViewTag;
        nextRootViewTag = i10 + 10;
        return i10;
    }
}
