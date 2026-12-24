package p354x;

import L.S;
import L.Z;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import p340w0.a;

/* JADX INFO: renamed from: x.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraEffect.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3243k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<Integer> f48600h = Arrays.asList(1, 2, 3, 7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f48604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z0 f48605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC3228c0 f48606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<Throwable> f48607g;

    public S a() {
        return new Z(this);
    }

    public a<Throwable> b() {
        return this.f48607g;
    }

    public Executor c() {
        return this.f48604d;
    }

    public InterfaceC3228c0 d() {
        return this.f48606f;
    }

    public int e() {
        return this.f48602b;
    }

    public z0 f() {
        return this.f48605e;
    }

    public int g() {
        return this.f48601a;
    }

    public int h() {
        return this.f48603c;
    }
}
