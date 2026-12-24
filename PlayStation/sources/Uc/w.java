package Uc;

import Id.AbstractC0751c;
import Id.B;
import Id.C0754f;
import Id.C0762n;
import Id.C0765q;
import Id.C0773z;
import Id.InterfaceC0761m;
import Id.InterfaceC0763o;
import Id.InterfaceC0770w;
import Id.InterfaceC0771x;
import Vc.I;
import Vc.N;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w extends AbstractC0751c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9652f = new a(null);

    /* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Ld.n storageManager, p218nd.v finder, I moduleDescriptor, N notFoundClasses, Xc.a additionalClassPartsProvider, Xc.c platformDependentDeclarationFilter, InterfaceC0763o deserializationConfiguration, Nd.p kotlinTypeChecker, Ed.a samConversionResolver) {
        super(storageManager, finder, moduleDescriptor);
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(finder, "finder");
        kotlin.jvm.internal.l.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.l.g(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.l.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        kotlin.jvm.internal.l.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.l.g(deserializationConfiguration, "deserializationConfiguration");
        kotlin.jvm.internal.l.g(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.l.g(samConversionResolver, "samConversionResolver");
        C0765q c0765q = new C0765q(this);
        Jd.a aVar = Jd.a.f4491r;
        C0754f c0754f = new C0754f(moduleDescriptor, notFoundClasses, aVar);
        B.a aVar2 = B.a.f3935a;
        InterfaceC0770w DO_NOTHING = InterfaceC0770w.f4081a;
        kotlin.jvm.internal.l.f(DO_NOTHING, "DO_NOTHING");
        l(new C0762n(storageManager, moduleDescriptor, deserializationConfiguration, c0765q, c0754f, this, aVar2, DO_NOTHING, dd.c.a.f31202a, InterfaceC0771x.a.f4082a, C3181o.o(new Tc.a(storageManager, moduleDescriptor), new g(storageManager, moduleDescriptor, null, 4, null)), notFoundClasses, InterfaceC0761m.f4036a.a(), additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.e(), kotlinTypeChecker, samConversionResolver, null, C0773z.f4089a, 262144, null));
    }

    @Override // Id.AbstractC0751c
    protected Id.r e(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        InputStream inputStreamB = h().b(fqName);
        if (inputStreamB != null) {
            return Jd.c.f4493H.a(fqName, j(), i(), inputStreamB, false);
        }
        return null;
    }
}
