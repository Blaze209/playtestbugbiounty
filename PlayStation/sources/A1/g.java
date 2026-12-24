package A1;

import Z0.C1276u;
import java.util.Objects;
import p054d2.k;
import p054d2.r;

/* JADX INFO: compiled from: SubtitleDecoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f432a = new a();

    /* JADX INFO: compiled from: SubtitleDecoderFactory.java */
    class a implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p054d2.g f433b = new p054d2.g();

        a() {
        }

        @Override // A1.g
        public boolean b(C1276u c1276u) {
            String str = c1276u.f12337n;
            return this.f433b.b(c1276u) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }

        @Override // A1.g
        public k c(C1276u c1276u) {
            String str = c1276u.f12337n;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new p070e2.a(str, c1276u.f12318G, 16000L);
                    case "application/cea-708":
                        return new p070e2.c(c1276u.f12318G, c1276u.f12340q);
                }
            }
            if (!this.f433b.b(c1276u)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            r rVarA = this.f433b.a(c1276u);
            return new b(rVarA.getClass().getSimpleName() + "Decoder", rVarA);
        }
    }

    boolean b(C1276u c1276u);

    k c(C1276u c1276u);
}
