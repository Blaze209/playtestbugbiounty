package M5;

import L4.k;
import L4.p;
import O5.j;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ProgressiveJpegParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final O4.a f5899h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5894c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5893b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5895d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5897f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5896e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5892a = 0;

    public g(O4.a aVar) {
        this.f5899h = (O4.a) k.g(aVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    private boolean a(InputStream inputStream) throws X {
        int i10;
        int i11 = this.f5896e;
        while (this.f5892a != 6 && (i10 = inputStream.read()) != -1) {
            try {
                int i12 = this.f5894c;
                this.f5894c = i12 + 1;
                if (this.f5898g) {
                    this.f5892a = 6;
                    this.f5898g = false;
                    return false;
                }
                int i13 = this.f5892a;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                if (i13 == 4) {
                                    this.f5892a = 5;
                                } else if (i13 != 5) {
                                    k.i(false);
                                } else {
                                    int i14 = ((this.f5893b << 8) + i10) - 2;
                                    T4.d.a(inputStream, i14);
                                    this.f5894c += i14;
                                    this.f5892a = 2;
                                }
                            } else if (i10 == 255) {
                                this.f5892a = 3;
                            } else if (i10 == 0) {
                                this.f5892a = 2;
                            } else if (i10 == 217) {
                                this.f5898g = true;
                                f(i12 - 1);
                                this.f5892a = 2;
                            } else {
                                if (i10 == 218) {
                                    f(i12 - 1);
                                }
                                if (b(i10)) {
                                    this.f5892a = 4;
                                } else {
                                    this.f5892a = 2;
                                }
                            }
                        } else if (i10 == 255) {
                            this.f5892a = 3;
                        }
                    } else if (i10 == 216) {
                        this.f5892a = 2;
                    } else {
                        this.f5892a = 6;
                    }
                } else if (i10 == 255) {
                    this.f5892a = 1;
                } else {
                    this.f5892a = 6;
                }
                this.f5893b = i10;
            } catch (IOException e10) {
                p.a(e10);
            }
        }
        return (this.f5892a == 6 || this.f5896e == i11) ? false : true;
    }

    private static boolean b(int i10) {
        if (i10 == 1) {
            return false;
        }
        return ((i10 >= 208 && i10 <= 215) || i10 == 217 || i10 == 216) ? false : true;
    }

    private void f(int i10) {
        int i11 = this.f5895d;
        if (i11 > 0) {
            this.f5897f = i10;
        }
        this.f5895d = i11 + 1;
        this.f5896e = i11;
    }

    public int c() {
        return this.f5897f;
    }

    public int d() {
        return this.f5896e;
    }

    public boolean e() {
        return this.f5898g;
    }

    public boolean g(j jVar) {
        if (this.f5892a == 6 || jVar.j0() <= this.f5894c) {
            return false;
        }
        O4.g gVar = new O4.g(jVar.e0(), this.f5899h.get(16384), this.f5899h);
        try {
            T4.d.a(gVar, this.f5894c);
            return a(gVar);
        } catch (IOException e10) {
            p.a(e10);
            return false;
        } finally {
            L4.b.b(gVar);
        }
    }
}
