package M7;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: M7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0852b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f5924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f5925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f5926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f5927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f5929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f5930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f5931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p168k8.a f5932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f5933j;

    /* JADX INFO: renamed from: M7.b$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f5934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p145j0.b f5935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f5936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f5937d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p168k8.a f5938e = p168k8.a.f38135C;

        public C0852b a() {
            return new C0852b(this.f5934a, this.f5935b, null, 0, null, this.f5936c, this.f5937d, this.f5938e, false);
        }

        public a b(String str) {
            this.f5936c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f5935b == null) {
                this.f5935b = new p145j0.b();
            }
            this.f5935b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f5934a = account;
            return this;
        }

        public final a e(String str) {
            this.f5937d = str;
            return this;
        }
    }

    public C0852b(Account account, Set set, Map map, int i10, View view, String str, String str2, p168k8.a aVar, boolean z10) {
        this.f5924a = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f5925b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f5927d = map;
        this.f5929f = view;
        this.f5928e = i10;
        this.f5930g = str;
        this.f5931h = str2;
        this.f5932i = aVar == null ? p168k8.a.f38135C : aVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((u) it.next()).f5977a);
        }
        this.f5926c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f5924a;
    }

    @Deprecated
    public String b() {
        Account account = this.f5924a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Account c() {
        Account account = this.f5924a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set<Scope> d() {
        return this.f5926c;
    }

    public Set<Scope> e(L7.a<?> aVar) {
        u uVar = (u) this.f5927d.get(aVar);
        if (uVar == null || uVar.f5977a.isEmpty()) {
            return this.f5925b;
        }
        HashSet hashSet = new HashSet(this.f5925b);
        hashSet.addAll(uVar.f5977a);
        return hashSet;
    }

    public String f() {
        return this.f5930g;
    }

    public Set<Scope> g() {
        return this.f5925b;
    }

    public final p168k8.a h() {
        return this.f5932i;
    }

    public final Integer i() {
        return this.f5933j;
    }

    public final String j() {
        return this.f5931h;
    }

    public final void k(Integer num) {
        this.f5933j = num;
    }
}
