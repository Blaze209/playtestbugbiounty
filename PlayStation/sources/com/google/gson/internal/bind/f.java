package com.google.gson.internal.bind;

import com.google.gson.p;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: JsonTreeWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends B9.c {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final Writer f28948K = new a();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final p f28949L = new p("closed");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final List<com.google.gson.k> f28950H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private String f28951I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.google.gson.k f28952J;

    /* JADX INFO: compiled from: JsonTreeWriter.java */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public f() {
        super(f28948K);
        this.f28950H = new ArrayList();
        this.f28952J = com.google.gson.m.f29085q;
    }

    private com.google.gson.k P1() {
        List<com.google.gson.k> list = this.f28950H;
        return list.get(list.size() - 1);
    }

    private void Q1(com.google.gson.k kVar) {
        if (this.f28951I != null) {
            if (!kVar.n() || S()) {
                ((com.google.gson.n) P1()).q(this.f28951I, kVar);
            }
            this.f28951I = null;
            return;
        }
        if (this.f28950H.isEmpty()) {
            this.f28952J = kVar;
            return;
        }
        com.google.gson.k kVarP1 = P1();
        if (!(kVarP1 instanceof com.google.gson.h)) {
            throw new IllegalStateException();
        }
        ((com.google.gson.h) kVarP1).q(kVar);
    }

    @Override // B9.c
    public B9.c D() {
        if (this.f28950H.isEmpty() || this.f28951I != null) {
            throw new IllegalStateException();
        }
        if (!(P1() instanceof com.google.gson.h)) {
            throw new IllegalStateException();
        }
        List<com.google.gson.k> list = this.f28950H;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // B9.c
    public B9.c I() {
        if (this.f28950H.isEmpty() || this.f28951I != null) {
            throw new IllegalStateException();
        }
        if (!(P1() instanceof com.google.gson.n)) {
            throw new IllegalStateException();
        }
        List<com.google.gson.k> list = this.f28950H;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // B9.c
    public B9.c J1(Boolean bool) {
        if (bool == null) {
            return v0();
        }
        Q1(new p(bool));
        return this;
    }

    @Override // B9.c
    public B9.c K1(Number number) {
        if (number == null) {
            return v0();
        }
        if (!e0()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        Q1(new p(number));
        return this;
    }

    @Override // B9.c
    public B9.c L1(String str) {
        if (str == null) {
            return v0();
        }
        Q1(new p(str));
        return this;
    }

    @Override // B9.c
    public B9.c M1(boolean z10) {
        Q1(new p(Boolean.valueOf(z10)));
        return this;
    }

    public com.google.gson.k O1() {
        if (this.f28950H.isEmpty()) {
            return this.f28952J;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f28950H);
    }

    @Override // B9.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f28950H.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f28950H.add(f28949L);
    }

    @Override // B9.c
    public B9.c j0(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f28950H.isEmpty() || this.f28951I != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if (!(P1() instanceof com.google.gson.n)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f28951I = str;
        return this;
    }

    @Override // B9.c
    public B9.c p() {
        com.google.gson.h hVar = new com.google.gson.h();
        Q1(hVar);
        this.f28950H.add(hVar);
        return this;
    }

    @Override // B9.c
    public B9.c t() {
        com.google.gson.n nVar = new com.google.gson.n();
        Q1(nVar);
        this.f28950H.add(nVar);
        return this;
    }

    @Override // B9.c
    public B9.c u1(double d10) {
        if (e0() || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            Q1(new p(Double.valueOf(d10)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
    }

    @Override // B9.c
    public B9.c v0() {
        Q1(com.google.gson.m.f29085q);
        return this;
    }

    @Override // B9.c
    public B9.c w1(long j10) {
        Q1(new p(Long.valueOf(j10)));
        return this;
    }

    @Override // B9.c, java.io.Flushable
    public void flush() {
    }
}
