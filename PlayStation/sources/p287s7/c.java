package p287s7;

import B7.a;
import android.content.Context;

/* JADX INFO: compiled from: AutoValue_CreationContext.java */
/* JADX INFO: loaded from: classes2.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f46180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f46181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f46182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f46183d;

    c(Context context, a aVar, a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f46180a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f46181b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f46182c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f46183d = str;
    }

    @Override // p287s7.h
    public Context b() {
        return this.f46180a;
    }

    @Override // p287s7.h
    public String c() {
        return this.f46183d;
    }

    @Override // p287s7.h
    public a d() {
        return this.f46182c;
    }

    @Override // p287s7.h
    public a e() {
        return this.f46181b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f46180a.equals(hVar.b()) && this.f46181b.equals(hVar.e()) && this.f46182c.equals(hVar.d()) && this.f46183d.equals(hVar.c());
    }

    public int hashCode() {
        return ((((((this.f46180a.hashCode() ^ 1000003) * 1000003) ^ this.f46181b.hashCode()) * 1000003) ^ this.f46182c.hashCode()) * 1000003) ^ this.f46183d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f46180a + ", wallClock=" + this.f46181b + ", monotonicClock=" + this.f46182c + ", backendName=" + this.f46183d + "}";
    }
}
