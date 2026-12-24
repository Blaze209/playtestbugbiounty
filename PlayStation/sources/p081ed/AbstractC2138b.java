package p081ed;

import Sc.p;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p203md.C2997l;
import p203md.EnumC2994i;
import p262qc.n;
import p277rc.C3175i;
import p277rc.C3181o;
import p277rc.Q;
import p323ud.c;

/* JADX INFO: renamed from: ed.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2138b<TAnnotation> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f32226c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, EnumC2139c> f32227d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f32228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<Object, TAnnotation> f32229b;

    /* JADX INFO: renamed from: ed.b$a */
    /* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC2139c enumC2139c : EnumC2139c.values()) {
            String strD = enumC2139c.d();
            if (linkedHashMap.get(strD) == null) {
                linkedHashMap.put(strD, enumC2139c);
            }
        }
        f32227d = linkedHashMap;
    }

    public AbstractC2138b(D javaTypeEnhancementState) {
        l.g(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f32228a = javaTypeEnhancementState;
        this.f32229b = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Set<EnumC2139c> b(Set<? extends EnumC2139c> set) {
        return set.contains(EnumC2139c.TYPE_USE) ? Q.k(Q.j(C3175i.C0(EnumC2139c.values()), EnumC2139c.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    private final w e(TAnnotation tannotation) {
        C2997l c2997lI;
        w wVarU = u(tannotation);
        if (wVarU != null) {
            return wVarU;
        }
        n<TAnnotation, Set<EnumC2139c>> nVarW = w(tannotation);
        if (nVarW == null) {
            return null;
        }
        TAnnotation tannotationA = nVarW.a();
        Set<EnumC2139c> setB = nVarW.b();
        O oT = t(tannotation);
        if (oT == null) {
            oT = s(tannotationA);
        }
        if (oT.e() || (c2997lI = i(tannotationA, C2137a.f32225q)) == null) {
            return null;
        }
        return new w(C2997l.b(c2997lI, null, oT.f(), 1, null), setB, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Object extractNullability) {
        l.g(extractNullability, "$this$extractNullability");
        return false;
    }

    private final C2997l i(TAnnotation tannotation, Function1<? super TAnnotation, Boolean> function1) {
        C2997l c2997lQ;
        C2997l c2997lQ2 = q(tannotation, function1.invoke(tannotation).booleanValue());
        if (c2997lQ2 != null) {
            return c2997lQ2;
        }
        TAnnotation tannotationV = v(tannotation);
        if (tannotationV == null) {
            return null;
        }
        O oS = s(tannotation);
        if (oS.e() || (c2997lQ = q(tannotationV, function1.invoke(tannotationV).booleanValue())) == null) {
            return null;
        }
        return C2997l.b(c2997lQ, null, oS.f(), 1, null);
    }

    private final TAnnotation j(TAnnotation tannotation, c cVar) {
        for (TAnnotation tannotation2 : m(tannotation)) {
            if (l.c(k(tannotation2), cVar)) {
                return tannotation2;
            }
        }
        return null;
    }

    private final boolean n(TAnnotation tannotation, c cVar) {
        Iterable<TAnnotation> iterableM = m(tannotation);
        if ((iterableM instanceof Collection) && ((Collection) iterableM).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableM.iterator();
        while (it.hasNext()) {
            if (l.c(k(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r6.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r6.equals("NEVER") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        if (r6.equals("MAYBE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        r6 = p203md.EnumC2996k.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final p203md.C2997l q(TAnnotation r6, boolean r7) {
        /*
            r5 = this;
            ud.c r0 = r5.k(r6)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            ed.D r2 = r5.f32228a
            kotlin.jvm.functions.Function1 r2 = r2.c()
            java.lang.Object r2 = r2.invoke(r0)
            ed.O r2 = (p081ed.O) r2
            boolean r3 = r2.e()
            if (r3 == 0) goto L1b
            return r1
        L1b:
            java.util.Set r3 = p081ed.J.m()
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto L29
            md.k r6 = p203md.EnumC2996k.NOT_NULL
            goto L8d
        L29:
            java.util.Set r3 = p081ed.J.n()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L36
            md.k r6 = p203md.EnumC2996k.NULLABLE
            goto L8d
        L36:
            java.util.Set r3 = p081ed.J.b()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L43
            md.k r6 = p203md.EnumC2996k.FORCE_FLEXIBILITY
            goto L8d
        L43:
            ud.c r3 = p081ed.J.c()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 == 0) goto L9c
            java.lang.Iterable r6 = r5.c(r6, r4)
            java.lang.Object r6 = p277rc.C3181o.h0(r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L8b
            int r0 = r6.hashCode()
            switch(r0) {
                case 73135176: goto L7f;
                case 74175084: goto L76;
                case 433141802: goto L6a;
                case 1933739535: goto L61;
                default: goto L60;
            }
        L60:
            goto L87
        L61:
            java.lang.String r0 = "ALWAYS"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L87
            goto L8b
        L6a:
            java.lang.String r0 = "UNKNOWN"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L73
            goto L87
        L73:
            md.k r6 = p203md.EnumC2996k.FORCE_FLEXIBILITY
            goto L8d
        L76:
            java.lang.String r0 = "NEVER"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L88
            goto L87
        L7f:
            java.lang.String r0 = "MAYBE"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L88
        L87:
            return r1
        L88:
            md.k r6 = p203md.EnumC2996k.NULLABLE
            goto L8d
        L8b:
            md.k r6 = p203md.EnumC2996k.NOT_NULL
        L8d:
            md.l r0 = new md.l
            boolean r1 = r2.f()
            if (r1 != 0) goto L97
            if (r7 == 0) goto L98
        L97:
            r4 = 1
        L98:
            r0.<init>(r6, r4)
            return r0
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p081ed.AbstractC2138b.q(java.lang.Object, boolean):md.l");
    }

    private final O r(TAnnotation tannotation) {
        c cVarK = k(tannotation);
        return (cVarK == null || !x.b().containsKey(cVarK)) ? s(tannotation) : this.f32228a.c().invoke(cVarK);
    }

    private final O s(TAnnotation tannotation) {
        O oT = t(tannotation);
        return oT != null ? oT : this.f32228a.d().c();
    }

    private final O t(TAnnotation tannotation) {
        Iterable<String> iterableC;
        String str;
        O o10 = this.f32228a.d().e().get(k(tannotation));
        if (o10 != null) {
            return o10;
        }
        TAnnotation tannotationJ = j(tannotation, J.p());
        if (tannotationJ == null || (iterableC = c(tannotationJ, false)) == null || (str = (String) C3181o.h0(iterableC)) == null) {
            return null;
        }
        O oD = this.f32228a.d().d();
        if (oD != null) {
            return oD;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return O.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return O.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return O.WARN;
        }
        return null;
    }

    private final w u(TAnnotation tannotation) {
        w wVar;
        if (this.f32228a.b() || (wVar = x.a().get(k(tannotation))) == null) {
            return null;
        }
        O oR = r(tannotation);
        if (oR == O.IGNORE) {
            oR = null;
        }
        if (oR == null) {
            return null;
        }
        return w.b(wVar, C2997l.b(wVar.d(), null, oR.f(), 1, null), null, false, 6, null);
    }

    private final n<TAnnotation, Set<EnumC2139c>> w(TAnnotation tannotation) {
        TAnnotation tannotationJ;
        TAnnotation next;
        if (this.f32228a.d().f() || (tannotationJ = j(tannotation, J.g())) == null) {
            return null;
        }
        Iterator<TAnnotation> it = m(tannotation).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (v(next) == null);
        if (next == null) {
            return null;
        }
        Iterable<String> iterableC = c(tannotationJ, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it2 = iterableC.iterator();
        while (it2.hasNext()) {
            EnumC2139c enumC2139c = f32227d.get(it2.next());
            if (enumC2139c != null) {
                linkedHashSet.add(enumC2139c);
            }
        }
        return new n<>(next, b(linkedHashSet));
    }

    protected abstract Iterable<String> c(TAnnotation tannotation, boolean z10);

    public final E d(E e10, Iterable<? extends TAnnotation> annotations) {
        EnumMap<EnumC2139c, w> enumMapB;
        l.g(annotations, "annotations");
        if (this.f32228a.b()) {
            return e10;
        }
        ArrayList<w> arrayList = new ArrayList();
        Iterator<? extends TAnnotation> it = annotations.iterator();
        while (it.hasNext()) {
            w wVarE = e(it.next());
            if (wVarE != null) {
                arrayList.add(wVarE);
            }
        }
        if (arrayList.isEmpty()) {
            return e10;
        }
        EnumMap enumMap = new EnumMap(EnumC2139c.class);
        for (w wVar : arrayList) {
            for (EnumC2139c enumC2139c : wVar.e()) {
                if (enumMap.containsKey(enumC2139c) && o()) {
                    w wVar2 = (w) enumMap.get(enumC2139c);
                    if (wVar2 != null) {
                        C2997l c2997lD = wVar2.d();
                        C2997l c2997lD2 = wVar.d();
                        if (!l.c(c2997lD2, c2997lD) && (!c2997lD2.d() || c2997lD.d())) {
                            wVar2 = (c2997lD2.d() || !c2997lD.d()) ? null : wVar;
                        }
                        enumMap.put(enumC2139c, wVar2);
                    }
                } else {
                    enumMap.put(enumC2139c, wVar);
                }
            }
        }
        EnumMap enumMap2 = (e10 == null || (enumMapB = e10.b()) == null) ? new EnumMap(EnumC2139c.class) : new EnumMap((EnumMap) enumMapB);
        boolean z10 = false;
        for (Map.Entry entry : enumMap.entrySet()) {
            EnumC2139c enumC2139c2 = (EnumC2139c) entry.getKey();
            w wVar3 = (w) entry.getValue();
            if (wVar3 != null) {
                enumMap2.put(enumC2139c2, wVar3);
                z10 = true;
            }
        }
        return !z10 ? e10 : new E(enumMap2);
    }

    public final EnumC2994i g(Iterable<? extends TAnnotation> annotations) {
        EnumC2994i enumC2994i;
        l.g(annotations, "annotations");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        EnumC2994i enumC2994i2 = null;
        while (it.hasNext()) {
            c cVarK = k(it.next());
            if (C3181o.Y(J.o(), cVarK)) {
                enumC2994i = EnumC2994i.READ_ONLY;
            } else if (C3181o.Y(J.l(), cVarK)) {
                enumC2994i = EnumC2994i.MUTABLE;
            } else {
                continue;
            }
            if (enumC2994i2 != null && enumC2994i2 != enumC2994i) {
                return null;
            }
            enumC2994i2 = enumC2994i;
        }
        return enumC2994i2;
    }

    public final C2997l h(Iterable<? extends TAnnotation> annotations, Function1<? super TAnnotation, Boolean> forceWarning) {
        l.g(annotations, "annotations");
        l.g(forceWarning, "forceWarning");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        C2997l c2997l = null;
        while (it.hasNext()) {
            C2997l c2997lI = i(it.next(), forceWarning);
            if (c2997l != null) {
                if (c2997lI != null && !l.c(c2997lI, c2997l) && (!c2997lI.d() || c2997l.d())) {
                    if (c2997lI.d() || !c2997l.d()) {
                        return null;
                    }
                }
            }
            c2997l = c2997lI;
        }
        return c2997l;
    }

    protected abstract c k(TAnnotation tannotation);

    protected abstract Object l(TAnnotation tannotation);

    protected abstract Iterable<TAnnotation> m(TAnnotation tannotation);

    public abstract boolean o();

    public final boolean p(TAnnotation annotation) {
        l.g(annotation, "annotation");
        TAnnotation tannotationJ = j(annotation, p.a.f8331H);
        if (tannotationJ == null) {
            return false;
        }
        Iterable<String> iterableC = c(tannotationJ, false);
        if ((iterableC instanceof Collection) && ((Collection) iterableC).isEmpty()) {
            return false;
        }
        Iterator<String> it = iterableC.iterator();
        while (it.hasNext()) {
            if (l.c(it.next(), CredentialProviderBaseController.TYPE_TAG)) {
                return true;
            }
        }
        return false;
    }

    public final TAnnotation v(TAnnotation annotation) {
        TAnnotation tannotationV;
        l.g(annotation, "annotation");
        if (this.f32228a.d().f()) {
            return null;
        }
        if (C3181o.Y(J.a(), k(annotation)) || n(annotation, J.f())) {
            return annotation;
        }
        if (!n(annotation, J.h())) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f32229b;
        Object objL = l(annotation);
        TAnnotation tannotation = concurrentHashMap.get(objL);
        if (tannotation != null) {
            return tannotation;
        }
        Iterator<TAnnotation> it = m(annotation).iterator();
        do {
            if (!it.hasNext()) {
                tannotationV = null;
                break;
            }
            tannotationV = v(it.next());
        } while (tannotationV == null);
        if (tannotationV == null) {
            return null;
        }
        TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(objL, tannotationV);
        return tannotationPutIfAbsent == null ? tannotationV : tannotationPutIfAbsent;
    }
}
