package p218nd;

import Dd.c;
import Id.B;
import Id.C0762n;
import Id.C0773z;
import Id.InterfaceC0761m;
import Id.InterfaceC0763o;
import Id.InterfaceC0770w;
import Ld.f;
import Ld.n;
import Nd.p;
import Uc.w;
import Vc.I;
import Vc.N;
import Yc.C1244l;
import Yc.F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p081ed.InterfaceC2156u;
import p128hd.j;
import p128hd.o;
import p173kd.b;
import p277rc.C3181o;
import p308td.e;
import p308td.i;

/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f40993b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0762n f40994a;

    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a {

        /* JADX INFO: renamed from: nd.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
        public static final class C0463a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f40995a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final n f40996b;

            public C0463a(k deserializationComponentsForJava, n deserializedDescriptorResolver) {
                l.g(deserializationComponentsForJava, "deserializationComponentsForJava");
                l.g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.f40995a = deserializationComponentsForJava;
                this.f40996b = deserializedDescriptorResolver;
            }

            public final k a() {
                return this.f40995a;
            }

            public final n b() {
                return this.f40996b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0463a a(v kotlinClassFinder, v jvmBuiltInsKotlinClassFinder, InterfaceC2156u javaClassFinder, String moduleName, InterfaceC0770w errorReporter, b javaSourceElementFactory) {
            l.g(kotlinClassFinder, "kotlinClassFinder");
            l.g(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
            l.g(javaClassFinder, "javaClassFinder");
            l.g(moduleName, "moduleName");
            l.g(errorReporter, "errorReporter");
            l.g(javaSourceElementFactory, "javaSourceElementFactory");
            f fVar = new f("DeserializationComponentsForJava.ModuleData");
            Uc.k kVar = new Uc.k(fVar, Uc.k.a.FROM_DEPENDENCIES);
            p323ud.f fVarM = p323ud.f.m('<' + moduleName + '>');
            l.f(fVarM, "special(...)");
            F f10 = new F(fVarM, fVar, kVar, null, null, null, 56, null);
            kVar.E0(f10);
            kVar.M0(f10, true);
            n nVar = new n();
            o oVar = new o();
            N n10 = new N(fVar, f10);
            j jVarB = l.b(javaClassFinder, f10, fVar, n10, kotlinClassFinder, nVar, errorReporter, javaSourceElementFactory, oVar, (512 & 512) != 0 ? D.a.f40918a : null);
            k kVarA = l.a(f10, fVar, n10, jVarB, kotlinClassFinder, nVar, errorReporter, e.f46865i);
            nVar.p(kVarA);
            p097fd.j EMPTY = p097fd.j.f33656a;
            l.f(EMPTY, "EMPTY");
            c cVar = new c(jVarB, EMPTY);
            oVar.c(cVar);
            w wVar = new w(fVar, jvmBuiltInsKotlinClassFinder, f10, n10, kVar.L0(), kVar.L0(), InterfaceC0763o.a.f4060a, p.f6366b.a(), new Ed.b(fVar, C3181o.l()));
            f10.W0(f10);
            f10.O0(new C1244l(C3181o.o(cVar.a(), wVar), "CompositeProvider@RuntimeModuleData for " + f10));
            return new C0463a(kVarA, nVar);
        }

        private a() {
        }
    }

    public k(n storageManager, I moduleDescriptor, InterfaceC0763o configuration, o classDataFinder, C3037h annotationAndConstantLoader, j packageFragmentProvider, N notFoundClasses, InterfaceC0770w errorReporter, p065dd.c lookupTracker, InterfaceC0761m contractDeserializer, p kotlinTypeChecker, Pd.a typeAttributeTranslators) {
        Xc.c cVarL0;
        Xc.a aVarL0;
        l.g(storageManager, "storageManager");
        l.g(moduleDescriptor, "moduleDescriptor");
        l.g(configuration, "configuration");
        l.g(classDataFinder, "classDataFinder");
        l.g(annotationAndConstantLoader, "annotationAndConstantLoader");
        l.g(packageFragmentProvider, "packageFragmentProvider");
        l.g(notFoundClasses, "notFoundClasses");
        l.g(errorReporter, "errorReporter");
        l.g(lookupTracker, "lookupTracker");
        l.g(contractDeserializer, "contractDeserializer");
        l.g(kotlinTypeChecker, "kotlinTypeChecker");
        l.g(typeAttributeTranslators, "typeAttributeTranslators");
        Sc.j jVarQ = moduleDescriptor.q();
        Uc.k kVar = jVarQ instanceof Uc.k ? (Uc.k) jVarQ : null;
        this.f40994a = new C0762n(storageManager, moduleDescriptor, configuration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, B.a.f3935a, errorReporter, lookupTracker, p.f41007a, C3181o.l(), notFoundClasses, contractDeserializer, (kVar == null || (aVarL0 = kVar.L0()) == null) ? Xc.a.C0160a.f10921a : aVarL0, (kVar == null || (cVarL0 = kVar.L0()) == null) ? Xc.c.b.f10923a : cVarL0, i.f46878a.a(), kotlinTypeChecker, new Ed.b(storageManager, C3181o.l()), typeAttributeTranslators.a(), C0773z.f4089a);
    }

    public final C0762n a() {
        return this.f40994a;
    }
}
