package com.bumptech.glide.request;

/* JADX INFO: compiled from: RequestCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: compiled from: RequestCoordinator.java */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f23369q;

        a(boolean z10) {
            this.f23369q = z10;
        }

        boolean b() {
            return this.f23369q;
        }
    }

    boolean b();

    void c(d dVar);

    e d();

    boolean f(d dVar);

    boolean h(d dVar);

    void j(d dVar);

    boolean l(d dVar);
}
