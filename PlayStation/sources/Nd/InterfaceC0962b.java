package Nd;

import Md.AbstractC0880f0;
import Md.C0886i0;
import Md.C0911z;
import Md.E0;
import Md.F;
import Md.InterfaceC0874c0;
import Md.InterfaceC0878e0;
import Md.J0;
import Md.K;
import Md.K0;
import Md.M0;
import Md.P0;
import Md.Q0;
import Md.T;
import Md.U;
import Md.X;
import Md.Y;
import Md.x0;
import Md.y0;
import Md.z0;
import Vc.EnumC1167f;
import Vc.G;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.m0;
import Vc.n0;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: Nd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0962b extends K0, Qd.q {

    /* JADX INFO: renamed from: Nd.b$a */
    /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
    public static final class a {

        /* JADX INFO: renamed from: Nd.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
        public static final class C0093a extends x0.c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC0962b f6344a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ J0 f6345b;

            C0093a(InterfaceC0962b interfaceC0962b, J0 j10) {
                this.f6344a = interfaceC0962b;
                this.f6345b = j10;
            }

            @Override // Md.x0.c
            public Qd.j a(x0 state, Qd.i type) {
                kotlin.jvm.internal.l.g(state, "state");
                kotlin.jvm.internal.l.g(type, "type");
                InterfaceC0962b interfaceC0962b = this.f6344a;
                J0 j10 = this.f6345b;
                Qd.i iVarM = interfaceC0962b.m(type);
                kotlin.jvm.internal.l.e(iVarM, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                U uN = j10.n((U) iVarM, Q0.INVARIANT);
                kotlin.jvm.internal.l.f(uN, "safeSubstitute(...)");
                Qd.j jVarD = interfaceC0962b.d(uN);
                kotlin.jvm.internal.l.d(jVarD);
                return jVarD;
            }
        }

        public static Qd.t A(InterfaceC0962b interfaceC0962b, Qd.n receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof n0) {
                Q0 q0P = ((n0) receiver).p();
                kotlin.jvm.internal.l.f(q0P, "getVariance(...)");
                return Qd.p.a(q0P);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean B(InterfaceC0962b interfaceC0962b, Qd.i receiver, p323ud.c fqName) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            kotlin.jvm.internal.l.g(fqName, "fqName");
            if (receiver instanceof U) {
                return ((U) receiver).getAnnotations().j(fqName);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean C(InterfaceC0962b interfaceC0962b, Qd.n receiver, Qd.m mVar) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (!(receiver instanceof n0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
            }
            n0 n0Var = (n0) receiver;
            if (mVar == null ? true : mVar instanceof y0) {
                return Rd.d.r(n0Var, (y0) mVar, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + n0Var + ", " + kotlin.jvm.internal.D.b(n0Var.getClass())).toString());
        }

        public static boolean D(InterfaceC0962b interfaceC0962b, Qd.j a10, Qd.j b10) {
            kotlin.jvm.internal.l.g(a10, "a");
            kotlin.jvm.internal.l.g(b10, "b");
            if (!(a10 instanceof AbstractC0880f0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a10 + ", " + kotlin.jvm.internal.D.b(a10.getClass())).toString());
            }
            if (b10 instanceof AbstractC0880f0) {
                return ((AbstractC0880f0) a10).L0() == ((AbstractC0880f0) b10).L0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b10 + ", " + kotlin.jvm.internal.D.b(b10.getClass())).toString());
        }

        public static Qd.i E(InterfaceC0962b interfaceC0962b, Collection<? extends Qd.i> types) {
            kotlin.jvm.internal.l.g(types, "types");
            return C0964d.a(types);
        }

        public static boolean F(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                return Sc.j.w0((y0) receiver, Sc.p.a.f8360b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean G(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                return ((y0) receiver).t() instanceof InterfaceC1166e;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean H(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                InterfaceC1169h interfaceC1169hT = ((y0) receiver).t();
                InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
                return (interfaceC1166e == null || !G.a(interfaceC1166e) || interfaceC1166e.i() == EnumC1167f.ENUM_ENTRY || interfaceC1166e.i() == EnumC1167f.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean I(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                return ((y0) receiver).u();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean J(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return Y.a((U) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean K(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                InterfaceC1169h interfaceC1169hT = ((y0) receiver).t();
                InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
                return (interfaceC1166e != null ? interfaceC1166e.z0() : null) instanceof Vc.A;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean L(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                return receiver instanceof Ad.q;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean M(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                return receiver instanceof T;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean N(InterfaceC0962b interfaceC0962b) {
            return false;
        }

        public static boolean O(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC0880f0) {
                return ((AbstractC0880f0) receiver).O0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean P(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            return receiver instanceof InterfaceC0874c0;
        }

        public static boolean Q(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                return Sc.j.w0((y0) receiver, Sc.p.a.f8362c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean R(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return M0.l((U) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean S(InterfaceC0962b interfaceC0962b, Qd.d receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            return receiver instanceof p398zd.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean T(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return Sc.j.s0((U) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean U(InterfaceC0962b interfaceC0962b, Qd.d receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).Z0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean V(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return receiver instanceof InterfaceC0878e0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean W(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (!(receiver instanceof AbstractC0880f0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
            }
            if (!Y.a((U) receiver)) {
                AbstractC0880f0 abstractC0880f0 = (AbstractC0880f0) receiver;
                if (!(abstractC0880f0.N0().t() instanceof m0) && (abstractC0880f0.N0().t() != null || (receiver instanceof p398zd.a) || (receiver instanceof i) || (receiver instanceof C0911z) || (abstractC0880f0.N0() instanceof Ad.q) || X(interfaceC0962b, receiver))) {
                    return true;
                }
            }
            return false;
        }

        private static boolean X(InterfaceC0962b interfaceC0962b, Qd.j jVar) {
            return (jVar instanceof C0886i0) && interfaceC0962b.c(((C0886i0) jVar).F0());
        }

        public static boolean Y(InterfaceC0962b interfaceC0962b, Qd.l receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof E0) {
                return ((E0) receiver).b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean Z(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC0880f0) {
                return Rd.d.u((U) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean a(InterfaceC0962b interfaceC0962b, Qd.m c10, Qd.m c11) {
            kotlin.jvm.internal.l.g(c10, "c1");
            kotlin.jvm.internal.l.g(c11, "c2");
            if (!(c10 instanceof y0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c10 + ", " + kotlin.jvm.internal.D.b(c10.getClass())).toString());
            }
            if (c11 instanceof y0) {
                return kotlin.jvm.internal.l.c(c10, c11);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c11 + ", " + kotlin.jvm.internal.D.b(c11.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean a0(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC0880f0) {
                return Rd.d.v((U) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static int b(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return ((U) receiver).L0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean b0(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            return (receiver instanceof P0) && (((P0) receiver).N0() instanceof r);
        }

        public static Qd.k c(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC0880f0) {
                return (Qd.k) receiver;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static boolean c0(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                InterfaceC1169h interfaceC1169hT = ((y0) receiver).t();
                return interfaceC1169hT != null && Sc.j.B0(interfaceC1169hT);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.d d(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC0880f0) {
                if (receiver instanceof C0886i0) {
                    return interfaceC0962b.f(((C0886i0) receiver).F0());
                }
                if (receiver instanceof i) {
                    return (i) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.j d0(InterfaceC0962b interfaceC0962b, Qd.g receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof K) {
                return ((K) receiver).V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.e e(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC0880f0) {
                if (receiver instanceof C0911z) {
                    return (C0911z) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.i e0(InterfaceC0962b interfaceC0962b, Qd.d receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).Y0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.f f(InterfaceC0962b interfaceC0962b, Qd.g receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof K) {
                if (receiver instanceof F) {
                    return (F) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.i f0(InterfaceC0962b interfaceC0962b, Qd.i receiver, boolean z10) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof P0) {
                return C0963c.b((P0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.g g(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                P0 p0Q0 = ((U) receiver).Q0();
                if (p0Q0 instanceof K) {
                    return (K) p0Q0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static x0 g0(InterfaceC0962b interfaceC0962b, boolean z10, boolean z11) {
            return C0961a.b(z10, z11, interfaceC0962b, null, null, 24, null);
        }

        public static Qd.j h(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                P0 p0Q0 = ((U) receiver).Q0();
                if (p0Q0 instanceof AbstractC0880f0) {
                    return (AbstractC0880f0) p0Q0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.j h0(InterfaceC0962b interfaceC0962b, Qd.e receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof C0911z) {
                return ((C0911z) receiver).Z0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.l i(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return Rd.d.d((U) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static int i0(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                return ((y0) receiver).getParameters().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.j j(InterfaceC0962b interfaceC0962b, Qd.j type, Qd.b status) {
            kotlin.jvm.internal.l.g(type, "type");
            kotlin.jvm.internal.l.g(status, "status");
            if (type instanceof AbstractC0880f0) {
                return o.b((AbstractC0880f0) type, status);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + kotlin.jvm.internal.D.b(type.getClass())).toString());
        }

        public static Collection<Qd.i> j0(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            Qd.m mVarE = interfaceC0962b.e(receiver);
            if (mVarE instanceof Ad.q) {
                return ((Ad.q) mVarE).g();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.b k(InterfaceC0962b interfaceC0962b, Qd.d receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).W0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.l k0(InterfaceC0962b interfaceC0962b, Qd.c receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof n) {
                return ((n) receiver).b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.i l(InterfaceC0962b interfaceC0962b, Qd.j lowerBound, Qd.j upperBound) {
            kotlin.jvm.internal.l.g(lowerBound, "lowerBound");
            kotlin.jvm.internal.l.g(upperBound, "upperBound");
            if (!(lowerBound instanceof AbstractC0880f0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC0962b + ", " + kotlin.jvm.internal.D.b(interfaceC0962b.getClass())).toString());
            }
            if (upperBound instanceof AbstractC0880f0) {
                return X.e((AbstractC0880f0) lowerBound, (AbstractC0880f0) upperBound);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC0962b + ", " + kotlin.jvm.internal.D.b(interfaceC0962b.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static x0.c l0(InterfaceC0962b interfaceC0962b, Qd.j type) {
            kotlin.jvm.internal.l.g(type, "type");
            if (type instanceof AbstractC0880f0) {
                return new C0093a(interfaceC0962b, z0.f6221c.a((U) type).c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + kotlin.jvm.internal.D.b(type.getClass())).toString());
        }

        public static Qd.l m(InterfaceC0962b interfaceC0962b, Qd.i receiver, int i10) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return ((U) receiver).L0().get(i10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Collection<Qd.i> m0(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                Collection<U> collectionR = ((y0) receiver).r();
                kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
                return collectionR;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static List<Qd.l> n(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return ((U) receiver).L0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.c n0(InterfaceC0962b interfaceC0962b, Qd.d receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).N0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static p323ud.d o(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                InterfaceC1169h interfaceC1169hT = ((y0) receiver).t();
                kotlin.jvm.internal.l.e(interfaceC1169hT, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return Cd.e.p((InterfaceC1166e) interfaceC1169hT);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.m o0(InterfaceC0962b interfaceC0962b, Qd.j receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC0880f0) {
                return ((AbstractC0880f0) receiver).N0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.n p(InterfaceC0962b interfaceC0962b, Qd.m receiver, int i10) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                n0 n0Var = ((y0) receiver).getParameters().get(i10);
                kotlin.jvm.internal.l.f(n0Var, "get(...)");
                return n0Var;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.j p0(InterfaceC0962b interfaceC0962b, Qd.g receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof K) {
                return ((K) receiver).W0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static List<Qd.n> q(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                List<n0> parameters = ((y0) receiver).getParameters();
                kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
                return parameters;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.i q0(InterfaceC0962b interfaceC0962b, Qd.i receiver, boolean z10) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof Qd.j) {
                return interfaceC0962b.g((Qd.j) receiver, z10);
            }
            if (!(receiver instanceof Qd.g)) {
                throw new IllegalStateException("sealed");
            }
            Qd.g gVar = (Qd.g) receiver;
            return interfaceC0962b.X(interfaceC0962b.g(interfaceC0962b.a(gVar), z10), interfaceC0962b.g(interfaceC0962b.b(gVar), z10));
        }

        public static Sc.m r(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                InterfaceC1169h interfaceC1169hT = ((y0) receiver).t();
                kotlin.jvm.internal.l.e(interfaceC1169hT, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return Sc.j.P((InterfaceC1166e) interfaceC1169hT);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.j r0(InterfaceC0962b interfaceC0962b, Qd.j receiver, boolean z10) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof AbstractC0880f0) {
                return ((AbstractC0880f0) receiver).R0(z10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Sc.m s(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                InterfaceC1169h interfaceC1169hT = ((y0) receiver).t();
                kotlin.jvm.internal.l.e(interfaceC1169hT, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return Sc.j.S((InterfaceC1166e) interfaceC1169hT);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.i t(InterfaceC0962b interfaceC0962b, Qd.n receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof n0) {
                return Rd.d.o((n0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.i u(InterfaceC0962b interfaceC0962b, Qd.l receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof E0) {
                return ((E0) receiver).getType().Q0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.n v(InterfaceC0962b interfaceC0962b, Qd.s receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof r) {
                return ((r) receiver).a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.n w(InterfaceC0962b interfaceC0962b, Qd.m receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof y0) {
                InterfaceC1169h interfaceC1169hT = ((y0) receiver).t();
                if (interfaceC1169hT instanceof n0) {
                    return (n0) interfaceC1169hT;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.i x(InterfaceC0962b interfaceC0962b, Qd.i receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof U) {
                return p383yd.k.k((U) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static List<Qd.i> y(InterfaceC0962b interfaceC0962b, Qd.n receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof n0) {
                List<U> upperBounds = ((n0) receiver).getUpperBounds();
                kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }

        public static Qd.t z(InterfaceC0962b interfaceC0962b, Qd.l receiver) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (receiver instanceof E0) {
                Q0 q0A = ((E0) receiver).a();
                kotlin.jvm.internal.l.f(q0A, "getProjectionKind(...)");
                return Qd.p.a(q0A);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + kotlin.jvm.internal.D.b(receiver.getClass())).toString());
        }
    }

    Qd.i X(Qd.j jVar, Qd.j jVar2);

    @Override // Qd.o
    Qd.j a(Qd.g gVar);

    @Override // Qd.o
    Qd.j b(Qd.g gVar);

    @Override // Qd.o
    boolean c(Qd.j jVar);

    @Override // Qd.o
    Qd.j d(Qd.i iVar);

    @Override // Qd.o
    Qd.m e(Qd.j jVar);

    @Override // Qd.o
    Qd.d f(Qd.j jVar);

    @Override // Qd.o
    Qd.j g(Qd.j jVar, boolean z10);
}
