package com.facebook.react.devsupport;

import com.facebook.soloader.SoLoader;
import kotlin.Metadata;

/* JADX INFO: compiled from: DevSupportSoLoader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/facebook/react/devsupport/A;", "", "<init>", "()V", "Lqc/E;", "a", "", "b", "Z", "didInit", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f24530a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static volatile boolean didInit;

    private A() {
    }

    public static final synchronized void a() {
        if (didInit) {
            return;
        }
        SoLoader.t("react_devsupportjni");
        didInit = true;
    }
}
