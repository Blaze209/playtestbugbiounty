package p279s;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: InputConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f45897a;

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputConfiguration f45898a;

        a(Object obj) {
            this.f45898a = (InputConfiguration) obj;
        }

        @Override // s.j.c
        public Object a() {
            return this.f45898a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f45898a, ((c) obj).a());
            }
            return false;
        }

        public int hashCode() {
            return this.f45898a.hashCode();
        }

        public String toString() {
            return this.f45898a.toString();
        }
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private static final class b extends a {
        b(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: compiled from: InputConfigurationCompat.java */
    private interface c {
        Object a();
    }

    private j(c cVar) {
        this.f45897a = cVar;
    }

    public static j b(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new j(new b(obj)) : new j(new a(obj));
    }

    public Object a() {
        return this.f45897a.a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f45897a.equals(((j) obj).f45897a);
        }
        return false;
    }

    public int hashCode() {
        return this.f45897a.hashCode();
    }

    public String toString() {
        return this.f45897a.toString();
    }
}
