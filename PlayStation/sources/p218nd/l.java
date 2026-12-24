package p218nd;

import Id.InterfaceC0761m;
import Id.InterfaceC0763o;
import Id.InterfaceC0770w;
import Ld.n;
import Md.C0910y;
import Nd.p;
import Vc.I;
import Vc.N;
import Vc.l0;
import java.util.List;
import p065dd.c;
import p081ed.A;
import p081ed.C2140d;
import p081ed.D;
import p081ed.InterfaceC2156u;
import p081ed.InterfaceC2157v;
import p097fd.i;
import p097fd.o;
import p128hd.d;
import p128hd.j;
import p188ld.InterfaceC2969a;
import p203md.C2992g;
import p203md.e0;
import p277rc.C3181o;
import p308td.e;
import p323ud.b;

/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a implements A {
        a() {
        }

        @Override // p081ed.A
        public List<InterfaceC2969a> a(b classId) {
            kotlin.jvm.internal.l.g(classId, "classId");
            return null;
        }
    }

    public static final k a(I module, n storageManager, N notFoundClasses, j lazyJavaPackageFragmentProvider, v reflectKotlinClassFinder, n deserializedDescriptorResolver, InterfaceC0770w errorReporter, e jvmMetadataVersion) {
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.l.g(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        kotlin.jvm.internal.l.g(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        kotlin.jvm.internal.l.g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        kotlin.jvm.internal.l.g(errorReporter, "errorReporter");
        kotlin.jvm.internal.l.g(jvmMetadataVersion, "jvmMetadataVersion");
        return new k(storageManager, module, InterfaceC0763o.a.f4060a, new o(reflectKotlinClassFinder, deserializedDescriptorResolver), C3038i.a(module, notFoundClasses, storageManager, reflectKotlinClassFinder, jvmMetadataVersion), lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, c.a.f31202a, InterfaceC0761m.f4036a.a(), p.f6366b.a(), new Pd.a(C3181o.e(C0910y.f6217a)));
    }

    public static final j b(InterfaceC2156u javaClassFinder, I module, n storageManager, N notFoundClasses, v reflectKotlinClassFinder, n deserializedDescriptorResolver, InterfaceC0770w errorReporter, p173kd.b javaSourceElementFactory, p128hd.n singleModuleClassResolver, D packagePartProvider) {
        kotlin.jvm.internal.l.g(javaClassFinder, "javaClassFinder");
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.l.g(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        kotlin.jvm.internal.l.g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        kotlin.jvm.internal.l.g(errorReporter, "errorReporter");
        kotlin.jvm.internal.l.g(javaSourceElementFactory, "javaSourceElementFactory");
        kotlin.jvm.internal.l.g(singleModuleClassResolver, "singleModuleClassResolver");
        kotlin.jvm.internal.l.g(packagePartProvider, "packagePartProvider");
        o DO_NOTHING = o.f33663a;
        kotlin.jvm.internal.l.f(DO_NOTHING, "DO_NOTHING");
        p097fd.j EMPTY = p097fd.j.f33656a;
        kotlin.jvm.internal.l.f(EMPTY, "EMPTY");
        i.a aVar = i.a.f33655a;
        Ed.b bVar = new Ed.b(storageManager, C3181o.l());
        l0.a aVar2 = l0.a.f10127a;
        c.a aVar3 = c.a.f31202a;
        Sc.o oVar = new Sc.o(module, notFoundClasses);
        D.b bVar2 = D.f32109d;
        C2140d c2140d = new C2140d(bVar2.a());
        hd.e.a aVar4 = hd.e.a.f36755a;
        return new j(new d(storageManager, javaClassFinder, reflectKotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, EMPTY, aVar, bVar, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, aVar2, aVar3, module, oVar, c2140d, new e0(new C2992g(aVar4)), InterfaceC2157v.a.f32261a, aVar4, p.f6366b.a(), bVar2.a(), new a(), null, 8388608, null));
    }
}
