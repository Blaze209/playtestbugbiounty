package p203md;

import Dd.e;
import Lc.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p218nd.F;
import p262qc.E;
import p262qc.n;
import p262qc.t;
import p277rc.C3175i;
import p277rc.C3181o;
import p277rc.I;
import p277rc.IndexedValue;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Y> f40347a = new LinkedHashMap();

    /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f0 f40349b;

        /* JADX INFO: renamed from: md.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
        public final class C0453a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f40350a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f40351b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final List<n<String, j0>> f40352c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private n<String, j0> f40353d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ a f40354e;

            public C0453a(a aVar, String functionName, String str) {
                l.g(functionName, "functionName");
                this.f40354e = aVar;
                this.f40350a = functionName;
                this.f40351b = str;
                this.f40352c = new ArrayList();
                this.f40353d = t.a("V", null);
            }

            public final n<String, Y> a() {
                F f10 = F.f40920a;
                String strC = this.f40354e.c();
                String str = this.f40350a;
                List<n<String, j0>> list = this.f40352c;
                ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((n) it.next()).c());
                }
                String strL = f10.l(strC, f10.j(str, arrayList, this.f40353d.c()));
                j0 j0VarD = this.f40353d.d();
                List<n<String, j0>> list2 = this.f40352c;
                ArrayList arrayList2 = new ArrayList(C3181o.w(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((j0) ((n) it2.next()).d());
                }
                return t.a(strL, new Y(j0VarD, arrayList2, this.f40351b));
            }

            public final void b(String type, C2993h... qualifiers) {
                j0 j0Var;
                l.g(type, "type");
                l.g(qualifiers, "qualifiers");
                List<n<String, j0>> list = this.f40352c;
                if (qualifiers.length == 0) {
                    j0Var = null;
                } else {
                    Iterable<IndexedValue> iterableD0 = C3175i.D0(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(g.d(I.d(C3181o.w(iterableD0, 10)), 16));
                    for (IndexedValue indexedValue : iterableD0) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.c()), (C2993h) indexedValue.d());
                    }
                    j0Var = new j0(linkedHashMap);
                }
                list.add(t.a(type, j0Var));
            }

            public final void c(e type) {
                l.g(type, "type");
                String strF = type.f();
                l.f(strF, "getDesc(...)");
                this.f40353d = t.a(strF, null);
            }

            public final void d(String type, C2993h... qualifiers) {
                l.g(type, "type");
                l.g(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableD0 = C3175i.D0(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(g.d(I.d(C3181o.w(iterableD0, 10)), 16));
                for (IndexedValue indexedValue : iterableD0) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.c()), (C2993h) indexedValue.d());
                }
                this.f40353d = t.a(type, new j0(linkedHashMap));
            }
        }

        public a(f0 f0Var, String className) {
            l.g(className, "className");
            this.f40349b = f0Var;
            this.f40348a = className;
        }

        public static /* synthetic */ void b(a aVar, String str, String str2, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            aVar.a(str, str2, function1);
        }

        public final void a(String name, String str, Function1<? super C0453a, E> block) {
            l.g(name, "name");
            l.g(block, "block");
            Map map = this.f40349b.f40347a;
            C0453a c0453a = new C0453a(this, name, str);
            block.invoke(c0453a);
            n<String, Y> nVarA = c0453a.a();
            map.put(nVarA.c(), nVarA.d());
        }

        public final String c() {
            return this.f40348a;
        }
    }

    public final Map<String, Y> b() {
        return this.f40347a;
    }
}
