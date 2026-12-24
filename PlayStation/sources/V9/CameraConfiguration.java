package V9;

import X9.CameraDeviceFormat;
import android.util.Range;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: V9.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: CameraConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 i2\u00020\u0001:\n0IJA3?C>&;Bé\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u0012\u0012\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\u0004\b$\u0010%Jò\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u00122\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0004HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020\u00122\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010/\u001a\u0004\b0\u0010)\"\u0004\b1\u00102R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00104\u001a\u0004\b9\u00106\"\u0004\b:\u00108R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u00106\"\u0004\b=\u00108R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00104\u001a\u0004\b?\u00106\"\u0004\b@\u00108R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00104\u001a\u0004\b;\u00106\"\u0004\bB\u00108R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010L\u001a\u0004\b>\u0010M\"\u0004\bN\u0010OR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010U\u001a\u0004\bI\u0010V\"\u0004\bW\u0010XR\"\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010L\u001a\u0004\bA\u0010M\"\u0004\bY\u0010OR\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bC\u0010f\"\u0004\bg\u0010hR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010S\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010!\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010L\u001a\u0004\bm\u0010M\"\u0004\bn\u0010OR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u00104\u001a\u0004\bo\u00106\"\u0004\bp\u00108R\u0019\u0010s\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010q8F¢\u0006\u0006\u001a\u0004\bd\u0010r¨\u0006t"}, d2 = {"LV9/a;", "", "", "cameraId", "LV9/a$g;", "LV9/a$i;", "preview", "LV9/a$h;", "photo", "LV9/a$j;", "video", "LV9/a$f;", "frameProcessor", "LV9/a$c;", "codeScanner", "", "minFps", "maxFps", "", "enableLocation", "LX9/j;", "outputOrientation", "LX9/b;", "format", "enableLowLightBoost", "LX9/u;", "torch", "LX9/y;", "videoStabilizationMode", "", "exposure", "", "zoom", "isActive", "LV9/a$b;", "audio", "<init>", "(Ljava/lang/String;LV9/a$g;LV9/a$g;LV9/a$g;LV9/a$g;LV9/a$g;Ljava/lang/Integer;Ljava/lang/Integer;ZLX9/j;LX9/b;ZLX9/u;LX9/y;Ljava/lang/Double;FZLV9/a$g;)V", "a", "(Ljava/lang/String;LV9/a$g;LV9/a$g;LV9/a$g;LV9/a$g;LV9/a$g;Ljava/lang/Integer;Ljava/lang/Integer;ZLX9/j;LX9/b;ZLX9/u;LX9/y;Ljava/lang/Double;FZLV9/a$g;)LV9/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "w", "(Ljava/lang/String;)V", "b", "LV9/a$g;", "n", "()LV9/a$g;", "H", "(LV9/a$g;)V", "m", "G", "d", "q", "J", "e", "i", "C", "f", "x", "g", "Ljava/lang/Integer;", "k", "()Ljava/lang/Integer;", "E", "(Ljava/lang/Integer;)V", "h", "j", "D", "Z", "()Z", "y", "(Z)V", "LX9/j;", "l", "()LX9/j;", "F", "(LX9/j;)V", "LX9/b;", "()LX9/b;", "B", "(LX9/b;)V", "z", "LX9/u;", "p", "()LX9/u;", "I", "(LX9/u;)V", "LX9/y;", "r", "()LX9/y;", "setVideoStabilizationMode", "(LX9/y;)V", "o", "Ljava/lang/Double;", "()Ljava/lang/Double;", "A", "(Ljava/lang/Double;)V", "s", "()F", "K", "(F)V", "t", "u", "getAudio", "v", "Landroid/util/Range;", "()Landroid/util/Range;", "targetFpsRange", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CameraConfiguration {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String cameraId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private g<Preview> preview;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private g<Photo> photo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private g<Video> video;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private g<FrameProcessor> frameProcessor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private g<CodeScanner> codeScanner;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private Integer minFps;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private Integer maxFps;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean enableLocation;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private X9.j outputOrientation;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private CameraDeviceFormat format;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean enableLowLightBoost;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private X9.u torch;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private X9.y videoStabilizationMode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private Double exposure;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private float zoom;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isActive;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private g<Audio> audio;

    /* JADX INFO: renamed from: V9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LV9/a$a;", "", "<init>", "()V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0141a extends Throwable {
    }

    /* JADX INFO: renamed from: V9.a$b, reason: from toString */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LV9/a$b;", "", "Lqc/E;", "nothing", "<init>", "(Lqc/E;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lqc/E;", "getNothing", "()Lqc/E;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Audio {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final p262qc.E nothing;

        public Audio(p262qc.E nothing) {
            kotlin.jvm.internal.l.g(nothing, "nothing");
            this.nothing = nothing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Audio) && kotlin.jvm.internal.l.c(this.nothing, ((Audio) other).nothing);
        }

        public int hashCode() {
            return this.nothing.hashCode();
        }

        public String toString() {
            return "Audio(nothing=" + this.nothing + ")";
        }
    }

    /* JADX INFO: renamed from: V9.a$c, reason: from toString */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LV9/a$c;", "", "", "LX9/d;", "codeTypes", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CodeScanner {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<X9.d> codeTypes;

        /* JADX WARN: Multi-variable type inference failed */
        public CodeScanner(List<? extends X9.d> codeTypes) {
            kotlin.jvm.internal.l.g(codeTypes, "codeTypes");
            this.codeTypes = codeTypes;
        }

        public final List<X9.d> a() {
            return this.codeTypes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CodeScanner) && kotlin.jvm.internal.l.c(this.codeTypes, ((CodeScanner) other).codeTypes);
        }

        public int hashCode() {
            return this.codeTypes.hashCode();
        }

        public String toString() {
            return "CodeScanner(codeTypes=" + this.codeTypes + ")";
        }
    }

    /* JADX INFO: renamed from: V9.a$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LV9/a$d;", "", "<init>", "()V", "LV9/a;", "other", "a", "(LV9/a;)LV9/a;", "left", "right", "LV9/a$e;", "b", "(LV9/a;LV9/a;)LV9/a$e;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CameraConfiguration a(CameraConfiguration other) {
            CameraConfiguration cameraConfigurationB;
            return (other == null || (cameraConfigurationB = CameraConfiguration.b(other, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, 0.0f, false, null, 262143, null)) == null) ? new CameraConfiguration(null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, 0.0f, false, null, 262143, null) : cameraConfigurationB;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
        public final Difference b(CameraConfiguration left, CameraConfiguration right) {
            boolean z10;
            boolean z11;
            kotlin.jvm.internal.l.g(right, "right");
            boolean z12 = false;
            boolean z13 = (kotlin.jvm.internal.l.c(left != null ? left.m() : null, right.m()) && kotlin.jvm.internal.l.c(left.q(), right.q()) && left.getEnableLowLightBoost() == right.getEnableLowLightBoost() && left.getVideoStabilizationMode() == right.getVideoStabilizationMode() && kotlin.jvm.internal.l.c(left.i(), right.i()) && kotlin.jvm.internal.l.c(left.d(), right.d()) && kotlin.jvm.internal.l.c(left.n(), right.n()) && kotlin.jvm.internal.l.c(left.getFormat(), right.getFormat()) && kotlin.jvm.internal.l.c(left.getMinFps(), right.getMinFps()) && kotlin.jvm.internal.l.c(left.getMaxFps(), right.getMaxFps())) ? false : true;
            if (z13) {
                z10 = true;
            } else {
                if (kotlin.jvm.internal.l.c(left != null ? left.getCameraId() : null, right.getCameraId())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            if (z10) {
                z11 = true;
            } else {
                if ((left != null ? left.getTorch() : null) == right.getTorch() && left.getZoom() == right.getZoom() && kotlin.jvm.internal.l.a(left.getExposure(), right.getExposure())) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            }
            boolean z14 = !(left != null && left.getIsActive() == right.getIsActive());
            boolean z15 = (left != null ? left.getOutputOrientation() : null) != right.getOutputOrientation();
            if (left != null && left.getEnableLocation() == right.getEnableLocation()) {
                z12 = true;
            }
            return new Difference(z10, z13, z11, z14, z15, !z12);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: V9.a$e, reason: from toString */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u001d\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001e"}, d2 = {"LV9/a$e;", "", "", "deviceChanged", "outputsChanged", "sidePropsChanged", "isActiveChanged", "orientationChanged", "locationChanged", "<init>", "(ZZZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "e", "c", "f", "d", "g", "hasChanges", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Difference {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean deviceChanged;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean outputsChanged;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean sidePropsChanged;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isActiveChanged;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean orientationChanged;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean locationChanged;

        public Difference(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            this.deviceChanged = z10;
            this.outputsChanged = z11;
            this.sidePropsChanged = z12;
            this.isActiveChanged = z13;
            this.orientationChanged = z14;
            this.locationChanged = z15;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDeviceChanged() {
            return this.deviceChanged;
        }

        public final boolean b() {
            return this.deviceChanged || this.outputsChanged || this.sidePropsChanged || this.isActiveChanged || this.orientationChanged || this.locationChanged;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getLocationChanged() {
            return this.locationChanged;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getOrientationChanged() {
            return this.orientationChanged;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getOutputsChanged() {
            return this.outputsChanged;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Difference)) {
                return false;
            }
            Difference difference = (Difference) other;
            return this.deviceChanged == difference.deviceChanged && this.outputsChanged == difference.outputsChanged && this.sidePropsChanged == difference.sidePropsChanged && this.isActiveChanged == difference.isActiveChanged && this.orientationChanged == difference.orientationChanged && this.locationChanged == difference.locationChanged;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getSidePropsChanged() {
            return this.sidePropsChanged;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsActiveChanged() {
            return this.isActiveChanged;
        }

        public int hashCode() {
            return (((((((((Boolean.hashCode(this.deviceChanged) * 31) + Boolean.hashCode(this.outputsChanged)) * 31) + Boolean.hashCode(this.sidePropsChanged)) * 31) + Boolean.hashCode(this.isActiveChanged)) * 31) + Boolean.hashCode(this.orientationChanged)) * 31) + Boolean.hashCode(this.locationChanged);
        }

        public String toString() {
            return "Difference(deviceChanged=" + this.deviceChanged + ", outputsChanged=" + this.outputsChanged + ", sidePropsChanged=" + this.sidePropsChanged + ", isActiveChanged=" + this.isActiveChanged + ", orientationChanged=" + this.orientationChanged + ", locationChanged=" + this.locationChanged + ")";
        }
    }

    /* JADX INFO: renamed from: V9.a$f, reason: from toString */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"LV9/a$f;", "", "", "isMirrored", "LX9/l;", "pixelFormat", "<init>", "(ZLX9/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "LX9/l;", "()LX9/l;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FrameProcessor {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isMirrored;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final X9.l pixelFormat;

        public FrameProcessor(boolean z10, X9.l pixelFormat) {
            kotlin.jvm.internal.l.g(pixelFormat, "pixelFormat");
            this.isMirrored = z10;
            this.pixelFormat = pixelFormat;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final X9.l getPixelFormat() {
            return this.pixelFormat;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FrameProcessor)) {
                return false;
            }
            FrameProcessor frameProcessor = (FrameProcessor) other;
            return this.isMirrored == frameProcessor.isMirrored && this.pixelFormat == frameProcessor.pixelFormat;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isMirrored) * 31) + this.pixelFormat.hashCode();
        }

        public String toString() {
            return "FrameProcessor(isMirrored=" + this.isMirrored + ", pixelFormat=" + this.pixelFormat + ")";
        }
    }

    /* JADX INFO: renamed from: V9.a$g */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"LV9/a$g;", "T", "", "<init>", "()V", "a", "b", "LV9/a$g$a;", "LV9/a$g$b;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class g<T> {

        /* JADX INFO: renamed from: V9.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CameraConfiguration.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \n*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LV9/a$g$a;", "T", "LV9/a$g;", "<init>", "()V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0142a<T> extends g<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: V9.a$g$a$a, reason: collision with other inner class name and from kotlin metadata */
            /* JADX INFO: compiled from: CameraConfiguration.kt */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005\"\u0004\b\u0002\u0010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LV9/a$g$a$a;", "", "<init>", "()V", "T", "LV9/a$g$a;", "a", "()LV9/a$g$a;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final <T> C0142a<T> a() {
                    return new C0142a<>(null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ C0142a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public boolean equals(Object other) {
                return other instanceof C0142a;
            }

            private C0142a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: V9.a$g$b */
        /* JADX INFO: compiled from: CameraConfiguration.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u000e*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"LV9/a$g$b;", "T", "LV9/a$g;", "config", "<init>", "(Ljava/lang/Object;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b<T> extends g<T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final T config;

            /* JADX INFO: renamed from: V9.a$g$b$a, reason: collision with other inner class name and from kotlin metadata */
            /* JADX INFO: compiled from: CameraConfiguration.kt */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\"\u0004\b\u0002\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LV9/a$g$b$a;", "", "<init>", "()V", "T", "config", "LV9/a$g$b;", "a", "(Ljava/lang/Object;)LV9/a$g$b;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final <T> b<T> a(T config) {
                    return new b<>(config, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ b(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj);
            }

            public final T a() {
                return this.config;
            }

            public boolean equals(Object other) {
                return (other instanceof b) && kotlin.jvm.internal.l.c(this.config, ((b) other).config);
            }

            private b(T t10) {
                super(null);
                this.config = t10;
            }
        }

        public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private g() {
        }
    }

    /* JADX INFO: renamed from: V9.a$h, reason: from toString */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, d2 = {"LV9/a$h;", "", "", "isMirrored", "enableHdr", "LX9/o;", "photoQualityBalance", "<init>", "(ZZLX9/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "getEnableHdr", "c", "LX9/o;", "()LX9/o;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Photo {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isMirrored;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean enableHdr;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final X9.o photoQualityBalance;

        public Photo(boolean z10, boolean z11, X9.o photoQualityBalance) {
            kotlin.jvm.internal.l.g(photoQualityBalance, "photoQualityBalance");
            this.isMirrored = z10;
            this.enableHdr = z11;
            this.photoQualityBalance = photoQualityBalance;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final X9.o getPhotoQualityBalance() {
            return this.photoQualityBalance;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsMirrored() {
            return this.isMirrored;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Photo)) {
                return false;
            }
            Photo photo = (Photo) other;
            return this.isMirrored == photo.isMirrored && this.enableHdr == photo.enableHdr && this.photoQualityBalance == photo.photoQualityBalance;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isMirrored) * 31) + Boolean.hashCode(this.enableHdr)) * 31) + this.photoQualityBalance.hashCode();
        }

        public String toString() {
            return "Photo(isMirrored=" + this.isMirrored + ", enableHdr=" + this.enableHdr + ", photoQualityBalance=" + this.photoQualityBalance + ")";
        }
    }

    /* JADX INFO: renamed from: V9.a$i, reason: from toString */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LV9/a$i;", "", "Lx/r0$c;", "surfaceProvider", "<init>", "(Lx/r0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lx/r0$c;", "()Lx/r0$c;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Preview {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final x.r0.c surfaceProvider;

        public Preview(x.r0.c surfaceProvider) {
            kotlin.jvm.internal.l.g(surfaceProvider, "surfaceProvider");
            this.surfaceProvider = surfaceProvider;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final x.r0.c getSurfaceProvider() {
            return this.surfaceProvider;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Preview) && kotlin.jvm.internal.l.c(this.surfaceProvider, ((Preview) other).surfaceProvider);
        }

        public int hashCode() {
            return this.surfaceProvider.hashCode();
        }

        public String toString() {
            return "Preview(surfaceProvider=" + this.surfaceProvider + ")";
        }
    }

    /* JADX INFO: renamed from: V9.a$j, reason: from toString */
    /* JADX INFO: compiled from: CameraConfiguration.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"LV9/a$j;", "", "", "isMirrored", "enableHdr", "", "bitRateOverride", "bitRateMultiplier", "<init>", "(ZZLjava/lang/Double;Ljava/lang/Double;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "d", "()Z", "b", "c", "Ljava/lang/Double;", "()Ljava/lang/Double;", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Video {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isMirrored;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean enableHdr;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final Double bitRateOverride;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final Double bitRateMultiplier;

        public Video(boolean z10, boolean z11, Double d10, Double d11) {
            this.isMirrored = z10;
            this.enableHdr = z11;
            this.bitRateOverride = d10;
            this.bitRateMultiplier = d11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Double getBitRateMultiplier() {
            return this.bitRateMultiplier;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Double getBitRateOverride() {
            return this.bitRateOverride;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getEnableHdr() {
            return this.enableHdr;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsMirrored() {
            return this.isMirrored;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Video)) {
                return false;
            }
            Video video = (Video) other;
            return this.isMirrored == video.isMirrored && this.enableHdr == video.enableHdr && kotlin.jvm.internal.l.c(this.bitRateOverride, video.bitRateOverride) && kotlin.jvm.internal.l.c(this.bitRateMultiplier, video.bitRateMultiplier);
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.isMirrored) * 31) + Boolean.hashCode(this.enableHdr)) * 31;
            Double d10 = this.bitRateOverride;
            int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
            Double d11 = this.bitRateMultiplier;
            return iHashCode2 + (d11 != null ? d11.hashCode() : 0);
        }

        public String toString() {
            return "Video(isMirrored=" + this.isMirrored + ", enableHdr=" + this.enableHdr + ", bitRateOverride=" + this.bitRateOverride + ", bitRateMultiplier=" + this.bitRateMultiplier + ")";
        }
    }

    public CameraConfiguration() {
        this(null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, 0.0f, false, null, 262143, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CameraConfiguration b(CameraConfiguration cameraConfiguration, String str, g gVar, g gVar2, g gVar3, g gVar4, g gVar5, Integer num, Integer num2, boolean z10, X9.j jVar, CameraDeviceFormat cameraDeviceFormat, boolean z11, X9.u uVar, X9.y yVar, Double d10, float f10, boolean z12, g gVar6, int i10, Object obj) {
        return cameraConfiguration.a((i10 & 1) != 0 ? cameraConfiguration.cameraId : str, (i10 & 2) != 0 ? cameraConfiguration.preview : gVar, (i10 & 4) != 0 ? cameraConfiguration.photo : gVar2, (i10 & 8) != 0 ? cameraConfiguration.video : gVar3, (i10 & 16) != 0 ? cameraConfiguration.frameProcessor : gVar4, (i10 & 32) != 0 ? cameraConfiguration.codeScanner : gVar5, (i10 & 64) != 0 ? cameraConfiguration.minFps : num, (i10 & 128) != 0 ? cameraConfiguration.maxFps : num2, (i10 & 256) != 0 ? cameraConfiguration.enableLocation : z10, (i10 & 512) != 0 ? cameraConfiguration.outputOrientation : jVar, (i10 & 1024) != 0 ? cameraConfiguration.format : cameraDeviceFormat, (i10 & 2048) != 0 ? cameraConfiguration.enableLowLightBoost : z11, (i10 & 4096) != 0 ? cameraConfiguration.torch : uVar, (i10 & 8192) != 0 ? cameraConfiguration.videoStabilizationMode : yVar, (i10 & 16384) != 0 ? cameraConfiguration.exposure : d10, (i10 & 32768) != 0 ? cameraConfiguration.zoom : f10, (i10 & 65536) != 0 ? cameraConfiguration.isActive : z12, (i10 & 131072) != 0 ? cameraConfiguration.audio : gVar6);
    }

    public final void A(Double d10) {
        this.exposure = d10;
    }

    public final void B(CameraDeviceFormat cameraDeviceFormat) {
        this.format = cameraDeviceFormat;
    }

    public final void C(g<FrameProcessor> gVar) {
        kotlin.jvm.internal.l.g(gVar, "<set-?>");
        this.frameProcessor = gVar;
    }

    public final void D(Integer num) {
        this.maxFps = num;
    }

    public final void E(Integer num) {
        this.minFps = num;
    }

    public final void F(X9.j jVar) {
        kotlin.jvm.internal.l.g(jVar, "<set-?>");
        this.outputOrientation = jVar;
    }

    public final void G(g<Photo> gVar) {
        kotlin.jvm.internal.l.g(gVar, "<set-?>");
        this.photo = gVar;
    }

    public final void H(g<Preview> gVar) {
        kotlin.jvm.internal.l.g(gVar, "<set-?>");
        this.preview = gVar;
    }

    public final void I(X9.u uVar) {
        kotlin.jvm.internal.l.g(uVar, "<set-?>");
        this.torch = uVar;
    }

    public final void J(g<Video> gVar) {
        kotlin.jvm.internal.l.g(gVar, "<set-?>");
        this.video = gVar;
    }

    public final void K(float f10) {
        this.zoom = f10;
    }

    public final CameraConfiguration a(String cameraId, g<Preview> preview, g<Photo> photo, g<Video> video, g<FrameProcessor> frameProcessor, g<CodeScanner> codeScanner, Integer minFps, Integer maxFps, boolean enableLocation, X9.j outputOrientation, CameraDeviceFormat format, boolean enableLowLightBoost, X9.u torch, X9.y videoStabilizationMode, Double exposure, float zoom, boolean isActive, g<Audio> audio) {
        kotlin.jvm.internal.l.g(preview, "preview");
        kotlin.jvm.internal.l.g(photo, "photo");
        kotlin.jvm.internal.l.g(video, "video");
        kotlin.jvm.internal.l.g(frameProcessor, "frameProcessor");
        kotlin.jvm.internal.l.g(codeScanner, "codeScanner");
        kotlin.jvm.internal.l.g(outputOrientation, "outputOrientation");
        kotlin.jvm.internal.l.g(torch, "torch");
        kotlin.jvm.internal.l.g(videoStabilizationMode, "videoStabilizationMode");
        kotlin.jvm.internal.l.g(audio, "audio");
        return new CameraConfiguration(cameraId, preview, photo, video, frameProcessor, codeScanner, minFps, maxFps, enableLocation, outputOrientation, format, enableLowLightBoost, torch, videoStabilizationMode, exposure, zoom, isActive, audio);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCameraId() {
        return this.cameraId;
    }

    public final g<CodeScanner> d() {
        return this.codeScanner;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getEnableLocation() {
        return this.enableLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraConfiguration)) {
            return false;
        }
        CameraConfiguration cameraConfiguration = (CameraConfiguration) other;
        return kotlin.jvm.internal.l.c(this.cameraId, cameraConfiguration.cameraId) && kotlin.jvm.internal.l.c(this.preview, cameraConfiguration.preview) && kotlin.jvm.internal.l.c(this.photo, cameraConfiguration.photo) && kotlin.jvm.internal.l.c(this.video, cameraConfiguration.video) && kotlin.jvm.internal.l.c(this.frameProcessor, cameraConfiguration.frameProcessor) && kotlin.jvm.internal.l.c(this.codeScanner, cameraConfiguration.codeScanner) && kotlin.jvm.internal.l.c(this.minFps, cameraConfiguration.minFps) && kotlin.jvm.internal.l.c(this.maxFps, cameraConfiguration.maxFps) && this.enableLocation == cameraConfiguration.enableLocation && this.outputOrientation == cameraConfiguration.outputOrientation && kotlin.jvm.internal.l.c(this.format, cameraConfiguration.format) && this.enableLowLightBoost == cameraConfiguration.enableLowLightBoost && this.torch == cameraConfiguration.torch && this.videoStabilizationMode == cameraConfiguration.videoStabilizationMode && kotlin.jvm.internal.l.c(this.exposure, cameraConfiguration.exposure) && Float.compare(this.zoom, cameraConfiguration.zoom) == 0 && this.isActive == cameraConfiguration.isActive && kotlin.jvm.internal.l.c(this.audio, cameraConfiguration.audio);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getEnableLowLightBoost() {
        return this.enableLowLightBoost;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Double getExposure() {
        return this.exposure;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final CameraDeviceFormat getFormat() {
        return this.format;
    }

    public int hashCode() {
        String str = this.cameraId;
        int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + this.preview.hashCode()) * 31) + this.photo.hashCode()) * 31) + this.video.hashCode()) * 31) + this.frameProcessor.hashCode()) * 31) + this.codeScanner.hashCode()) * 31;
        Integer num = this.minFps;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxFps;
        int iHashCode3 = (((((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + Boolean.hashCode(this.enableLocation)) * 31) + this.outputOrientation.hashCode()) * 31;
        CameraDeviceFormat cameraDeviceFormat = this.format;
        int iHashCode4 = (((((((iHashCode3 + (cameraDeviceFormat == null ? 0 : cameraDeviceFormat.hashCode())) * 31) + Boolean.hashCode(this.enableLowLightBoost)) * 31) + this.torch.hashCode()) * 31) + this.videoStabilizationMode.hashCode()) * 31;
        Double d10 = this.exposure;
        return ((((((iHashCode4 + (d10 != null ? d10.hashCode() : 0)) * 31) + Float.hashCode(this.zoom)) * 31) + Boolean.hashCode(this.isActive)) * 31) + this.audio.hashCode();
    }

    public final g<FrameProcessor> i() {
        return this.frameProcessor;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getMaxFps() {
        return this.maxFps;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Integer getMinFps() {
        return this.minFps;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final X9.j getOutputOrientation() {
        return this.outputOrientation;
    }

    public final g<Photo> m() {
        return this.photo;
    }

    public final g<Preview> n() {
        return this.preview;
    }

    public final Range<Integer> o() {
        Integer num;
        Integer num2 = this.minFps;
        if (num2 == null || (num = this.maxFps) == null) {
            return null;
        }
        return new Range<>(num2, num);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final X9.u getTorch() {
        return this.torch;
    }

    public final g<Video> q() {
        return this.video;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final X9.y getVideoStabilizationMode() {
        return this.videoStabilizationMode;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final float getZoom() {
        return this.zoom;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public String toString() {
        return "CameraConfiguration(cameraId=" + this.cameraId + ", preview=" + this.preview + ", photo=" + this.photo + ", video=" + this.video + ", frameProcessor=" + this.frameProcessor + ", codeScanner=" + this.codeScanner + ", minFps=" + this.minFps + ", maxFps=" + this.maxFps + ", enableLocation=" + this.enableLocation + ", outputOrientation=" + this.outputOrientation + ", format=" + this.format + ", enableLowLightBoost=" + this.enableLowLightBoost + ", torch=" + this.torch + ", videoStabilizationMode=" + this.videoStabilizationMode + ", exposure=" + this.exposure + ", zoom=" + this.zoom + ", isActive=" + this.isActive + ", audio=" + this.audio + ")";
    }

    public final void u(boolean z10) {
        this.isActive = z10;
    }

    public final void v(g<Audio> gVar) {
        kotlin.jvm.internal.l.g(gVar, "<set-?>");
        this.audio = gVar;
    }

    public final void w(String str) {
        this.cameraId = str;
    }

    public final void x(g<CodeScanner> gVar) {
        kotlin.jvm.internal.l.g(gVar, "<set-?>");
        this.codeScanner = gVar;
    }

    public final void y(boolean z10) {
        this.enableLocation = z10;
    }

    public final void z(boolean z10) {
        this.enableLowLightBoost = z10;
    }

    public CameraConfiguration(String str, g<Preview> preview, g<Photo> photo, g<Video> video, g<FrameProcessor> frameProcessor, g<CodeScanner> codeScanner, Integer num, Integer num2, boolean z10, X9.j outputOrientation, CameraDeviceFormat cameraDeviceFormat, boolean z11, X9.u torch, X9.y videoStabilizationMode, Double d10, float f10, boolean z12, g<Audio> audio) {
        kotlin.jvm.internal.l.g(preview, "preview");
        kotlin.jvm.internal.l.g(photo, "photo");
        kotlin.jvm.internal.l.g(video, "video");
        kotlin.jvm.internal.l.g(frameProcessor, "frameProcessor");
        kotlin.jvm.internal.l.g(codeScanner, "codeScanner");
        kotlin.jvm.internal.l.g(outputOrientation, "outputOrientation");
        kotlin.jvm.internal.l.g(torch, "torch");
        kotlin.jvm.internal.l.g(videoStabilizationMode, "videoStabilizationMode");
        kotlin.jvm.internal.l.g(audio, "audio");
        this.cameraId = str;
        this.preview = preview;
        this.photo = photo;
        this.video = video;
        this.frameProcessor = frameProcessor;
        this.codeScanner = codeScanner;
        this.minFps = num;
        this.maxFps = num2;
        this.enableLocation = z10;
        this.outputOrientation = outputOrientation;
        this.format = cameraDeviceFormat;
        this.enableLowLightBoost = z11;
        this.torch = torch;
        this.videoStabilizationMode = videoStabilizationMode;
        this.exposure = d10;
        this.zoom = f10;
        this.isActive = z12;
        this.audio = audio;
    }

    public /* synthetic */ CameraConfiguration(String str, g gVar, g gVar2, g gVar3, g gVar4, g gVar5, Integer num, Integer num2, boolean z10, X9.j jVar, CameraDeviceFormat cameraDeviceFormat, boolean z11, X9.u uVar, X9.y yVar, Double d10, float f10, boolean z12, g gVar6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? g.C0142a.INSTANCE.a() : gVar, (i10 & 4) != 0 ? g.C0142a.INSTANCE.a() : gVar2, (i10 & 8) != 0 ? g.C0142a.INSTANCE.a() : gVar3, (i10 & 16) != 0 ? g.C0142a.INSTANCE.a() : gVar4, (i10 & 32) != 0 ? g.C0142a.INSTANCE.a() : gVar5, (i10 & 64) != 0 ? null : num, (i10 & 128) != 0 ? null : num2, (i10 & 256) != 0 ? false : z10, (i10 & 512) != 0 ? X9.j.DEVICE : jVar, (i10 & 1024) != 0 ? null : cameraDeviceFormat, (i10 & 2048) != 0 ? false : z11, (i10 & 4096) != 0 ? X9.u.OFF : uVar, (i10 & 8192) != 0 ? X9.y.OFF : yVar, (i10 & 16384) != 0 ? null : d10, (i10 & 32768) != 0 ? 1.0f : f10, (i10 & 65536) != 0 ? false : z12, (i10 & 131072) != 0 ? g.C0142a.INSTANCE.a() : gVar6);
    }
}
