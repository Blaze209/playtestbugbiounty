package Md;

/* JADX INFO: renamed from: Md.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0903r0 {

    /* JADX INFO: renamed from: Md.r0$a */
    /* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
    public static final class a implements InterfaceC0903r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6188a = new a();

        private a() {
        }

        @Override // Md.InterfaceC0903r0
        public void a(Vc.m0 typeAlias) {
            kotlin.jvm.internal.l.g(typeAlias, "typeAlias");
        }

        @Override // Md.InterfaceC0903r0
        public void b(Wc.c annotation) {
            kotlin.jvm.internal.l.g(annotation, "annotation");
        }

        @Override // Md.InterfaceC0903r0
        public void c(Vc.m0 typeAlias, Vc.n0 n0Var, U substitutedArgument) {
            kotlin.jvm.internal.l.g(typeAlias, "typeAlias");
            kotlin.jvm.internal.l.g(substitutedArgument, "substitutedArgument");
        }

        @Override // Md.InterfaceC0903r0
        public void d(J0 substitutor, U unsubstitutedArgument, U argument, Vc.n0 typeParameter) {
            kotlin.jvm.internal.l.g(substitutor, "substitutor");
            kotlin.jvm.internal.l.g(unsubstitutedArgument, "unsubstitutedArgument");
            kotlin.jvm.internal.l.g(argument, "argument");
            kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
        }
    }

    void a(Vc.m0 m0Var);

    void b(Wc.c cVar);

    void c(Vc.m0 m0Var, Vc.n0 n0Var, U u10);

    void d(J0 j10, U u10, U u11, Vc.n0 n0Var);
}
