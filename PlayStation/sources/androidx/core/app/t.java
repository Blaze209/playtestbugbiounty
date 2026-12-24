package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: compiled from: Person.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f16078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f16079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f16080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f16081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f16082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f16083f;

    /* JADX INFO: compiled from: Person.java */
    static class a {
        static t a(Person person) {
            return new b().f(person.getName()).c(person.getIcon() != null ? IconCompat.b(person.getIcon()) : null).g(person.getUri()).e(person.getKey()).b(person.isBot()).d(person.isImportant()).a();
        }

        static Person b(t tVar) {
            return new Person.Builder().setName(tVar.c()).setIcon(tVar.a() != null ? tVar.a().w() : null).setUri(tVar.d()).setKey(tVar.b()).setBot(tVar.e()).setImportant(tVar.f()).build();
        }
    }

    /* JADX INFO: compiled from: Person.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f16084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IconCompat f16085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f16086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f16087d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f16088e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f16089f;

        public t a() {
            return new t(this);
        }

        public b b(boolean z10) {
            this.f16088e = z10;
            return this;
        }

        public b c(IconCompat iconCompat) {
            this.f16085b = iconCompat;
            return this;
        }

        public b d(boolean z10) {
            this.f16089f = z10;
            return this;
        }

        public b e(String str) {
            this.f16087d = str;
            return this;
        }

        public b f(CharSequence charSequence) {
            this.f16084a = charSequence;
            return this;
        }

        public b g(String str) {
            this.f16086c = str;
            return this;
        }
    }

    t(b bVar) {
        this.f16078a = bVar.f16084a;
        this.f16079b = bVar.f16085b;
        this.f16080c = bVar.f16086c;
        this.f16081d = bVar.f16087d;
        this.f16082e = bVar.f16088e;
        this.f16083f = bVar.f16089f;
    }

    public IconCompat a() {
        return this.f16079b;
    }

    public String b() {
        return this.f16081d;
    }

    public CharSequence c() {
        return this.f16078a;
    }

    public String d() {
        return this.f16080c;
    }

    public boolean e() {
        return this.f16082e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        String strB = b();
        String strB2 = tVar.b();
        if (strB == null && strB2 == null) {
            return Objects.equals(Objects.toString(c()), Objects.toString(tVar.c())) && Objects.equals(d(), tVar.d()) && Boolean.valueOf(e()).equals(Boolean.valueOf(tVar.e())) && Boolean.valueOf(f()).equals(Boolean.valueOf(tVar.f()));
        }
        return Objects.equals(strB, strB2);
    }

    public boolean f() {
        return this.f16083f;
    }

    public String g() {
        String str = this.f16080c;
        if (str != null) {
            return str;
        }
        if (this.f16078a == null) {
            return "";
        }
        return "name:" + ((Object) this.f16078a);
    }

    public Person h() {
        return a.b(this);
    }

    public int hashCode() {
        String strB = b();
        return strB != null ? strB.hashCode() : Objects.hash(c(), d(), Boolean.valueOf(e()), Boolean.valueOf(f()));
    }

    public Bundle i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f16078a);
        IconCompat iconCompat = this.f16079b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.v() : null);
        bundle.putString("uri", this.f16080c);
        bundle.putString("key", this.f16081d);
        bundle.putBoolean("isBot", this.f16082e);
        bundle.putBoolean("isImportant", this.f16083f);
        return bundle;
    }
}
