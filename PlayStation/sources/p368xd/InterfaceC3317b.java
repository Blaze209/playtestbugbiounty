package p368xd;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.O;
import Vc.n0;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p323ud.d;
import p323ud.f;
import p383yd.i;

/* JADX INFO: renamed from: xd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassifierNamePolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3317b {

    /* JADX INFO: renamed from: xd.b$a */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class a implements InterfaceC3317b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f49696a = new a();

        private a() {
        }

        @Override // p368xd.InterfaceC3317b
        public String a(InterfaceC1169h classifier, n renderer) {
            l.g(classifier, "classifier");
            l.g(renderer, "renderer");
            if (classifier instanceof n0) {
                f name = ((n0) classifier).getName();
                l.f(name, "getName(...)");
                return renderer.T(name, false);
            }
            d dVarM = i.m(classifier);
            l.f(dVarM, "getFqName(...)");
            return renderer.S(dVarM);
        }
    }

    /* JADX INFO: renamed from: xd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class C0584b implements InterfaceC3317b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0584b f49697a = new C0584b();

        private C0584b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [Vc.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v1, types: [Vc.K, Vc.m] */
        /* JADX WARN: Type inference failed for: r2v2, types: [Vc.m] */
        @Override // p368xd.InterfaceC3317b
        public String a(InterfaceC1169h classifier, n renderer) {
            l.g(classifier, "classifier");
            l.g(renderer, "renderer");
            if (classifier instanceof n0) {
                f name = ((n0) classifier).getName();
                l.f(name, "getName(...)");
                return renderer.T(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(classifier.getName());
                classifier = classifier.b();
            } while (classifier instanceof InterfaceC1166e);
            return G.c(C3181o.Q(arrayList));
        }
    }

    /* JADX INFO: renamed from: xd.b$c */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class c implements InterfaceC3317b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f49698a = new c();

        private c() {
        }

        private final String b(InterfaceC1169h interfaceC1169h) {
            f name = interfaceC1169h.getName();
            l.f(name, "getName(...)");
            String strB = G.b(name);
            if (interfaceC1169h instanceof n0) {
                return strB;
            }
            InterfaceC1174m interfaceC1174mB = interfaceC1169h.b();
            l.f(interfaceC1174mB, "getContainingDeclaration(...)");
            String strC = c(interfaceC1174mB);
            if (strC == null || l.c(strC, "")) {
                return strB;
            }
            return strC + '.' + strB;
        }

        private final String c(InterfaceC1174m interfaceC1174m) {
            if (interfaceC1174m instanceof InterfaceC1166e) {
                return b((InterfaceC1169h) interfaceC1174m);
            }
            if (!(interfaceC1174m instanceof O)) {
                return null;
            }
            d dVarJ = ((O) interfaceC1174m).d().j();
            l.f(dVarJ, "toUnsafe(...)");
            return G.a(dVarJ);
        }

        @Override // p368xd.InterfaceC3317b
        public String a(InterfaceC1169h classifier, n renderer) {
            l.g(classifier, "classifier");
            l.g(renderer, "renderer");
            return b(classifier);
        }
    }

    String a(InterfaceC1169h interfaceC1169h, n nVar);
}
