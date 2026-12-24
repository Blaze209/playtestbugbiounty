package Md;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends Td.e<s0<?>, s0<?>> implements Iterable<s0<?>>, Gc.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f6192u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final u0 f6193v = new u0((List<? extends s0<?>>) C3181o.l());

    /* JADX INFO: compiled from: TypeAttributes.kt */
    public static final class a extends Td.z<s0<?>, s0<?>> {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // Td.z
        public int b(ConcurrentHashMap<String, Integer> concurrentHashMap, String key, Function1<? super String, Integer> compute) {
            int iIntValue;
            kotlin.jvm.internal.l.g(concurrentHashMap, "<this>");
            kotlin.jvm.internal.l.g(key, "key");
            kotlin.jvm.internal.l.g(compute, "compute");
            Integer num = concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = concurrentHashMap.get(key);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Integer numInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(numInvoke.intValue()));
                        iIntValue = numInvoke.intValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }

        public final u0 i(List<? extends s0<?>> attributes) {
            kotlin.jvm.internal.l.g(attributes, "attributes");
            return attributes.isEmpty() ? j() : new u0(attributes, null);
        }

        public final u0 j() {
            return u0.f6193v;
        }

        private a() {
        }
    }

    public /* synthetic */ u0(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends s0<?>>) list);
    }

    @Override // Td.AbstractC1095a
    protected Td.z<s0<?>, s0<?>> c() {
        return f6192u;
    }

    public final u0 p(u0 other) {
        s0 s0VarA;
        kotlin.jvm.internal.l.g(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f6192u.g().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            s0<?> s0Var = b().get(iIntValue);
            s0<?> s0Var2 = other.b().get(iIntValue);
            if (s0Var == null) {
                s0VarA = s0Var2 != null ? s0Var2.a(s0Var) : null;
            } else {
                s0VarA = s0Var.a(s0Var2);
            }
            Wd.a.a(arrayList, s0VarA);
        }
        return f6192u.i(arrayList);
    }

    public final boolean q(s0<?> attribute) {
        kotlin.jvm.internal.l.g(attribute, "attribute");
        return b().get(f6192u.d(attribute.b())) != null;
    }

    public final u0 r(u0 other) {
        s0 s0VarC;
        kotlin.jvm.internal.l.g(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f6192u.g().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            s0<?> s0Var = b().get(iIntValue);
            s0<?> s0Var2 = other.b().get(iIntValue);
            if (s0Var == null) {
                s0VarC = s0Var2 != null ? s0Var2.c(s0Var) : null;
            } else {
                s0VarC = s0Var.c(s0Var2);
            }
            Wd.a.a(arrayList, s0VarC);
        }
        return f6192u.i(arrayList);
    }

    public final u0 s(s0<?> attribute) {
        kotlin.jvm.internal.l.g(attribute, "attribute");
        if (q(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new u0(attribute);
        }
        return f6192u.i(C3181o.A0(C3181o.P0(this), attribute));
    }

    public final u0 t(s0<?> attribute) {
        kotlin.jvm.internal.l.g(attribute, "attribute");
        if (isEmpty()) {
            return this;
        }
        Td.c<s0<?>> cVarB = b();
        ArrayList arrayList = new ArrayList();
        for (s0<?> s0Var : cVarB) {
            if (!kotlin.jvm.internal.l.c(s0Var, attribute)) {
                arrayList.add(s0Var);
            }
        }
        return arrayList.size() == b().b() ? this : f6192u.i(arrayList);
    }

    private u0(List<? extends s0<?>> list) {
        for (s0<?> s0Var : list) {
            m(s0Var.b(), s0Var);
        }
    }

    private u0(s0<?> s0Var) {
        this((List<? extends s0<?>>) C3181o.e(s0Var));
    }
}
