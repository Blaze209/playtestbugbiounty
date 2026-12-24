package Oa;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;
import p079eb.k;
import p079eb.m;
import p079eb.o;
import p079eb.p;

/* JADX INFO: compiled from: SsoClientContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Xa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f6668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6669b;

    /* JADX INFO: renamed from: Oa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsoClientContext.java */
    static final class C0096a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<String> f6670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0097a f6671b;

        /* JADX INFO: renamed from: Oa.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SsoClientContext.java */
        private static final class C0097a implements p079eb.a {
            private C0097a() {
            }

            @Override // p079eb.a
            public void a(String str, Map<String, Object> map) {
            }

            @Override // p079eb.a
            public void b(String str, Map<String, Object> map) {
            }
        }

        public C0096a(Context context) {
            HashSet hashSet = new HashSet();
            this.f6670a = hashSet;
            this.f6671b = new C0097a();
            hashSet.add("AC8E2694519FD54D3A3F92086B629DCA8FDFFE89");
        }

        @Override // p079eb.k
        public p079eb.a a() {
            return this.f6671b;
        }

        @Override // p079eb.k
        public String c() {
            return super.c();
        }

        @Override // p079eb.k
        public SSLSocketFactory d(String str) {
            return null;
        }

        @Override // p079eb.k
        public Set<String> g() {
            HashSet hashSet = new HashSet();
            hashSet.addAll(this.f6670a);
            return hashSet;
        }
    }

    public a(Context context, String str) {
        f(str);
        this.f6668a = new C0096a(context);
    }

    @Override // Xa.a
    public List<o> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o(p.SSO_SERVICE));
        return arrayList;
    }

    @Override // Xa.a
    public Fb.a b() {
        return null;
    }

    @Override // Xa.a
    public String c() {
        return this.f6669b;
    }

    @Override // Xa.a
    public k d() {
        return this.f6668a;
    }

    @Override // Xa.a
    public void f(String str) {
        this.f6669b = str;
    }

    @Override // p079eb.j
    public void e(m.a aVar, Bundle bundle) {
    }
}
