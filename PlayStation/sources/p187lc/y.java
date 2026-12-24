package p187lc;

/* JADX INFO: compiled from: Defines.java */
/* JADX INFO: loaded from: classes2.dex */
public enum y {
    GetURL("v1/url"),
    GetApp("v1/app-link-settings"),
    RegisterInstall("v1/install"),
    RegisterOpen("v1/open"),
    ContentEvent("v1/content-events"),
    TrackStandardEvent("v2/event/standard"),
    TrackCustomEvent("v2/event/custom"),
    GetLATD("v1/cpid/latd"),
    QRCode("v1/qr-code");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f39756q;

    y(String str) {
        this.f39756q = str;
    }

    public String d() {
        return this.f39756q;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f39756q;
    }
}
