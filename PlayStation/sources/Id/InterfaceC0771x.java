package Id;

import Md.AbstractC0880f0;

/* JADX INFO: renamed from: Id.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0771x {

    /* JADX INFO: renamed from: Id.x$a */
    /* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
    public static final class a implements InterfaceC0771x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4082a = new a();

        private a() {
        }

        @Override // Id.InterfaceC0771x
        public Md.U a(p248pd.q proto, String flexibleId, AbstractC0880f0 lowerBound, AbstractC0880f0 upperBound) {
            kotlin.jvm.internal.l.g(proto, "proto");
            kotlin.jvm.internal.l.g(flexibleId, "flexibleId");
            kotlin.jvm.internal.l.g(lowerBound, "lowerBound");
            kotlin.jvm.internal.l.g(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    Md.U a(p248pd.q qVar, String str, AbstractC0880f0 abstractC0880f0, AbstractC0880f0 abstractC0880f1);
}
