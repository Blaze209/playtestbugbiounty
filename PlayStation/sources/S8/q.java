package S8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S8.c f7966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f7968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7969d;

    /* JADX INFO: compiled from: Splitter.java */
    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ S8.c f7970a;

        /* JADX INFO: renamed from: S8.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Splitter.java */
        class C0119a extends b {
            C0119a(q qVar, CharSequence charSequence) {
                super(qVar, charSequence);
            }

            @Override // S8.q.b
            int f(int i10) {
                return i10 + 1;
            }

            @Override // S8.q.b
            int g(int i10) {
                return a.this.f7970a.c(this.f7972v, i10);
            }
        }

        a(S8.c cVar) {
            this.f7970a = cVar;
        }

        @Override // S8.q.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(q qVar, CharSequence charSequence) {
            return new C0119a(qVar, charSequence);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    private static abstract class b extends S8.a<String> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final CharSequence f7972v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final S8.c f7973w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final boolean f7974x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f7975y = 0;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f7976z;

        protected b(q qVar, CharSequence charSequence) {
            this.f7973w = qVar.f7966a;
            this.f7974x = qVar.f7967b;
            this.f7976z = qVar.f7969d;
            this.f7972v = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // S8.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String a() {
            int i10 = this.f7975y;
            while (true) {
                int i11 = this.f7975y;
                if (i11 == -1) {
                    return c();
                }
                int iG = g(i11);
                if (iG == -1) {
                    iG = this.f7972v.length();
                    this.f7975y = -1;
                } else {
                    this.f7975y = f(iG);
                }
                int i12 = this.f7975y;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f7975y = i13;
                    if (i13 > this.f7972v.length()) {
                        this.f7975y = -1;
                    }
                } else {
                    while (i10 < iG && this.f7973w.e(this.f7972v.charAt(i10))) {
                        i10++;
                    }
                    while (iG > i10 && this.f7973w.e(this.f7972v.charAt(iG - 1))) {
                        iG--;
                    }
                    if (!this.f7974x || i10 != iG) {
                        int i14 = this.f7976z;
                        if (i14 == 1) {
                            iG = this.f7972v.length();
                            this.f7975y = -1;
                            while (iG > i10 && this.f7973w.e(this.f7972v.charAt(iG - 1))) {
                                iG--;
                            }
                        } else {
                            this.f7976z = i14 - 1;
                        }
                        return this.f7972v.subSequence(i10, iG).toString();
                    }
                    i10 = this.f7975y;
                }
            }
        }

        abstract int f(int i10);

        abstract int g(int i10);
    }

    /* JADX INFO: compiled from: Splitter.java */
    private interface c {
        Iterator<String> a(q qVar, CharSequence charSequence);
    }

    private q(c cVar) {
        this(cVar, false, S8.c.f(), Integer.MAX_VALUE);
    }

    public static q d(char c10) {
        return e(S8.c.d(c10));
    }

    public static q e(S8.c cVar) {
        n.j(cVar);
        return new q(new a(cVar));
    }

    private Iterator<String> g(CharSequence charSequence) {
        return this.f7968c.a(this, charSequence);
    }

    public List<String> f(CharSequence charSequence) {
        n.j(charSequence);
        Iterator<String> itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add(itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private q(c cVar, boolean z10, S8.c cVar2, int i10) {
        this.f7968c = cVar;
        this.f7967b = z10;
        this.f7966a = cVar2;
        this.f7969d = i10;
    }
}
