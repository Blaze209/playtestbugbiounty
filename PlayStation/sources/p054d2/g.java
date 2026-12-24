package p054d2;

import Z0.C1276u;
import java.util.Objects;
import p086f2.a;
import p117h2.b;
import p147j2.d;

/* JADX INFO: compiled from: DefaultSubtitleParserFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements r.a {
    @Override // d2.r.a
    public r a(C1276u c1276u) {
        String str = c1276u.f12337n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new a(c1276u.f12340q);
                case "application/pgs":
                    return new p102g2.a();
                case "application/x-mp4-vtt":
                    return new p177l2.a();
                case "text/vtt":
                    return new p177l2.g();
                case "application/x-quicktime-tx3g":
                    return new p162k2.a(c1276u.f12340q);
                case "text/x-ssa":
                    return new b(c1276u.f12340q);
                case "application/x-subrip":
                    return new p132i2.a();
                case "application/ttml+xml":
                    return new d();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // d2.r.a
    public boolean b(C1276u c1276u) {
        String str = c1276u.f12337n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // d2.r.a
    public int c(C1276u c1276u) {
        String str = c1276u.f12337n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }
}
