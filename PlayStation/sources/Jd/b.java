package Jd;

import Id.B;
import Id.C0754f;
import Id.C0762n;
import Id.C0765q;
import Id.InterfaceC0761m;
import Id.InterfaceC0763o;
import Id.InterfaceC0770w;
import Id.InterfaceC0771x;
import Ld.n;
import Mc.f;
import Sc.p;
import Vc.I;
import Vc.N;
import Vc.P;
import Vc.T;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2925i;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Sc.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f4492b = new d();

    /* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
    /* synthetic */ class a extends C2925i implements Function1<String, InputStream> {
        a(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "loadResource";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final f getOwner() {
            return D.b(d.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke(String p10) {
            l.g(p10, "p0");
            return ((d) this.receiver).a(p10);
        }
    }

    @Override // Sc.b
    public P a(n storageManager, I builtInsModule, Iterable<? extends Xc.b> classDescriptorFactories, Xc.c platformDependentDeclarationFilter, Xc.a additionalClassPartsProvider, boolean z10) {
        l.g(storageManager, "storageManager");
        l.g(builtInsModule, "builtInsModule");
        l.g(classDescriptorFactories, "classDescriptorFactories");
        l.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        l.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        return b(storageManager, builtInsModule, p.f8290H, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, z10, new a(this.f4492b));
    }

    public final P b(n storageManager, I module, Set<p323ud.c> packageFqNames, Iterable<? extends Xc.b> classDescriptorFactories, Xc.c platformDependentDeclarationFilter, Xc.a additionalClassPartsProvider, boolean z10, Function1<? super String, ? extends InputStream> loadResource) {
        l.g(storageManager, "storageManager");
        l.g(module, "module");
        l.g(packageFqNames, "packageFqNames");
        l.g(classDescriptorFactories, "classDescriptorFactories");
        l.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        l.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        l.g(loadResource, "loadResource");
        ArrayList arrayList = new ArrayList(C3181o.w(packageFqNames, 10));
        for (p323ud.c cVar : packageFqNames) {
            String strR = Jd.a.f4491r.r(cVar);
            InputStream inputStreamInvoke = loadResource.invoke(strR);
            if (inputStreamInvoke == null) {
                throw new IllegalStateException("Resource not found in classpath: " + strR);
            }
            arrayList.add(c.f4493H.a(cVar, storageManager, module, inputStreamInvoke, z10));
        }
        T t10 = new T(arrayList);
        N n10 = new N(storageManager, module);
        InterfaceC0763o.a aVar = InterfaceC0763o.a.f4060a;
        C0765q c0765q = new C0765q(t10);
        Jd.a aVar2 = Jd.a.f4491r;
        C0754f c0754f = new C0754f(module, n10, aVar2);
        B.a aVar3 = B.a.f3935a;
        InterfaceC0770w DO_NOTHING = InterfaceC0770w.f4081a;
        l.f(DO_NOTHING, "DO_NOTHING");
        C0762n c0762n = new C0762n(storageManager, module, aVar, c0765q, c0754f, t10, aVar3, DO_NOTHING, dd.c.a.f31202a, InterfaceC0771x.a.f4082a, classDescriptorFactories, n10, InterfaceC0761m.f4036a.a(), additionalClassPartsProvider, platformDependentDeclarationFilter, aVar2.e(), null, new Ed.b(storageManager, C3181o.l()), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).L0(c0762n);
        }
        return t10;
    }
}
