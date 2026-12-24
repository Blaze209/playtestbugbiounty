package p354x;

import A.W;
import A.Y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CaptureBundles.java */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: compiled from: CaptureBundles.java */
    static final class a implements W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Y> f48417a;

        a(List<Y> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f48417a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // A.W
        public List<Y> a() {
            return this.f48417a;
        }
    }

    static W a(Y... yArr) {
        return new a(Arrays.asList(yArr));
    }

    public static W b() {
        return a(new Y.a());
    }
}
