package p290sa;

import android.content.Context;
import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Range;
import android.view.WindowManager;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p215na.C3028c;
import p262qc.n;
import p277rc.C3175i;

/* JADX INFO: compiled from: VideoCapability.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c¨\u0006\u001e"}, d2 = {"Lsa/e;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lqc/n;", "", "b", "()Lqc/n;", "videoWidth", "videoHeight", "", "d", "(II)Z", "Lsa/e$a;", "c", "()Lsa/e$a;", "", "a", "()Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lsa/e$a;", "maxResolution", "Ljava/lang/String;", "frameRates", "Lqc/n;", "screenSize", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a maxResolution;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String frameRates;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final n<Integer, Integer> screenSize;

    /* JADX INFO: compiled from: VideoCapability.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lsa/e$a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "q", "I", "d", "()I", "u", "a", "v", "w", "x", "y", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum a {
        k1080p(1080),
        k720p(720),
        k540p(540),
        k360p(360);


        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f46212A = p382yc.a.a(b());

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final int value;

        /* JADX INFO: renamed from: sa.e$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: VideoCapability.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lsa/e$a$a;", "", "<init>", "()V", "", "value", "Lsa/e$a;", "a", "(I)Lsa/e$a;", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(int value) {
                for (a aVar : a.values()) {
                    if (aVar.getValue() == value) {
                        return aVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        a(int i10) {
            this.value = i10;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getValue() {
            return this.value;
        }
    }

    public e(Context context) {
        l.g(context, "context");
        this.context = context;
        this.frameRates = "";
        this.screenSize = b();
    }

    private final n<Integer, Integer> b() {
        int iWidth;
        int iHeight = Integer.MAX_VALUE;
        try {
            iWidth = 30;
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    Object systemService = this.context.getSystemService("window");
                    l.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    Rect bounds = ((WindowManager) systemService).getCurrentWindowMetrics().getBounds();
                    l.f(bounds, "getBounds(...)");
                    iWidth = bounds.width();
                    iHeight = bounds.height();
                } else {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    Object systemService2 = this.context.getSystemService("window");
                    l.e(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                    ((WindowManager) systemService2).getDefaultDisplay().getMetrics(displayMetrics);
                    iWidth = displayMetrics.widthPixels;
                    iHeight = displayMetrics.heightPixels;
                }
            } catch (Exception e10) {
                e = e10;
                C3028c.f40820a.j(e);
            }
        } catch (Exception e11) {
            e = e11;
            iWidth = iHeight;
        }
        C3028c.f40820a.a("screen (width, height) = (" + iWidth + ", " + iHeight + ")");
        return iWidth > iHeight ? new n<>(Integer.valueOf(iWidth), Integer.valueOf(iHeight)) : new n<>(Integer.valueOf(iHeight), Integer.valueOf(iWidth));
    }

    private final boolean d(int videoWidth, int videoHeight) {
        n<Integer, Integer> nVar = this.screenSize;
        int iIntValue = nVar.a().intValue();
        int iIntValue2 = nVar.b().intValue();
        double d10 = ((double) iIntValue) / ((double) iIntValue2);
        C3028c c3028c = C3028c.f40820a;
        c3028c.a("screenSize: " + this.screenSize + ", screenRatio: " + d10);
        if (d10 > 1.7777777777777777d) {
            c3028c.a("compare shorter " + iIntValue2 + " and videoHeight " + videoHeight + ", result = " + (iIntValue2 >= videoHeight));
            if (iIntValue2 < videoHeight) {
                return false;
            }
        } else {
            c3028c.a("compare longer " + iIntValue + " and videoWidth " + videoWidth + ", result = " + (iIntValue >= videoWidth));
            if (iIntValue < videoWidth) {
                return false;
            }
        }
        return true;
    }

    public final String a() {
        if (this.maxResolution == null) {
            c();
        }
        return Zd.l.q0(String.valueOf(this.maxResolution), "k") + ": " + this.frameRates;
    }

    public final a c() {
        a aVar = this.maxResolution;
        if (aVar != null) {
            C3028c.f40820a.a("maxResolution: " + aVar + " (from cache)");
            return aVar;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        a aVarA = a.k720p;
        try {
            MediaFormat mediaFormat = new MediaFormat();
            mediaFormat.setString("mime", "video/avc");
            MediaCodecList mediaCodecList = new MediaCodecList(0);
            String strFindDecoderForFormat = mediaCodecList.findDecoderForFormat(mediaFormat);
            MediaCodecInfo[] codecInfos = mediaCodecList.getCodecInfos();
            l.f(codecInfos, "getCodecInfos(...)");
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                if (l.c(mediaCodecInfo.getName(), strFindDecoderForFormat)) {
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    l.f(supportedTypes, "getSupportedTypes(...)");
                    if (!C3175i.y(supportedTypes, "video/avc")) {
                        throw new Exception("video/avc not found");
                    }
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType("video/avc");
                    n[] nVarArr = {new n(1920, 1080), new n(1280, 720), new n(960, 540), new n(640, 360)};
                    for (int i10 = 0; i10 < 4; i10++) {
                        n nVar = nVarArr[i10];
                        int iIntValue = ((Number) nVar.a()).intValue();
                        int iIntValue2 = ((Number) nVar.b()).intValue();
                        C3028c c3028c = C3028c.f40820a;
                        c3028c.a("checking resolution: (" + iIntValue + ", " + iIntValue2 + ")");
                        if (d(iIntValue, iIntValue2)) {
                            Range<Double> achievableFrameRatesFor = capabilitiesForType.getVideoCapabilities().getAchievableFrameRatesFor(iIntValue, iIntValue2);
                            if (achievableFrameRatesFor != null) {
                                c3028c.a("range: " + achievableFrameRatesFor);
                                if (((Number) achievableFrameRatesFor.getLower()).doubleValue() / ((double) 2) >= 30.0d) {
                                    aVarA = a.INSTANCE.a(iIntValue2);
                                    this.frameRates = achievableFrameRatesFor.toString();
                                    C3028c.f40820a.a("maxResolution: " + aVarA + ", frameRates: " + this.frameRates + ", elapsed " + (System.currentTimeMillis() - jCurrentTimeMillis) + " [ms]");
                                    this.maxResolution = aVarA;
                                    return aVarA;
                                }
                            }
                        } else {
                            c3028c.a("video resolution is larger than screen.");
                        }
                    }
                    aVarA = a.k360p;
                    C3028c.f40820a.a("maxResolution: " + aVarA + ", frameRates: " + this.frameRates + ", elapsed " + (System.currentTimeMillis() - jCurrentTimeMillis) + " [ms]");
                    this.maxResolution = aVarA;
                    return aVarA;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Exception e10) {
            C3028c.f40820a.d(e10);
        }
    }
}
