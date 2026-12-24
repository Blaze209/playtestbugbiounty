package p314u4;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.BuildConfig;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: SVGParser.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f47326d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p314u4.g f47323a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u4.g.J f47324b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f47325c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f47327e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f47328f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private StringBuilder f47329g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f47330h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private StringBuilder f47331i = null;

    /* JADX INFO: compiled from: SVGParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f47333b;

        static {
            int[] iArr = new int[g.values().length];
            f47333b = iArr;
            try {
                iArr[g.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47333b[g.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47333b[g.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f47333b[g.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47333b[g.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f47333b[g.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f47333b[g.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f47333b[g.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f47333b[g.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f47333b[g.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f47333b[g.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f47333b[g.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f47333b[g.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f47333b[g.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f47333b[g.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f47333b[g.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f47333b[g.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f47333b[g.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f47333b[g.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f47333b[g.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f47333b[g.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f47333b[g.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f47333b[g.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f47333b[g.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f47333b[g.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f47333b[g.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f47333b[g.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f47333b[g.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f47333b[g.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f47333b[g.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f47333b[g.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f47333b[g.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f47333b[g.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f47333b[g.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f47333b[g.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f47333b[g.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f47333b[g.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f47333b[g.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f47333b[g.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f47333b[g.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f47333b[g.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f47333b[g.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f47333b[g.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f47333b[g.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f47333b[g.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f47333b[g.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f47333b[g.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f47333b[g.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f47333b[g.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f47333b[g.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f47333b[g.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f47333b[g.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f47333b[g.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f47333b[g.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f47333b[g.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f47333b[g.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f47333b[g.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f47333b[g.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f47333b[g.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f47333b[g.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f47333b[g.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f47333b[g.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f47333b[g.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f47333b[g.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f47333b[g.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f47333b[g.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f47333b[g.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f47333b[g.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f47333b[g.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f47333b[g.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f47333b[g.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f47333b[g.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f47333b[g.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f47333b[g.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f47333b[g.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f47333b[g.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f47333b[g.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f47333b[g.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f47333b[g.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f47333b[g.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f47333b[g.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f47333b[g.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f47333b[g.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f47333b[g.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f47333b[g.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f47333b[g.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f47333b[g.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f47333b[g.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f47333b[g.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[h.values().length];
            f47332a = iArr2;
            try {
                iArr2[h.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f47332a[h.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f47332a[h.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f47332a[h.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f47332a[h.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f47332a[h.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f47332a[h.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f47332a[h.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f47332a[h.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f47332a[h.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f47332a[h.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f47332a[h.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f47332a[h.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f47332a[h.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f47332a[h.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f47332a[h.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f47332a[h.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f47332a[h.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f47332a[h.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f47332a[h.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f47332a[h.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f47332a[h.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f47332a[h.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f47332a[h.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f47332a[h.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f47332a[h.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f47332a[h.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f47332a[h.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f47332a[h.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f47332a[h.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f47332a[h.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, u4.e.a> f47334a;

        static {
            HashMap map = new HashMap(10);
            f47334a = map;
            map.put("none", u4.e.a.none);
            map.put("xMinYMin", u4.e.a.xMinYMin);
            map.put("xMidYMin", u4.e.a.xMidYMin);
            map.put("xMaxYMin", u4.e.a.xMaxYMin);
            map.put("xMinYMid", u4.e.a.xMinYMid);
            map.put("xMidYMid", u4.e.a.xMidYMid);
            map.put("xMaxYMid", u4.e.a.xMaxYMid);
            map.put("xMinYMax", u4.e.a.xMinYMax);
            map.put("xMidYMax", u4.e.a.xMidYMax);
            map.put("xMaxYMax", u4.e.a.xMaxYMax);
        }

        static u4.e.a a(String str) {
            return f47334a.get(str);
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, Integer> f47335a;

        static {
            HashMap map = new HashMap(47);
            f47335a = map;
            map.put("aliceblue", -984833);
            map.put("antiquewhite", -332841);
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            map.put("azure", -983041);
            map.put("beige", -657956);
            map.put("bisque", -6972);
            map.put("black", -16777216);
            map.put("blanchedalmond", -5171);
            map.put("blue", -16776961);
            map.put("blueviolet", -7722014);
            map.put("brown", -5952982);
            map.put("burlywood", -2180985);
            map.put("cadetblue", -10510688);
            map.put("chartreuse", -8388864);
            map.put("chocolate", -2987746);
            map.put("coral", -32944);
            map.put("cornflowerblue", -10185235);
            map.put("cornsilk", -1828);
            map.put("crimson", -2354116);
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            map.put("darkcyan", -16741493);
            map.put("darkgoldenrod", -4684277);
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            map.put("darkmagenta", -7667573);
            map.put("darkolivegreen", -11179217);
            map.put("darkorange", -29696);
            map.put("darkorchid", -6737204);
            map.put("darkred", -7667712);
            map.put("darksalmon", -1468806);
            map.put("darkseagreen", -7357297);
            map.put("darkslateblue", -12042869);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            map.put("deeppink", -60269);
            map.put("deepskyblue", -16728065);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            map.put("floralwhite", -1296);
            map.put("forestgreen", -14513374);
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            map.put("ghostwhite", -460545);
            map.put("gold", -10496);
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            map.put("green", -16744448);
            map.put("greenyellow", -5374161);
            map.put("grey", -8355712);
            map.put("honeydew", -983056);
            map.put("hotpink", -38476);
            map.put("indianred", -3318692);
            map.put("indigo", -11861886);
            map.put("ivory", -16);
            map.put("khaki", -989556);
            map.put("lavender", -1644806);
            map.put("lavenderblush", -3851);
            map.put("lawngreen", -8586240);
            map.put("lemonchiffon", -1331);
            map.put("lightblue", -5383962);
            map.put("lightcoral", -1015680);
            map.put("lightcyan", -2031617);
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            map.put("lightpink", -18751);
            map.put("lightsalmon", -24454);
            map.put("lightseagreen", -14634326);
            map.put("lightskyblue", -7876870);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            map.put("lime", -16711936);
            map.put("limegreen", -13447886);
            map.put("linen", -331546);
            map.put("magenta", -65281);
            map.put("maroon", -8388608);
            map.put("mediumaquamarine", -10039894);
            map.put("mediumblue", -16777011);
            map.put("mediumorchid", -4565549);
            map.put("mediumpurple", -7114533);
            map.put("mediumseagreen", -12799119);
            map.put("mediumslateblue", -8689426);
            map.put("mediumspringgreen", -16713062);
            map.put("mediumturquoise", -12004916);
            map.put("mediumvioletred", -3730043);
            map.put("midnightblue", -15132304);
            map.put("mintcream", -655366);
            map.put("mistyrose", -6943);
            map.put("moccasin", -6987);
            map.put("navajowhite", -8531);
            map.put("navy", -16777088);
            map.put("oldlace", -133658);
            map.put("olive", -8355840);
            map.put("olivedrab", -9728477);
            map.put("orange", -23296);
            map.put("orangered", -47872);
            map.put("orchid", -2461482);
            map.put("palegoldenrod", -1120086);
            map.put("palegreen", -6751336);
            map.put("paleturquoise", -5247250);
            map.put("palevioletred", -2396013);
            map.put("papayawhip", -4139);
            map.put("peachpuff", -9543);
            map.put("peru", -3308225);
            map.put("pink", -16181);
            map.put("plum", -2252579);
            map.put("powderblue", -5185306);
            map.put("purple", -8388480);
            map.put("rebeccapurple", -10079335);
            map.put("red", -65536);
            map.put("rosybrown", -4419697);
            map.put("royalblue", -12490271);
            map.put("saddlebrown", -7650029);
            map.put("salmon", -360334);
            map.put("sandybrown", -744352);
            map.put("seagreen", -13726889);
            map.put("seashell", -2578);
            map.put("sienna", -6270419);
            map.put("silver", -4144960);
            map.put("skyblue", -7876885);
            map.put("slateblue", -9807155);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            map.put("steelblue", -12156236);
            map.put("tan", -2968436);
            map.put("teal", -16744320);
            map.put("thistle", -2572328);
            map.put("tomato", -40121);
            map.put("turquoise", -12525360);
            map.put("violet", -1146130);
            map.put("wheat", -663885);
            map.put("white", -1);
            map.put("whitesmoke", -657931);
            map.put("yellow", -256);
            map.put("yellowgreen", -6632142);
            map.put("transparent", 0);
        }

        static Integer a(String str) {
            return f47335a.get(str);
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, p314u4.g.C3212p> f47336a;

        static {
            HashMap map = new HashMap(9);
            f47336a = map;
            u4.g.d0 d0Var = u4.g.d0.pt;
            map.put("xx-small", new p314u4.g.C3212p(0.694f, d0Var));
            map.put("x-small", new p314u4.g.C3212p(0.833f, d0Var));
            map.put("small", new p314u4.g.C3212p(10.0f, d0Var));
            map.put("medium", new p314u4.g.C3212p(12.0f, d0Var));
            map.put("large", new p314u4.g.C3212p(14.4f, d0Var));
            map.put("x-large", new p314u4.g.C3212p(17.3f, d0Var));
            map.put("xx-large", new p314u4.g.C3212p(20.7f, d0Var));
            u4.g.d0 d0Var2 = u4.g.d0.percent;
            map.put("smaller", new p314u4.g.C3212p(83.33f, d0Var2));
            map.put("larger", new p314u4.g.C3212p(120.0f, d0Var2));
        }

        static p314u4.g.C3212p a(String str) {
            return f47336a.get(str);
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, Integer> f47337a;

        static {
            HashMap map = new HashMap(13);
            f47337a = map;
            map.put("normal", 400);
            map.put("bold", 700);
            map.put("bolder", 1);
            map.put("lighter", -1);
            map.put("100", 100);
            map.put("200", 200);
            map.put("300", 300);
            map.put("400", 400);
            map.put("500", 500);
            map.put("600", 600);
            map.put("700", 700);
            map.put("800", 800);
            map.put("900", 900);
        }

        static Integer a(String str) {
            return f47337a.get(str);
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private class f extends DefaultHandler2 {
        private f() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i10, int i11) {
            k.this.c1(new String(cArr, i10, i11));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() {
            k.this.o();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            k.this.p(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
            k.this.r(str, k.this.x0(new i(str2)));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() {
            k.this.W0();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws p314u4.j {
            k.this.X0(str, str2, str3, attributes);
        }

        /* synthetic */ f(k kVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private enum g {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;


        /* JADX INFO: renamed from: h1, reason: collision with root package name */
        private static final Map<String, g> f47406h1 = new HashMap();

        static {
            for (g gVar : values()) {
                if (gVar == CLASS) {
                    f47406h1.put("class", gVar);
                } else {
                    if (gVar != UNSUPPORTED) {
                        f47406h1.put(gVar.name().replace('_', '-'), gVar);
                    }
                }
            }
        }

        public static g b(String str) {
            g gVar = f47406h1.get(str);
            return gVar != null ? gVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private enum h {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;


        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        private static final Map<String, h> f47458Z = new HashMap();

        static {
            for (h hVar : values()) {
                if (hVar == SWITCH) {
                    f47458Z.put("switch", hVar);
                } else if (hVar != UNSUPPORTED) {
                    f47458Z.put(hVar.name(), hVar);
                }
            }
        }

        public static h b(String str) {
            h hVar = f47458Z.get(str);
            return hVar != null ? hVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f47467a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f47469c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47468b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p314u4.d f47470d = new p314u4.d();

        i(String str) {
            this.f47469c = 0;
            String strTrim = str.trim();
            this.f47467a = strTrim;
            this.f47469c = strTrim.length();
        }

        void A() {
            while (true) {
                int i10 = this.f47468b;
                if (i10 >= this.f47469c || !k(this.f47467a.charAt(i10))) {
                    return;
                } else {
                    this.f47468b++;
                }
            }
        }

        int a() {
            int i10 = this.f47468b;
            int i11 = this.f47469c;
            if (i10 == i11) {
                return -1;
            }
            int i12 = i10 + 1;
            this.f47468b = i12;
            if (i12 < i11) {
                return this.f47467a.charAt(i12);
            }
            return -1;
        }

        String b() {
            int i10 = this.f47468b;
            while (!h() && !k(this.f47467a.charAt(this.f47468b))) {
                this.f47468b++;
            }
            String strSubstring = this.f47467a.substring(i10, this.f47468b);
            this.f47468b = i10;
            return strSubstring;
        }

        Boolean c(Object obj) {
            if (obj == null) {
                return null;
            }
            z();
            return m();
        }

        float d(float f10) {
            if (Float.isNaN(f10)) {
                return Float.NaN;
            }
            z();
            return n();
        }

        float e(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            z();
            return n();
        }

        boolean f(char c10) {
            int i10 = this.f47468b;
            boolean z10 = i10 < this.f47469c && this.f47467a.charAt(i10) == c10;
            if (z10) {
                this.f47468b++;
            }
            return z10;
        }

        boolean g(String str) {
            int length = str.length();
            int i10 = this.f47468b;
            boolean z10 = i10 <= this.f47469c - length && this.f47467a.substring(i10, i10 + length).equals(str);
            if (z10) {
                this.f47468b += length;
            }
            return z10;
        }

        boolean h() {
            return this.f47468b == this.f47469c;
        }

        boolean i() {
            int i10 = this.f47468b;
            if (i10 == this.f47469c) {
                return false;
            }
            char cCharAt = this.f47467a.charAt(i10);
            return (cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z');
        }

        boolean j(int i10) {
            return i10 == 10 || i10 == 13;
        }

        boolean k(int i10) {
            return i10 == 32 || i10 == 10 || i10 == 13 || i10 == 9;
        }

        Integer l() {
            int i10 = this.f47468b;
            if (i10 == this.f47469c) {
                return null;
            }
            String str = this.f47467a;
            this.f47468b = i10 + 1;
            return Integer.valueOf(str.charAt(i10));
        }

        Boolean m() {
            int i10 = this.f47468b;
            if (i10 == this.f47469c) {
                return null;
            }
            char cCharAt = this.f47467a.charAt(i10);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.f47468b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        float n() {
            float fB = this.f47470d.b(this.f47467a, this.f47468b, this.f47469c);
            if (!Float.isNaN(fB)) {
                this.f47468b = this.f47470d.a();
            }
            return fB;
        }

        String o() {
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            int iCharAt = this.f47467a.charAt(i10);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = a();
            }
            int i11 = this.f47468b;
            while (k(iCharAt)) {
                iCharAt = a();
            }
            if (iCharAt == 40) {
                this.f47468b++;
                return this.f47467a.substring(i10, i11);
            }
            this.f47468b = i10;
            return null;
        }

        p314u4.g.C3212p p() {
            float fN = n();
            if (Float.isNaN(fN)) {
                return null;
            }
            u4.g.d0 d0VarV = v();
            return d0VarV == null ? new p314u4.g.C3212p(fN, u4.g.d0.px) : new p314u4.g.C3212p(fN, d0VarV);
        }

        String q() {
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            char cCharAt = this.f47467a.charAt(i10);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iA = a();
            while (iA != -1 && iA != cCharAt) {
                iA = a();
            }
            if (iA == -1) {
                this.f47468b = i10;
                return null;
            }
            int i11 = this.f47468b;
            this.f47468b = i11 + 1;
            return this.f47467a.substring(i10 + 1, i11);
        }

        String r() {
            return t(' ', false);
        }

        String s(char c10) {
            return t(c10, false);
        }

        String t(char c10, boolean z10) {
            if (h()) {
                return null;
            }
            char cCharAt = this.f47467a.charAt(this.f47468b);
            if ((!z10 && k(cCharAt)) || cCharAt == c10) {
                return null;
            }
            int i10 = this.f47468b;
            int iA = a();
            while (iA != -1 && iA != c10 && (z10 || !k(iA))) {
                iA = a();
            }
            return this.f47467a.substring(i10, this.f47468b);
        }

        String u(char c10) {
            return t(c10, true);
        }

        u4.g.d0 v() {
            if (h()) {
                return null;
            }
            if (this.f47467a.charAt(this.f47468b) == '%') {
                this.f47468b++;
                return u4.g.d0.percent;
            }
            int i10 = this.f47468b;
            if (i10 > this.f47469c - 2) {
                return null;
            }
            try {
                u4.g.d0 d0VarValueOf = u4.g.d0.valueOf(this.f47467a.substring(i10, i10 + 2).toLowerCase(Locale.US));
                this.f47468b += 2;
                return d0VarValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        String w() {
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            char cCharAt = this.f47467a.charAt(i10);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                this.f47468b = i10;
                return null;
            }
            int iA = a();
            while (true) {
                if ((iA < 65 || iA > 90) && (iA < 97 || iA > 122)) {
                    break;
                }
                iA = a();
            }
            return this.f47467a.substring(i10, this.f47468b);
        }

        float x() {
            z();
            float fB = this.f47470d.b(this.f47467a, this.f47468b, this.f47469c);
            if (!Float.isNaN(fB)) {
                this.f47468b = this.f47470d.a();
            }
            return fB;
        }

        String y() {
            if (h()) {
                return null;
            }
            int i10 = this.f47468b;
            this.f47468b = this.f47469c;
            return this.f47467a.substring(i10);
        }

        boolean z() {
            A();
            int i10 = this.f47468b;
            if (i10 == this.f47469c || this.f47467a.charAt(i10) != ',') {
                return false;
            }
            this.f47468b++;
            A();
            return true;
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private class j implements Attributes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private XmlPullParser f47471a;

        public j(XmlPullParser xmlPullParser) {
            this.f47471a = xmlPullParser;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.f47471a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i10) {
            return this.f47471a.getAttributeName(i10);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i10) {
            String attributeName = this.f47471a.getAttributeName(i10);
            if (this.f47471a.getAttributePrefix(i10) == null) {
                return attributeName;
            }
            return this.f47471a.getAttributePrefix(i10) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i10) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i10) {
            return this.f47471a.getAttributeNamespace(i10);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i10) {
            return this.f47471a.getAttributeValue(i10);
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }
    }

    k() {
    }

    private void A(p314u4.g.C3201d c3201d, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()]) {
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    c3201d.f47188o = o0(strTrim);
                    break;
                case 13:
                    c3201d.f47189p = o0(strTrim);
                    break;
                case 14:
                    p314u4.g.C3212p c3212pO0 = o0(strTrim);
                    c3201d.f47190q = c3212pO0;
                    if (c3212pO0.i()) {
                        throw new p314u4.j("Invalid <circle> element. r cannot be negative");
                    }
                    break;
                    break;
            }
        }
    }

    private static Set<String> A0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            hashSet.add(iVar.r());
            iVar.A();
        }
        return hashSet;
    }

    private void B(p314u4.g.C3202e c3202e, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    c3202e.f47201p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new p314u4.j("Invalid value for attribute clipPathUnits");
                    }
                    c3202e.f47201p = Boolean.TRUE;
                }
            }
        }
    }

    private static p314u4.g.C3212p[] B0(String str) {
        p314u4.g.C3212p c3212pP;
        i iVar = new i(str);
        iVar.A();
        if (iVar.h() || (c3212pP = iVar.p()) == null || c3212pP.i()) {
            return null;
        }
        float fA = c3212pP.a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3212pP);
        while (!iVar.h()) {
            iVar.z();
            p314u4.g.C3212p c3212pP2 = iVar.p();
            if (c3212pP2 == null || c3212pP2.i()) {
                return null;
            }
            arrayList.add(c3212pP2);
            fA += c3212pP2.a();
        }
        if (fA == 0.0f) {
            return null;
        }
        return (p314u4.g.C3212p[]) arrayList.toArray(new p314u4.g.C3212p[arrayList.size()]);
    }

    private void C(u4.g.G g10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()]) {
                case 21:
                    g10.h(z0(strTrim));
                    break;
                case 22:
                    g10.j(strTrim);
                    break;
                case 23:
                    g10.l(F0(strTrim));
                    break;
                case 24:
                    g10.d(A0(strTrim));
                    break;
                case 25:
                    List<String> listI0 = i0(strTrim);
                    g10.f(listI0 != null ? new HashSet(listI0) : new HashSet(0));
                    break;
            }
        }
    }

    private static u4.g.E.c C0(String str) {
        if ("butt".equals(str)) {
            return u4.g.E.c.Butt;
        }
        if ("round".equals(str)) {
            return u4.g.E.c.Round;
        }
        if ("square".equals(str)) {
            return u4.g.E.c.Square;
        }
        return null;
    }

    private void D(u4.g.L l10, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String qName = attributes.getQName(i10);
            if (qName.equals("id") || qName.equals("xml:id")) {
                l10.f47148c = attributes.getValue(i10).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i10).trim();
                if ("default".equals(strTrim)) {
                    l10.f47149d = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        l10.f47149d = Boolean.TRUE;
                        return;
                    }
                    throw new p314u4.j("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    private static u4.g.E.d D0(String str) {
        if ("miter".equals(str)) {
            return u4.g.E.d.Miter;
        }
        if ("round".equals(str)) {
            return u4.g.E.d.Round;
        }
        if ("bevel".equals(str)) {
            return u4.g.E.d.Bevel;
        }
        return null;
    }

    private void E(p314u4.g.C3205i c3205i, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()]) {
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    p314u4.g.C3212p c3212pO0 = o0(strTrim);
                    c3205i.f47213q = c3212pO0;
                    if (c3212pO0.i()) {
                        throw new p314u4.j("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    p314u4.g.C3212p c3212pO1 = o0(strTrim);
                    c3205i.f47214r = c3212pO1;
                    if (c3212pO1.i()) {
                        throw new p314u4.j("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    c3205i.f47211o = o0(strTrim);
                    break;
                case 13:
                    c3205i.f47212p = o0(strTrim);
                    break;
            }
        }
    }

    private static void E0(u4.g.L l10, String str) {
        i iVar = new i(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strS = iVar.s(':');
            iVar.A();
            if (!iVar.f(':')) {
                return;
            }
            iVar.A();
            String strU = iVar.u(';');
            if (strU == null) {
                return;
            }
            iVar.A();
            if (iVar.h() || iVar.f(';')) {
                if (l10.f47151f == null) {
                    l10.f47151f = new u4.g.E();
                }
                S0(l10.f47151f, strS, strU);
                iVar.A();
            }
        }
    }

    private void F(p314u4.g.AbstractC3206j abstractC3206j, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 != 6) {
                switch (i11) {
                    case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new p314u4.j("Invalid value for attribute gradientUnits");
                            }
                            abstractC3206j.f47216i = Boolean.TRUE;
                        } else {
                            abstractC3206j.f47216i = Boolean.FALSE;
                        }
                        break;
                    case 33:
                        abstractC3206j.f47217j = J0(strTrim);
                        break;
                    case 34:
                        try {
                            abstractC3206j.f47218k = p314u4.g.EnumC3207k.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new p314u4.j("Invalid spreadMethod attribute. \"" + strTrim + "\" is not a valid value.");
                        }
                        break;
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                abstractC3206j.f47219l = strTrim;
            }
        }
    }

    private static Set<String> F0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            String strR = iVar.r();
            int iIndexOf = strR.indexOf(45);
            if (iIndexOf != -1) {
                strR = strR.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strR, "", "").getLanguage());
            iVar.A();
        }
        return hashSet;
    }

    private void G(p314u4.g.C3211o c3211o, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                c3211o.f47227q = o0(strTrim);
            } else if (i11 == 2) {
                c3211o.f47228r = o0(strTrim);
            } else if (i11 == 3) {
                p314u4.g.C3212p c3212pO0 = o0(strTrim);
                c3211o.f47229s = c3212pO0;
                if (c3212pO0.i()) {
                    throw new p314u4.j("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p314u4.g.C3212p c3212pO1 = o0(strTrim);
                c3211o.f47230t = c3212pO1;
                if (c3212pO1.i()) {
                    throw new p314u4.j("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                if (i11 == 7) {
                    w0(c3211o, strTrim);
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                c3211o.f47226p = strTrim;
            }
        }
    }

    private static u4.g.E.f G0(String str) {
        str.hashCode();
        switch (str) {
            case "middle":
                return u4.g.E.f.Middle;
            case "end":
                return u4.g.E.f.End;
            case "start":
                return u4.g.E.f.Start;
            default:
                return null;
        }
    }

    private void H(p314u4.g.C3213q c3213q, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()]) {
                case 15:
                    c3213q.f47234o = o0(strTrim);
                    break;
                case 16:
                    c3213q.f47235p = o0(strTrim);
                    break;
                case 17:
                    c3213q.f47236q = o0(strTrim);
                    break;
                case 18:
                    c3213q.f47237r = o0(strTrim);
                    break;
            }
        }
    }

    private static u4.g.E.EnumC0544g H0(String str) {
        str.hashCode();
        switch (str) {
            case "line-through":
                return u4.g.E.EnumC0544g.LineThrough;
            case "underline":
                return u4.g.E.EnumC0544g.Underline;
            case "none":
                return u4.g.E.EnumC0544g.None;
            case "blink":
                return u4.g.E.EnumC0544g.Blink;
            case "overline":
                return u4.g.E.EnumC0544g.Overline;
            default:
                return null;
        }
    }

    private void I(u4.g.M m10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()]) {
                case 15:
                    m10.f47153m = o0(strTrim);
                    break;
                case 16:
                    m10.f47154n = o0(strTrim);
                    break;
                case 17:
                    m10.f47155o = o0(strTrim);
                    break;
                case 18:
                    m10.f47156p = o0(strTrim);
                    break;
            }
        }
    }

    private static u4.g.E.h I0(String str) {
        str.hashCode();
        if (str.equals("ltr")) {
            return u4.g.E.h.LTR;
        }
        if (str.equals("rtl")) {
            return u4.g.E.h.RTL;
        }
        return null;
    }

    private void J(p314u4.g.C3214r c3214r, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()]) {
                case 26:
                    c3214r.f47239r = o0(strTrim);
                    break;
                case 27:
                    c3214r.f47240s = o0(strTrim);
                    break;
                case 28:
                    p314u4.g.C3212p c3212pO0 = o0(strTrim);
                    c3214r.f47241t = c3212pO0;
                    if (c3212pO0.i()) {
                        throw new p314u4.j("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                    break;
                case 29:
                    p314u4.g.C3212p c3212pO1 = o0(strTrim);
                    c3214r.f47242u = c3212pO1;
                    if (c3212pO1.i()) {
                        throw new p314u4.j("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                    break;
                case 30:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new p314u4.j("Invalid value for attribute markerUnits");
                        }
                        c3214r.f47238q = true;
                    } else {
                        c3214r.f47238q = false;
                    }
                    break;
                case 31:
                    if ("auto".equals(strTrim)) {
                        c3214r.f47243v = Float.valueOf(Float.NaN);
                    } else {
                        c3214r.f47243v = Float.valueOf(f0(strTrim));
                    }
                    break;
            }
        }
    }

    private Matrix J0(String str) throws p314u4.j {
        Matrix matrix = new Matrix();
        i iVar = new i(str);
        iVar.A();
        while (!iVar.h()) {
            String strO = iVar.o();
            if (strO == null) {
                throw new p314u4.j("Bad transform function encountered in transform list: " + str);
            }
            switch (strO) {
                case "matrix":
                    iVar.A();
                    float fN = iVar.n();
                    iVar.z();
                    float fN2 = iVar.n();
                    iVar.z();
                    float fN3 = iVar.n();
                    iVar.z();
                    float fN4 = iVar.n();
                    iVar.z();
                    float fN5 = iVar.n();
                    iVar.z();
                    float fN6 = iVar.n();
                    iVar.A();
                    if (Float.isNaN(fN6) || !iVar.f(')')) {
                        throw new p314u4.j("Invalid transform list: " + str);
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fN, fN3, fN5, fN2, fN4, fN6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    iVar.A();
                    float fN7 = iVar.n();
                    float fX = iVar.x();
                    float fX2 = iVar.x();
                    iVar.A();
                    if (Float.isNaN(fN7) || !iVar.f(')')) {
                        throw new p314u4.j("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(fX)) {
                        matrix.preRotate(fN7);
                    } else {
                        if (Float.isNaN(fX2)) {
                            throw new p314u4.j("Invalid transform list: " + str);
                        }
                        matrix.preRotate(fN7, fX, fX2);
                    }
                    break;
                    break;
                case "scale":
                    iVar.A();
                    float fN8 = iVar.n();
                    float fX3 = iVar.x();
                    iVar.A();
                    if (Float.isNaN(fN8) || !iVar.f(')')) {
                        throw new p314u4.j("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fX3)) {
                        matrix.preScale(fN8, fX3);
                    } else {
                        matrix.preScale(fN8, fN8);
                    }
                    break;
                    break;
                case "skewX":
                    iVar.A();
                    float fN9 = iVar.n();
                    iVar.A();
                    if (Float.isNaN(fN9) || !iVar.f(')')) {
                        throw new p314u4.j("Invalid transform list: " + str);
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fN9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    iVar.A();
                    float fN10 = iVar.n();
                    iVar.A();
                    if (Float.isNaN(fN10) || !iVar.f(')')) {
                        throw new p314u4.j("Invalid transform list: " + str);
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fN10)));
                    break;
                    break;
                case "translate":
                    iVar.A();
                    float fN11 = iVar.n();
                    float fX4 = iVar.x();
                    iVar.A();
                    if (Float.isNaN(fN11) || !iVar.f(')')) {
                        throw new p314u4.j("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fX4)) {
                        matrix.preTranslate(fN11, fX4);
                    } else {
                        matrix.preTranslate(fN11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new p314u4.j("Invalid transform list fn: " + strO + ")");
            }
            if (iVar.h()) {
                return matrix;
            }
            iVar.z();
        }
        return matrix;
    }

    private void K(p314u4.g.C3215s c3215s, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                c3215s.f47246q = o0(strTrim);
            } else if (i11 == 2) {
                c3215s.f47247r = o0(strTrim);
            } else if (i11 == 3) {
                p314u4.g.C3212p c3212pO0 = o0(strTrim);
                c3215s.f47248s = c3212pO0;
                if (c3212pO0.i()) {
                    throw new p314u4.j("Invalid <mask> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p314u4.g.C3212p c3212pO1 = o0(strTrim);
                c3215s.f47249t = c3212pO1;
                if (c3212pO1.i()) {
                    throw new p314u4.j("Invalid <mask> element. height cannot be negative");
                }
            } else if (i11 != 43) {
                if (i11 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    c3215s.f47245p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new p314u4.j("Invalid value for attribute maskContentUnits");
                    }
                    c3215s.f47245p = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                c3215s.f47244o = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new p314u4.j("Invalid value for attribute maskUnits");
                }
                c3215s.f47244o = Boolean.TRUE;
            }
        }
    }

    private void K0(InputStream inputStream) throws p314u4.j {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            f fVar = new f(this, null);
            xMLReader.setContentHandler(fVar);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", fVar);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e10) {
            throw new p314u4.j("Stream error", e10);
        } catch (ParserConfigurationException e11) {
            throw new p314u4.j("XML parser problem", e11);
        } catch (SAXException e12) {
            throw new p314u4.j("SVG parse error", e12);
        }
    }

    private void L(p314u4.g.C3218v c3218v, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 8) {
                c3218v.f47252o = u0(strTrim);
            } else if (i11 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(f0(strTrim));
                c3218v.f47253p = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new p314u4.j("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    private void L0(InputStream inputStream, boolean z10) throws p314u4.j {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                j jVar = new j(xmlPullParserNewPullParser);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        W0();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        i iVar = new i(xmlPullParserNewPullParser.getText());
                        r(iVar.r(), x0(iVar));
                    } else if (eventType == 10) {
                        if (z10 && this.f47323a.m() == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                K0(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        X0(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, jVar);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        p(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        e1(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        c1(xmlPullParserNewPullParser.getText());
                    }
                }
                o();
            } catch (IOException e10) {
                throw new p314u4.j("Stream error", e10);
            }
        } catch (XmlPullParserException e11) {
            throw new p314u4.j("XML parser problem", e11);
        }
    }

    private void M(p314u4.g.C3221y c3221y, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                c3221y.f47261t = o0(strTrim);
            } else if (i11 == 2) {
                c3221y.f47262u = o0(strTrim);
            } else if (i11 == 3) {
                p314u4.g.C3212p c3212pO0 = o0(strTrim);
                c3221y.f47263v = c3212pO0;
                if (c3212pO0.i()) {
                    throw new p314u4.j("Invalid <pattern> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p314u4.g.C3212p c3212pO1 = o0(strTrim);
                c3221y.f47264w = c3212pO1;
                if (c3212pO1.i()) {
                    throw new p314u4.j("Invalid <pattern> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                switch (i11) {
                    case 40:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new p314u4.j("Invalid value for attribute patternUnits");
                            }
                            c3221y.f47258q = Boolean.TRUE;
                        } else {
                            c3221y.f47258q = Boolean.FALSE;
                        }
                        break;
                    case 41:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new p314u4.j("Invalid value for attribute patternContentUnits");
                            }
                            c3221y.f47259r = Boolean.TRUE;
                        } else {
                            c3221y.f47259r = Boolean.FALSE;
                        }
                        break;
                    case 42:
                        c3221y.f47260s = J0(strTrim);
                        break;
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                c3221y.f47265x = strTrim;
            }
        }
    }

    private static u4.g.E.i M0(String str) {
        str.hashCode();
        if (str.equals("none")) {
            return u4.g.E.i.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return u4.g.E.i.NonScalingStroke;
        }
        return null;
    }

    private void N(p314u4.g.C3222z c3222z, Attributes attributes, String str) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            if (g.b(attributes.getLocalName(i10)) == g.points) {
                i iVar = new i(attributes.getValue(i10));
                ArrayList arrayList = new ArrayList();
                iVar.A();
                while (!iVar.h()) {
                    float fN = iVar.n();
                    if (Float.isNaN(fN)) {
                        throw new p314u4.j("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    iVar.z();
                    float fN2 = iVar.n();
                    if (Float.isNaN(fN2)) {
                        throw new p314u4.j("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    iVar.z();
                    arrayList.add(Float.valueOf(fN));
                    arrayList.add(Float.valueOf(fN2));
                }
                c3222z.f47266o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    c3222z.f47266o[i11] = ((Float) it.next()).floatValue();
                    i11++;
                }
            }
        }
    }

    private static p314u4.g.C3199b N0(String str) throws p314u4.j {
        i iVar = new i(str);
        iVar.A();
        float fN = iVar.n();
        iVar.z();
        float fN2 = iVar.n();
        iVar.z();
        float fN3 = iVar.n();
        iVar.z();
        float fN4 = iVar.n();
        if (Float.isNaN(fN) || Float.isNaN(fN2) || Float.isNaN(fN3) || Float.isNaN(fN4)) {
            throw new p314u4.j("Invalid viewBox definition - should have four numbers");
        }
        if (fN3 < 0.0f) {
            throw new p314u4.j("Invalid viewBox. width cannot be negative");
        }
        if (fN4 >= 0.0f) {
            return new p314u4.g.C3199b(fN, fN2, fN3, fN4);
        }
        throw new p314u4.j("Invalid viewBox. height cannot be negative");
    }

    private void O(u4.g.Q q10, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 35) {
                q10.f47163p = o0(strTrim);
            } else if (i11 != 36) {
                switch (i11) {
                    case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                        q10.f47160m = o0(strTrim);
                        break;
                    case 13:
                        q10.f47161n = o0(strTrim);
                        break;
                    case 14:
                        p314u4.g.C3212p c3212pO0 = o0(strTrim);
                        q10.f47162o = c3212pO0;
                        if (c3212pO0.i()) {
                            throw new p314u4.j("Invalid <radialGradient> element. r cannot be negative");
                        }
                        break;
                        break;
                }
            } else {
                q10.f47164q = o0(strTrim);
            }
        }
    }

    private void O0(Attributes attributes) throws p314u4.j {
        l("<path>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3218v c3218v = new p314u4.g.C3218v();
        c3218v.f47157a = this.f47323a;
        c3218v.f47158b = this.f47324b;
        D(c3218v, attributes);
        S(c3218v, attributes);
        W(c3218v, attributes);
        C(c3218v, attributes);
        L(c3218v, attributes);
        this.f47324b.b(c3218v);
    }

    private void P(u4.g.B b10, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                b10.f47050o = o0(strTrim);
            } else if (i11 == 2) {
                b10.f47051p = o0(strTrim);
            } else if (i11 == 3) {
                p314u4.g.C3212p c3212pO0 = o0(strTrim);
                b10.f47052q = c3212pO0;
                if (c3212pO0.i()) {
                    throw new p314u4.j("Invalid <rect> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p314u4.g.C3212p c3212pO1 = o0(strTrim);
                b10.f47053r = c3212pO1;
                if (c3212pO1.i()) {
                    throw new p314u4.j("Invalid <rect> element. height cannot be negative");
                }
            } else if (i11 == 10) {
                p314u4.g.C3212p c3212pO2 = o0(strTrim);
                b10.f47054s = c3212pO2;
                if (c3212pO2.i()) {
                    throw new p314u4.j("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i11 != 11) {
                continue;
            } else {
                p314u4.g.C3212p c3212pO3 = o0(strTrim);
                b10.f47055t = c3212pO3;
                if (c3212pO3.i()) {
                    throw new p314u4.j("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    private void P0(Attributes attributes) throws p314u4.j {
        l("<pattern>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3221y c3221y = new p314u4.g.C3221y();
        c3221y.f47157a = this.f47323a;
        c3221y.f47158b = this.f47324b;
        D(c3221y, attributes);
        S(c3221y, attributes);
        C(c3221y, attributes);
        Y(c3221y, attributes);
        M(c3221y, attributes);
        this.f47324b.b(c3221y);
        this.f47324b = c3221y;
    }

    private void Q(u4.g.F f10, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                f10.f47131q = o0(strTrim);
            } else if (i11 == 2) {
                f10.f47132r = o0(strTrim);
            } else if (i11 == 3) {
                p314u4.g.C3212p c3212pO0 = o0(strTrim);
                f10.f47133s = c3212pO0;
                if (c3212pO0.i()) {
                    throw new p314u4.j("Invalid <svg> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p314u4.g.C3212p c3212pO1 = o0(strTrim);
                f10.f47134t = c3212pO1;
                if (c3212pO1.i()) {
                    throw new p314u4.j("Invalid <svg> element. height cannot be negative");
                }
            } else if (i11 == 5) {
                f10.f47135u = strTrim;
            }
        }
    }

    private void Q0(Attributes attributes) throws p314u4.j {
        l("<polygon>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3222z a10 = new u4.g.A();
        a10.f47157a = this.f47323a;
        a10.f47158b = this.f47324b;
        D(a10, attributes);
        S(a10, attributes);
        W(a10, attributes);
        C(a10, attributes);
        N(a10, attributes, "polygon");
        this.f47324b.b(a10);
    }

    private void R(u4.g.D d10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()] == 37) {
                d10.f47056h = n0(strTrim);
            }
        }
    }

    private void R0(Attributes attributes) throws p314u4.j {
        l("<polyline>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3222z c3222z = new p314u4.g.C3222z();
        c3222z.f47157a = this.f47323a;
        c3222z.f47158b = this.f47324b;
        D(c3222z, attributes);
        S(c3222z, attributes);
        W(c3222z, attributes);
        C(c3222z, attributes);
        N(c3222z, attributes, "polyline");
        this.f47324b.b(c3222z);
    }

    private void S(u4.g.L l10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (strTrim.length() != 0) {
                int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
                if (i11 == 45) {
                    E0(l10, strTrim);
                } else if (i11 != 46) {
                    if (l10.f47150e == null) {
                        l10.f47150e = new u4.g.E();
                    }
                    S0(l10.f47150e, attributes.getLocalName(i10), attributes.getValue(i10).trim());
                } else {
                    l10.f47152g = p314u4.b.f(strTrim);
                }
            }
        }
    }

    static void S0(u4.g.E e10, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (a.f47333b[g.b(str).ordinal()]) {
                case 47:
                    u4.g.O oT0 = t0(str2);
                    e10.f47090u = oT0;
                    if (oT0 != null) {
                        e10.f47089q |= 1;
                        return;
                    }
                    return;
                case 48:
                    u4.g.E.a aVarE0 = e0(str2);
                    e10.f47091v = aVarE0;
                    if (aVarE0 != null) {
                        e10.f47089q |= 2;
                        return;
                    }
                    return;
                case 49:
                    Float fR0 = r0(str2);
                    e10.f47092w = fR0;
                    if (fR0 != null) {
                        e10.f47089q |= 4;
                        return;
                    }
                    return;
                case 50:
                    u4.g.O oT1 = t0(str2);
                    e10.f47093x = oT1;
                    if (oT1 != null) {
                        e10.f47089q |= 8;
                        return;
                    }
                    return;
                case 51:
                    Float fR1 = r0(str2);
                    e10.f47094y = fR1;
                    if (fR1 != null) {
                        e10.f47089q |= 16;
                        return;
                    }
                    return;
                case 52:
                    e10.f47095z = o0(str2);
                    e10.f47089q |= 32;
                    break;
                case 53:
                    u4.g.E.c cVarC0 = C0(str2);
                    e10.f47057A = cVarC0;
                    if (cVarC0 != null) {
                        e10.f47089q |= 64;
                        return;
                    }
                    return;
                case 54:
                    u4.g.E.d dVarD0 = D0(str2);
                    e10.f47058B = dVarD0;
                    if (dVarD0 != null) {
                        e10.f47089q |= 128;
                        return;
                    }
                    return;
                case 55:
                    e10.f47059C = Float.valueOf(f0(str2));
                    e10.f47089q |= 256;
                    break;
                case 56:
                    if ("none".equals(str2)) {
                        e10.f47060D = null;
                        e10.f47089q |= 512;
                        return;
                    }
                    p314u4.g.C3212p[] c3212pArrB0 = B0(str2);
                    e10.f47060D = c3212pArrB0;
                    if (c3212pArrB0 != null) {
                        e10.f47089q |= 512;
                        return;
                    }
                    return;
                case 57:
                    e10.f47061E = o0(str2);
                    e10.f47089q |= 1024;
                    break;
                case 58:
                    e10.f47062F = r0(str2);
                    e10.f47089q |= 2048;
                    return;
                case 59:
                    e10.f47063G = b0(str2);
                    e10.f47089q |= 4096;
                    break;
                case 60:
                    h0(e10, str2);
                    return;
                case 61:
                    List<String> listI0 = i0(str2);
                    e10.f47064H = listI0;
                    if (listI0 != null) {
                        e10.f47089q |= 8192;
                        return;
                    }
                    return;
                case 62:
                    p314u4.g.C3212p c3212pJ0 = j0(str2);
                    e10.f47065I = c3212pJ0;
                    if (c3212pJ0 != null) {
                        e10.f47089q |= 16384;
                        return;
                    }
                    return;
                case 63:
                    Integer numL0 = l0(str2);
                    e10.f47066J = numL0;
                    if (numL0 != null) {
                        e10.f47089q |= 32768;
                        return;
                    }
                    return;
                case 64:
                    u4.g.E.b bVarK0 = k0(str2);
                    e10.f47067K = bVarK0;
                    if (bVarK0 != null) {
                        e10.f47089q |= 65536;
                        return;
                    }
                    return;
                case 65:
                    u4.g.E.EnumC0544g enumC0544gH0 = H0(str2);
                    e10.f47068L = enumC0544gH0;
                    if (enumC0544gH0 != null) {
                        e10.f47089q |= 131072;
                        return;
                    }
                    return;
                case 66:
                    u4.g.E.h hVarI0 = I0(str2);
                    e10.f47069M = hVarI0;
                    if (hVarI0 != null) {
                        e10.f47089q |= 68719476736L;
                        return;
                    }
                    return;
                case 67:
                    u4.g.E.f fVarG0 = G0(str2);
                    e10.f47070N = fVarG0;
                    if (fVarG0 != null) {
                        e10.f47089q |= 262144;
                        return;
                    }
                    return;
                case 68:
                    Boolean boolS0 = s0(str2);
                    e10.f47071O = boolS0;
                    if (boolS0 != null) {
                        e10.f47089q |= 524288;
                        return;
                    }
                    return;
                case 69:
                    String strM0 = m0(str2, str);
                    e10.f47073Q = strM0;
                    e10.f47074R = strM0;
                    e10.f47075S = strM0;
                    e10.f47089q |= 14680064;
                    return;
                case 70:
                    e10.f47073Q = m0(str2, str);
                    e10.f47089q |= 2097152;
                    return;
                case 71:
                    e10.f47074R = m0(str2, str);
                    e10.f47089q |= 4194304;
                    return;
                case 72:
                    e10.f47075S = m0(str2, str);
                    e10.f47089q |= 8388608;
                    return;
                case 73:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            e10.f47076T = Boolean.valueOf(!str2.equals("none"));
                            e10.f47089q |= 16777216;
                            return;
                        }
                        return;
                    }
                    return;
                case 74:
                    if (str2.indexOf(124) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            e10.f47077U = Boolean.valueOf(str2.equals("visible"));
                            e10.f47089q |= 33554432;
                            return;
                        }
                        return;
                    }
                    return;
                case 75:
                    if (!str2.equals("currentColor")) {
                        try {
                            e10.f47078V = b0(str2);
                        } catch (p314u4.j e11) {
                            Log.w("SVGParser", e11.getMessage());
                            return;
                        }
                        break;
                    } else {
                        e10.f47078V = p314u4.g.C0545g.a();
                    }
                    e10.f47089q |= 67108864;
                    return;
                case 76:
                    e10.f47079W = r0(str2);
                    e10.f47089q |= 134217728;
                    return;
                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                    p314u4.g.C3200c c3200cA0 = a0(str2);
                    e10.f47072P = c3200cA0;
                    if (c3200cA0 != null) {
                        e10.f47089q |= 1048576;
                        return;
                    }
                    return;
                case 78:
                    e10.f47080X = m0(str2, str);
                    e10.f47089q |= 268435456;
                    return;
                case 79:
                    e10.f47081Y = e0(str2);
                    e10.f47089q |= 536870912;
                    return;
                case 80:
                    e10.f47082Z = m0(str2, str);
                    e10.f47089q |= 1073741824;
                    return;
                case 81:
                    if (!str2.equals("currentColor")) {
                        try {
                            e10.f47083a0 = b0(str2);
                        } catch (p314u4.j e12) {
                            Log.w("SVGParser", e12.getMessage());
                            return;
                        }
                        break;
                    } else {
                        e10.f47083a0 = p314u4.g.C0545g.a();
                    }
                    e10.f47089q |= 2147483648L;
                    return;
                case 82:
                    e10.f47084b0 = r0(str2);
                    e10.f47089q |= 4294967296L;
                    return;
                case 83:
                    if (!str2.equals("currentColor")) {
                        try {
                            e10.f47085c0 = b0(str2);
                        } catch (p314u4.j e13) {
                            Log.w("SVGParser", e13.getMessage());
                            return;
                        }
                        break;
                    } else {
                        e10.f47085c0 = p314u4.g.C0545g.a();
                    }
                    e10.f47089q |= 8589934592L;
                    return;
                case 84:
                    e10.f47086d0 = r0(str2);
                    e10.f47089q |= 17179869184L;
                    return;
                case 85:
                    u4.g.E.i iVarM0 = M0(str2);
                    e10.f47087e0 = iVarM0;
                    if (iVarM0 != null) {
                        e10.f47089q |= 34359738368L;
                        return;
                    }
                    return;
                case 86:
                    u4.g.E.e eVarY0 = y0(str2);
                    e10.f47088f0 = eVarY0;
                    if (eVarY0 != null) {
                        e10.f47089q |= 137438953472L;
                        return;
                    }
                    return;
                default:
                    return;
            }
        } catch (p314u4.j unused) {
        }
    }

    private void T(u4.g.U u10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()] == 6 && ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10)))) {
                u10.f47166o = strTrim;
            }
        }
    }

    private void T0(Attributes attributes) throws p314u4.j {
        l("<radialGradient>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.Q q10 = new u4.g.Q();
        q10.f47157a = this.f47323a;
        q10.f47158b = this.f47324b;
        D(q10, attributes);
        S(q10, attributes);
        F(q10, attributes);
        O(q10, attributes);
        this.f47324b.b(q10);
        this.f47324b = q10;
    }

    private void U(u4.g.Z z10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 != 6) {
                if (i11 == 39) {
                    z10.f47171p = o0(strTrim);
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                z10.f47170o = strTrim;
            }
        }
    }

    private void U0(Attributes attributes) throws p314u4.j {
        l("<rect>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.B b10 = new u4.g.B();
        b10.f47157a = this.f47323a;
        b10.f47158b = this.f47324b;
        D(b10, attributes);
        S(b10, attributes);
        W(b10, attributes);
        C(b10, attributes);
        P(b10, attributes);
        this.f47324b.b(b10);
    }

    private void V(u4.g.a0 a0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                a0Var.f47174o = p0(strTrim);
            } else if (i11 == 2) {
                a0Var.f47175p = p0(strTrim);
            } else if (i11 == 19) {
                a0Var.f47176q = p0(strTrim);
            } else if (i11 == 20) {
                a0Var.f47177r = p0(strTrim);
            }
        }
    }

    private void V0(Attributes attributes) throws p314u4.j {
        l("<solidColor>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.C c10 = new u4.g.C();
        c10.f47157a = this.f47323a;
        c10.f47158b = this.f47324b;
        D(c10, attributes);
        S(c10, attributes);
        this.f47324b.b(c10);
        this.f47324b = c10;
    }

    private void W(p314u4.g.InterfaceC3210n interfaceC3210n, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            if (g.b(attributes.getLocalName(i10)) == g.transform) {
                interfaceC3210n.k(J0(attributes.getValue(i10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0() {
        this.f47323a = new p314u4.g();
    }

    private void X(u4.g.e0 e0Var, Attributes attributes) throws p314u4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                e0Var.f47203q = o0(strTrim);
            } else if (i11 == 2) {
                e0Var.f47204r = o0(strTrim);
            } else if (i11 == 3) {
                p314u4.g.C3212p c3212pO0 = o0(strTrim);
                e0Var.f47205s = c3212pO0;
                if (c3212pO0.i()) {
                    throw new p314u4.j("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p314u4.g.C3212p c3212pO1 = o0(strTrim);
                e0Var.f47206t = c3212pO1;
                if (c3212pO1.i()) {
                    throw new p314u4.j("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 == 6 && ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10)))) {
                e0Var.f47202p = strTrim;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(String str, String str2, String str3, Attributes attributes) throws p314u4.j {
        if (this.f47325c) {
            this.f47326d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            h hVarB = h.b(str2);
            switch (a.f47332a[hVarB.ordinal()]) {
                case 1:
                    a1(attributes);
                    break;
                case 2:
                case 3:
                    q(attributes);
                    break;
                case 4:
                    m(attributes);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    i1(attributes);
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    O0(attributes);
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    U0(attributes);
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    i(attributes);
                    break;
                case 9:
                    n(attributes);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    v(attributes);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    R0(attributes);
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    Q0(attributes);
                    break;
                case 13:
                    d1(attributes);
                    break;
                case 14:
                    h1(attributes);
                    break;
                case 15:
                    g1(attributes);
                    break;
                case 16:
                    k1(attributes);
                    break;
                case 17:
                    b1(attributes);
                    break;
                case 18:
                    x(attributes);
                    break;
                case 19:
                    w(attributes);
                    break;
                case 20:
                    T0(attributes);
                    break;
                case 21:
                    Y0(attributes);
                    break;
                case 22:
                case 23:
                    this.f47327e = true;
                    this.f47328f = hVarB;
                    break;
                case 24:
                    k(attributes);
                    break;
                case 25:
                    f1(attributes);
                    break;
                case 26:
                    P0(attributes);
                    break;
                case 27:
                    u(attributes);
                    break;
                case 28:
                    j1(attributes);
                    break;
                case 29:
                    y(attributes);
                    break;
                case 30:
                    Z0(attributes);
                    break;
                case 31:
                    V0(attributes);
                    break;
                default:
                    this.f47325c = true;
                    this.f47326d = 1;
                    break;
            }
        }
    }

    private void Y(u4.g.R r10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 7) {
                w0(r10, strTrim);
            } else if (i11 == 87) {
                r10.f47165p = N0(strTrim);
            }
        }
    }

    private void Y0(Attributes attributes) throws p314u4.j {
        l("<stop>", new Object[0]);
        u4.g.J j10 = this.f47324b;
        if (j10 == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        if (!(j10 instanceof p314u4.g.AbstractC3206j)) {
            throw new p314u4.j("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        u4.g.D d10 = new u4.g.D();
        d10.f47157a = this.f47323a;
        d10.f47158b = this.f47324b;
        D(d10, attributes);
        S(d10, attributes);
        R(d10, attributes);
        this.f47324b.b(d10);
        this.f47324b = d10;
    }

    private void Z(String str) {
        this.f47323a.a(new p314u4.b(u4.b.f.screen, u4.b.u.Document).d(str));
    }

    private void Z0(Attributes attributes) throws p314u4.j {
        l("<style>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean zEquals = true;
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f47333b[g.b(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 88) {
                zEquals = strTrim.equals("text/css");
            } else if (i11 == 89) {
                str = strTrim;
            }
        }
        if (zEquals && p314u4.b.b(str, u4.b.f.screen)) {
            this.f47330h = true;
        } else {
            this.f47325c = true;
            this.f47326d = 1;
        }
    }

    private static p314u4.g.C3200c a0(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        i iVar = new i(str.substring(5));
        iVar.A();
        p314u4.g.C3212p c3212pQ0 = q0(iVar);
        iVar.z();
        p314u4.g.C3212p c3212pQ1 = q0(iVar);
        iVar.z();
        p314u4.g.C3212p c3212pQ2 = q0(iVar);
        iVar.z();
        p314u4.g.C3212p c3212pQ3 = q0(iVar);
        iVar.A();
        if (iVar.f(')') || iVar.h()) {
            return new p314u4.g.C3200c(c3212pQ0, c3212pQ1, c3212pQ2, c3212pQ3);
        }
        return null;
    }

    private void a1(Attributes attributes) throws p314u4.j {
        l("<svg>", new Object[0]);
        u4.g.F f10 = new u4.g.F();
        f10.f47157a = this.f47323a;
        f10.f47158b = this.f47324b;
        D(f10, attributes);
        S(f10, attributes);
        C(f10, attributes);
        Y(f10, attributes);
        Q(f10, attributes);
        u4.g.J j10 = this.f47324b;
        if (j10 == null) {
            this.f47323a.u(f10);
        } else {
            j10.b(f10);
        }
        this.f47324b = f10;
    }

    private static p314u4.g.C3203f b0(String str) throws p314u4.j {
        if (str.charAt(0) == '#') {
            p314u4.c cVarB = p314u4.c.b(str, 1, str.length());
            if (cVarB == null) {
                throw new p314u4.j("Bad hex colour value: " + str);
            }
            int iA = cVarB.a();
            if (iA == 4) {
                int iD = cVarB.d();
                int i10 = iD & 3840;
                int i11 = iD & 240;
                int i12 = iD & 15;
                return new p314u4.g.C3203f(i12 | (i10 << 8) | (-16777216) | (i10 << 12) | (i11 << 8) | (i11 << 4) | (i12 << 4));
            }
            if (iA == 5) {
                int iD2 = cVarB.d();
                int i13 = 61440 & iD2;
                int i14 = iD2 & 3840;
                int i15 = iD2 & 240;
                int i16 = iD2 & 15;
                return new p314u4.g.C3203f((i16 << 24) | (i16 << 28) | (i13 << 8) | (i13 << 4) | (i14 << 4) | i14 | i15 | (i15 >> 4));
            }
            if (iA == 7) {
                return new p314u4.g.C3203f(cVarB.d() | (-16777216));
            }
            if (iA == 9) {
                return new p314u4.g.C3203f((cVarB.d() >>> 8) | (cVarB.d() << 24));
            }
            throw new p314u4.j("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return c0(lowerCase);
            }
            i iVar = new i(str.substring(zStartsWith2 ? 5 : 4));
            iVar.A();
            float fN = iVar.n();
            float fD = iVar.d(fN);
            if (!Float.isNaN(fD)) {
                iVar.f('%');
            }
            float fD2 = iVar.d(fD);
            if (!Float.isNaN(fD2)) {
                iVar.f('%');
            }
            if (!zStartsWith2) {
                iVar.A();
                if (!Float.isNaN(fD2) && iVar.f(')')) {
                    return new p314u4.g.C3203f(s(fN, fD, fD2) | (-16777216));
                }
                throw new p314u4.j("Bad hsl() colour value: " + str);
            }
            float fD3 = iVar.d(fD2);
            iVar.A();
            if (!Float.isNaN(fD3) && iVar.f(')')) {
                return new p314u4.g.C3203f((j(fD3 * 256.0f) << 24) | s(fN, fD, fD2));
            }
            throw new p314u4.j("Bad hsla() colour value: " + str);
        }
        i iVar2 = new i(str.substring(zStartsWith ? 5 : 4));
        iVar2.A();
        float fN2 = iVar2.n();
        if (!Float.isNaN(fN2) && iVar2.f('%')) {
            fN2 = (fN2 * 256.0f) / 100.0f;
        }
        float fD4 = iVar2.d(fN2);
        if (!Float.isNaN(fD4) && iVar2.f('%')) {
            fD4 = (fD4 * 256.0f) / 100.0f;
        }
        float fD5 = iVar2.d(fD4);
        if (!Float.isNaN(fD5) && iVar2.f('%')) {
            fD5 = (fD5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            iVar2.A();
            if (!Float.isNaN(fD5) && iVar2.f(')')) {
                return new p314u4.g.C3203f((j(fN2) << 16) | (-16777216) | (j(fD4) << 8) | j(fD5));
            }
            throw new p314u4.j("Bad rgb() colour value: " + str);
        }
        float fD6 = iVar2.d(fD5);
        iVar2.A();
        if (!Float.isNaN(fD6) && iVar2.f(')')) {
            return new p314u4.g.C3203f((j(fD6 * 256.0f) << 24) | (j(fN2) << 16) | (j(fD4) << 8) | j(fD5));
        }
        throw new p314u4.j("Bad rgba() colour value: " + str);
    }

    private void b1(Attributes attributes) throws p314u4.j {
        l("<symbol>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.R t10 = new u4.g.T();
        t10.f47157a = this.f47323a;
        t10.f47158b = this.f47324b;
        D(t10, attributes);
        S(t10, attributes);
        C(t10, attributes);
        Y(t10, attributes);
        this.f47324b.b(t10);
        this.f47324b = t10;
    }

    private static p314u4.g.C3203f c0(String str) throws p314u4.j {
        Integer numA = c.a(str);
        if (numA != null) {
            return new p314u4.g.C3203f(numA.intValue());
        }
        throw new p314u4.j("Invalid colour keyword: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1(String str) {
        if (this.f47325c) {
            return;
        }
        if (this.f47327e) {
            if (this.f47329g == null) {
                this.f47329g = new StringBuilder(str.length());
            }
            this.f47329g.append(str);
        } else if (this.f47330h) {
            if (this.f47331i == null) {
                this.f47331i = new StringBuilder(str.length());
            }
            this.f47331i.append(str);
        } else if (this.f47324b instanceof u4.g.Y) {
            h(str);
        }
    }

    private static u4.g.O d0(String str) {
        str.hashCode();
        if (str.equals("none")) {
            return p314u4.g.C3203f.f47208v;
        }
        if (str.equals("currentColor")) {
            return p314u4.g.C0545g.a();
        }
        try {
            return b0(str);
        } catch (p314u4.j unused) {
            return null;
        }
    }

    private void d1(Attributes attributes) throws p314u4.j {
        l("<text>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.W w10 = new u4.g.W();
        w10.f47157a = this.f47323a;
        w10.f47158b = this.f47324b;
        D(w10, attributes);
        S(w10, attributes);
        W(w10, attributes);
        C(w10, attributes);
        V(w10, attributes);
        this.f47324b.b(w10);
        this.f47324b = w10;
    }

    private static u4.g.E.a e0(String str) {
        if ("nonzero".equals(str)) {
            return u4.g.E.a.NonZero;
        }
        if ("evenodd".equals(str)) {
            return u4.g.E.a.EvenOdd;
        }
        return null;
    }

    private void e1(char[] cArr, int i10, int i11) {
        if (this.f47325c) {
            return;
        }
        if (this.f47327e) {
            if (this.f47329g == null) {
                this.f47329g = new StringBuilder(i11);
            }
            this.f47329g.append(cArr, i10, i11);
        } else if (this.f47330h) {
            if (this.f47331i == null) {
                this.f47331i = new StringBuilder(i11);
            }
            this.f47331i.append(cArr, i10, i11);
        } else if (this.f47324b instanceof u4.g.Y) {
            h(new String(cArr, i10, i11));
        }
    }

    private static float f0(String str) throws p314u4.j {
        int length = str.length();
        if (length != 0) {
            return g0(str, 0, length);
        }
        throw new p314u4.j("Invalid float value (empty string)");
    }

    private void f1(Attributes attributes) throws p314u4.j {
        l("<textPath>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.Z z10 = new u4.g.Z();
        z10.f47157a = this.f47323a;
        z10.f47158b = this.f47324b;
        D(z10, attributes);
        S(z10, attributes);
        C(z10, attributes);
        U(z10, attributes);
        this.f47324b.b(z10);
        this.f47324b = z10;
        u4.g.J j10 = z10.f47158b;
        if (j10 instanceof u4.g.b0) {
            z10.p((u4.g.b0) j10);
        } else {
            z10.p(((u4.g.X) j10).g());
        }
    }

    private static float g0(String str, int i10, int i11) throws p314u4.j {
        float fB = new p314u4.d().b(str, i10, i11);
        if (!Float.isNaN(fB)) {
            return fB;
        }
        throw new p314u4.j("Invalid float value: " + str);
    }

    private void g1(Attributes attributes) throws p314u4.j {
        l("<tref>", new Object[0]);
        u4.g.J j10 = this.f47324b;
        if (j10 == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        if (!(j10 instanceof u4.g.Y)) {
            throw new p314u4.j("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        u4.g.U u10 = new u4.g.U();
        u10.f47157a = this.f47323a;
        u10.f47158b = this.f47324b;
        D(u10, attributes);
        S(u10, attributes);
        C(u10, attributes);
        T(u10, attributes);
        this.f47324b.b(u10);
        u4.g.J j11 = u10.f47158b;
        if (j11 instanceof u4.g.b0) {
            u10.p((u4.g.b0) j11);
        } else {
            u10.p(((u4.g.X) j11).g());
        }
    }

    private void h(String str) {
        u4.g.H h10 = (u4.g.H) this.f47324b;
        int size = h10.f47136i.size();
        u4.g.N n10 = size == 0 ? null : h10.f47136i.get(size - 1);
        if (!(n10 instanceof u4.g.c0)) {
            this.f47324b.b(new u4.g.c0(str));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        u4.g.c0 c0Var = (u4.g.c0) n10;
        sb2.append(c0Var.f47186c);
        sb2.append(str);
        c0Var.f47186c = sb2.toString();
    }

    private static void h0(u4.g.E e10, String str) {
        String strS;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            i iVar = new i(str);
            Integer numA = null;
            u4.g.E.b bVarK0 = null;
            String str2 = null;
            while (true) {
                strS = iVar.s('/');
                iVar.A();
                if (strS != null) {
                    if (numA != null && bVarK0 != null) {
                        break;
                    }
                    if (!strS.equals("normal") && (numA != null || (numA = e.a(strS)) == null)) {
                        if (bVarK0 != null || (bVarK0 = k0(strS)) == null) {
                            if (str2 != null || !strS.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strS;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            p314u4.g.C3212p c3212pJ0 = j0(strS);
            if (iVar.f('/')) {
                iVar.A();
                String strR = iVar.r();
                if (strR != null) {
                    try {
                        o0(strR);
                    } catch (p314u4.j unused) {
                        return;
                    }
                }
                iVar.A();
            }
            e10.f47064H = i0(iVar.y());
            e10.f47065I = c3212pJ0;
            e10.f47066J = Integer.valueOf(numA == null ? 400 : numA.intValue());
            if (bVarK0 == null) {
                bVarK0 = u4.g.E.b.Normal;
            }
            e10.f47067K = bVarK0;
            e10.f47089q |= 122880;
        }
    }

    private void h1(Attributes attributes) throws p314u4.j {
        l("<tspan>", new Object[0]);
        u4.g.J j10 = this.f47324b;
        if (j10 == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        if (!(j10 instanceof u4.g.Y)) {
            throw new p314u4.j("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        u4.g.V v10 = new u4.g.V();
        v10.f47157a = this.f47323a;
        v10.f47158b = this.f47324b;
        D(v10, attributes);
        S(v10, attributes);
        C(v10, attributes);
        V(v10, attributes);
        this.f47324b.b(v10);
        this.f47324b = v10;
        u4.g.J j11 = v10.f47158b;
        if (j11 instanceof u4.g.b0) {
            v10.p((u4.g.b0) j11);
        } else {
            v10.p(((u4.g.X) j11).g());
        }
    }

    private void i(Attributes attributes) throws p314u4.j {
        l("<circle>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3201d c3201d = new p314u4.g.C3201d();
        c3201d.f47157a = this.f47323a;
        c3201d.f47158b = this.f47324b;
        D(c3201d, attributes);
        S(c3201d, attributes);
        W(c3201d, attributes);
        C(c3201d, attributes);
        A(c3201d, attributes);
        this.f47324b.b(c3201d);
    }

    private static List<String> i0(String str) {
        i iVar = new i(str);
        ArrayList arrayList = null;
        do {
            String strQ = iVar.q();
            if (strQ == null) {
                strQ = iVar.u(',');
            }
            if (strQ == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strQ);
            iVar.z();
        } while (!iVar.h());
        return arrayList;
    }

    private void i1(Attributes attributes) throws p314u4.j {
        l("<use>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.e0 e0Var = new u4.g.e0();
        e0Var.f47157a = this.f47323a;
        e0Var.f47158b = this.f47324b;
        D(e0Var, attributes);
        S(e0Var, attributes);
        W(e0Var, attributes);
        C(e0Var, attributes);
        X(e0Var, attributes);
        this.f47324b.b(e0Var);
        this.f47324b = e0Var;
    }

    private static int j(float f10) {
        if (f10 < 0.0f) {
            return 0;
        }
        if (f10 > 255.0f) {
            return 255;
        }
        return Math.round(f10);
    }

    private static p314u4.g.C3212p j0(String str) {
        try {
            p314u4.g.C3212p c3212pA = d.a(str);
            return c3212pA == null ? o0(str) : c3212pA;
        } catch (p314u4.j unused) {
            return null;
        }
    }

    private void j1(Attributes attributes) throws p314u4.j {
        l("<view>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.R f0Var = new u4.g.f0();
        f0Var.f47157a = this.f47323a;
        f0Var.f47158b = this.f47324b;
        D(f0Var, attributes);
        C(f0Var, attributes);
        Y(f0Var, attributes);
        this.f47324b.b(f0Var);
        this.f47324b = f0Var;
    }

    private void k(Attributes attributes) throws p314u4.j {
        l("<clipPath>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3202e c3202e = new p314u4.g.C3202e();
        c3202e.f47157a = this.f47323a;
        c3202e.f47158b = this.f47324b;
        D(c3202e, attributes);
        S(c3202e, attributes);
        W(c3202e, attributes);
        C(c3202e, attributes);
        B(c3202e, attributes);
        this.f47324b.b(c3202e);
        this.f47324b = c3202e;
    }

    private static u4.g.E.b k0(String str) {
        str.hashCode();
        switch (str) {
            case "oblique":
                return u4.g.E.b.Oblique;
            case "italic":
                return u4.g.E.b.Italic;
            case "normal":
                return u4.g.E.b.Normal;
            default:
                return null;
        }
    }

    private void k1(Attributes attributes) throws p314u4.j {
        l("<switch>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.S s10 = new u4.g.S();
        s10.f47157a = this.f47323a;
        s10.f47158b = this.f47324b;
        D(s10, attributes);
        S(s10, attributes);
        W(s10, attributes);
        C(s10, attributes);
        this.f47324b.b(s10);
        this.f47324b = s10;
    }

    private static Integer l0(String str) {
        return e.a(str);
    }

    private void m(Attributes attributes) throws p314u4.j {
        l("<defs>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3204h c3204h = new p314u4.g.C3204h();
        c3204h.f47157a = this.f47323a;
        c3204h.f47158b = this.f47324b;
        D(c3204h, attributes);
        S(c3204h, attributes);
        W(c3204h, attributes);
        this.f47324b.b(c3204h);
        this.f47324b = c3204h;
    }

    private static String m0(String str, String str2) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    private void n(Attributes attributes) throws p314u4.j {
        l("<ellipse>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3205i c3205i = new p314u4.g.C3205i();
        c3205i.f47157a = this.f47323a;
        c3205i.f47158b = this.f47324b;
        D(c3205i, attributes);
        S(c3205i, attributes);
        W(c3205i, attributes);
        C(c3205i, attributes);
        E(c3205i, attributes);
        this.f47324b.b(c3205i);
    }

    private Float n0(String str) throws p314u4.j {
        if (str.length() == 0) {
            throw new p314u4.j("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z10 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z10 = false;
        }
        try {
            float fG0 = g0(str, 0, length);
            float f10 = 100.0f;
            if (z10) {
                fG0 /= 100.0f;
            }
            if (fG0 < 0.0f) {
                f10 = 0.0f;
            } else if (fG0 <= 100.0f) {
                f10 = fG0;
            }
            return Float.valueOf(f10);
        } catch (NumberFormatException e10) {
            throw new p314u4.j("Invalid offset value in <stop>: " + str, e10);
        }
    }

    static p314u4.g.C3212p o0(String str) throws p314u4.j {
        if (str.length() == 0) {
            throw new p314u4.j("Invalid length value (empty string)");
        }
        int length = str.length();
        u4.g.d0 d0VarValueOf = u4.g.d0.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            d0VarValueOf = u4.g.d0.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                d0VarValueOf = u4.g.d0.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new p314u4.j("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new p314u4.g.C3212p(g0(str, 0, length), d0VarValueOf);
        } catch (NumberFormatException e10) {
            throw new p314u4.j("Invalid length value: " + str, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2, String str3) {
        if (this.f47325c) {
            int i10 = this.f47326d - 1;
            this.f47326d = i10;
            if (i10 == 0) {
                this.f47325c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i11 = a.f47332a[h.b(str2).ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 4 && i11 != 5 && i11 != 13 && i11 != 14) {
                switch (i11) {
                    case 22:
                    case 23:
                        this.f47327e = false;
                        StringBuilder sb2 = this.f47329g;
                        if (sb2 != null) {
                            h hVar = this.f47328f;
                            if (hVar == h.title) {
                                this.f47323a.v(sb2.toString());
                            } else if (hVar == h.desc) {
                                this.f47323a.q(sb2.toString());
                            }
                            this.f47329g.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb3 = this.f47331i;
                        if (sb3 != null) {
                            this.f47330h = false;
                            Z(sb3.toString());
                            this.f47331i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.f47324b = ((u4.g.N) this.f47324b).f47158b;
        }
    }

    private static List<p314u4.g.C3212p> p0(String str) throws p314u4.j {
        if (str.length() == 0) {
            throw new p314u4.j("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        i iVar = new i(str);
        iVar.A();
        while (!iVar.h()) {
            float fN = iVar.n();
            if (Float.isNaN(fN)) {
                throw new p314u4.j("Invalid length list value: " + iVar.b());
            }
            u4.g.d0 d0VarV = iVar.v();
            if (d0VarV == null) {
                d0VarV = u4.g.d0.px;
            }
            arrayList.add(new p314u4.g.C3212p(fN, d0VarV));
            iVar.z();
        }
        return arrayList;
    }

    private void q(Attributes attributes) throws p314u4.j {
        l("<g>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3209m c3209m = new p314u4.g.C3209m();
        c3209m.f47157a = this.f47323a;
        c3209m.f47158b = this.f47324b;
        D(c3209m, attributes);
        S(c3209m, attributes);
        W(c3209m, attributes);
        C(c3209m, attributes);
        this.f47324b.b(c3209m);
        this.f47324b = c3209m;
    }

    private static p314u4.g.C3212p q0(i iVar) {
        return iVar.g("auto") ? new p314u4.g.C3212p(0.0f) : iVar.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str, Map<String, String> map) {
        if (str.equals("xml-stylesheet")) {
            p314u4.g.k();
        }
    }

    private static Float r0(String str) {
        try {
            float fF0 = f0(str);
            float f10 = 0.0f;
            if (fF0 < 0.0f) {
                fF0 = f10;
            } else {
                f10 = 1.0f;
                if (fF0 > 1.0f) {
                    fF0 = f10;
                }
            }
            return Float.valueOf(fF0);
        } catch (p314u4.j unused) {
            return null;
        }
    }

    private static int s(float f10, float f11, float f12) {
        float f13 = 0.0f;
        float f14 = f10 % 360.0f;
        if (f10 < 0.0f) {
            f14 += 360.0f;
        }
        float f15 = f14 / 60.0f;
        float f16 = f11 / 100.0f;
        float f17 = f12 / 100.0f;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 >= 0.0f) {
            f13 = f17 > 1.0f ? 1.0f : f17;
        }
        float f18 = f13 <= 0.5f ? (f16 + 1.0f) * f13 : (f13 + f16) - (f16 * f13);
        float f19 = (f13 * 2.0f) - f18;
        return j(t(f19, f18, f15 - 2.0f) * 256.0f) | (j(t(f19, f18, f15 + 2.0f) * 256.0f) << 16) | (j(t(f19, f18, f15) * 256.0f) << 8);
    }

    private static Boolean s0(String str) {
        str.hashCode();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    private static float t(float f10, float f11, float f12) {
        float f13;
        if (f12 < 0.0f) {
            f12 += 6.0f;
        }
        if (f12 >= 6.0f) {
            f12 -= 6.0f;
        }
        if (f12 < 1.0f) {
            f13 = (f11 - f10) * f12;
        } else {
            if (f12 < 3.0f) {
                return f11;
            }
            if (f12 >= 4.0f) {
                return f10;
            }
            f13 = (f11 - f10) * (4.0f - f12);
        }
        return f13 + f10;
    }

    private static u4.g.O t0(String str) {
        if (!str.startsWith("url(")) {
            return d0(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new p314u4.g.C3217u(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new p314u4.g.C3217u(strTrim, strTrim2.length() > 0 ? d0(strTrim2) : null);
    }

    private void u(Attributes attributes) throws p314u4.j {
        l("<image>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3211o c3211o = new p314u4.g.C3211o();
        c3211o.f47157a = this.f47323a;
        c3211o.f47158b = this.f47324b;
        D(c3211o, attributes);
        S(c3211o, attributes);
        W(c3211o, attributes);
        C(c3211o, attributes);
        G(c3211o, attributes);
        this.f47324b.b(c3211o);
        this.f47324b = c3211o;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0282  */
    /* JADX WARN: Code duplicated, block: B:117:0x027b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x027c  */
    private static p314u4.g.C3219w u0(String str) {
        float fD;
        float fD2;
        float f10;
        float f11;
        i iVar = new i(str);
        p314u4.g.C3219w c3219w = new p314u4.g.C3219w();
        if (iVar.h()) {
            return c3219w;
        }
        int iIntValue = iVar.l().intValue();
        int i10 = 109;
        if (iIntValue != 77 && iIntValue != 109) {
            return c3219w;
        }
        int iIntValue2 = iIntValue;
        float f12 = 0.0f;
        float fN = 0.0f;
        float f13 = 0.0f;
        float fD3 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (true) {
            iVar.A();
            switch (iIntValue2) {
                case 65:
                case 97:
                    float fN2 = iVar.n();
                    float fD4 = iVar.d(fN2);
                    float fD5 = iVar.d(fD4);
                    Boolean boolC = iVar.c(Float.valueOf(fD5));
                    Boolean boolC2 = iVar.c(boolC);
                    float fE = iVar.e(boolC2);
                    float fD6 = iVar.d(fE);
                    if (!Float.isNaN(fD6) && fN2 >= 0.0f && fD4 >= 0.0f) {
                        if (iIntValue2 == 97) {
                            fE += f12;
                            fD6 += f13;
                        }
                        c3219w.d(fN2, fD4, fD5, boolC.booleanValue(), boolC2.booleanValue(), fE, fD6);
                        f12 = fE;
                        fN = f12;
                        f13 = fD6;
                        fD3 = f13;
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 67:
                case 99:
                    float fN3 = iVar.n();
                    float fD7 = iVar.d(fN3);
                    float fD8 = iVar.d(fD7);
                    float fD9 = iVar.d(fD8);
                    fD = iVar.d(fD9);
                    fD2 = iVar.d(fD);
                    if (!Float.isNaN(fD2)) {
                        if (iIntValue2 == 99) {
                            fD += f12;
                            fD2 += f13;
                            fN3 += f12;
                            fD7 += f13;
                            fD8 += f12;
                            fD9 += f13;
                        }
                        f10 = fD8;
                        f11 = fD9;
                        c3219w.c(fN3, fD7, f10, f11, fD, fD2);
                        fN = f10;
                        f12 = fD;
                        fD3 = f11;
                        f13 = fD2;
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 72:
                case 104:
                    float fN4 = iVar.n();
                    if (!Float.isNaN(fN4)) {
                        if (iIntValue2 == 104) {
                            fN4 += f12;
                        }
                        f12 = fN4;
                        c3219w.e(f12, f13);
                        fN = f12;
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 76:
                case 108:
                    float fN5 = iVar.n();
                    float fD10 = iVar.d(fN5);
                    if (!Float.isNaN(fD10)) {
                        if (iIntValue2 == 108) {
                            fN5 += f12;
                            fD10 += f13;
                        }
                        f12 = fN5;
                        f13 = fD10;
                        c3219w.e(f12, f13);
                        fN = f12;
                        fD3 = f13;
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                case 109:
                    float fN6 = iVar.n();
                    float fD11 = iVar.d(fN6);
                    if (!Float.isNaN(fD11)) {
                        if (iIntValue2 == i10 && !c3219w.i()) {
                            fN6 += f12;
                            fD11 += f13;
                        }
                        f12 = fN6;
                        f13 = fD11;
                        c3219w.b(f12, f13);
                        fN = f12;
                        f14 = fN;
                        fD3 = f13;
                        f15 = fD3;
                        iIntValue2 = iIntValue2 != i10 ? 76 : 108;
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 81:
                case 113:
                    fN = iVar.n();
                    fD3 = iVar.d(fN);
                    float fD12 = iVar.d(fD3);
                    float fD13 = iVar.d(fD12);
                    if (!Float.isNaN(fD13)) {
                        if (iIntValue2 == 113) {
                            fD12 += f12;
                            fD13 += f13;
                            fN += f12;
                            fD3 += f13;
                        }
                        f12 = fD12;
                        f13 = fD13;
                        c3219w.a(fN, fD3, f12, f13);
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 83:
                case 115:
                    float f16 = (f12 * 2.0f) - fN;
                    float f17 = (2.0f * f13) - fD3;
                    float fN7 = iVar.n();
                    float fD14 = iVar.d(fN7);
                    fD = iVar.d(fD14);
                    fD2 = iVar.d(fD);
                    if (!Float.isNaN(fD2)) {
                        if (iIntValue2 == 115) {
                            fD += f12;
                            fD2 += f13;
                            fN7 += f12;
                            fD14 += f13;
                        }
                        f10 = fN7;
                        f11 = fD14;
                        c3219w.c(f16, f17, f10, f11, fD, fD2);
                        fN = f10;
                        f12 = fD;
                        fD3 = f11;
                        f13 = fD2;
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 84:
                case 116:
                    fN = (f12 * 2.0f) - fN;
                    fD3 = (2.0f * f13) - fD3;
                    float fN8 = iVar.n();
                    float fD15 = iVar.d(fN8);
                    if (!Float.isNaN(fD15)) {
                        if (iIntValue2 == 116) {
                            fN8 += f12;
                            fD15 += f13;
                        }
                        f12 = fN8;
                        f13 = fD15;
                        c3219w.a(fN, fD3, f12, f13);
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 86:
                case 118:
                    float fN9 = iVar.n();
                    if (!Float.isNaN(fN9)) {
                        if (iIntValue2 == 118) {
                            fN9 += f13;
                        }
                        f13 = fN9;
                        c3219w.e(f12, f13);
                        fD3 = f13;
                        iVar.z();
                        if (iVar.h()) {
                            if (iVar.i()) {
                                iIntValue2 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    } else {
                        Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                    }
                    break;
                case 90:
                case 122:
                    c3219w.close();
                    f12 = f14;
                    fN = f12;
                    f13 = f15;
                    fD3 = f13;
                    iVar.z();
                    if (iVar.h()) {
                        if (iVar.i()) {
                            iIntValue2 = iVar.l().intValue();
                        }
                        i10 = 109;
                    }
                    break;
                default:
                    break;
            }
            return c3219w;
        }
    }

    private void v(Attributes attributes) throws p314u4.j {
        l("<line>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3213q c3213q = new p314u4.g.C3213q();
        c3213q.f47157a = this.f47323a;
        c3213q.f47158b = this.f47324b;
        D(c3213q, attributes);
        S(c3213q, attributes);
        W(c3213q, attributes);
        C(c3213q, attributes);
        H(c3213q, attributes);
        this.f47324b.b(c3213q);
    }

    static p314u4.e v0(String str) throws p314u4.j {
        u4.e.b bVar;
        i iVar = new i(str);
        iVar.A();
        String strR = iVar.r();
        if ("defer".equals(strR)) {
            iVar.A();
            strR = iVar.r();
        }
        u4.e.a aVarA = b.a(strR);
        iVar.A();
        if (iVar.h()) {
            bVar = null;
        } else {
            String strR2 = iVar.r();
            strR2.hashCode();
            if (strR2.equals("meet")) {
                bVar = u4.e.b.meet;
            } else {
                if (!strR2.equals("slice")) {
                    throw new p314u4.j("Invalid preserveAspectRatio definition: " + str);
                }
                bVar = u4.e.b.slice;
            }
        }
        return new p314u4.e(aVarA, bVar);
    }

    private void w(Attributes attributes) throws p314u4.j {
        l("<linearGradient>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        u4.g.M m10 = new u4.g.M();
        m10.f47157a = this.f47323a;
        m10.f47158b = this.f47324b;
        D(m10, attributes);
        S(m10, attributes);
        F(m10, attributes);
        I(m10, attributes);
        this.f47324b.b(m10);
        this.f47324b = m10;
    }

    private static void w0(u4.g.P p10, String str) {
        p10.f47159o = v0(str);
    }

    private void x(Attributes attributes) throws p314u4.j {
        l("<marker>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3214r c3214r = new p314u4.g.C3214r();
        c3214r.f47157a = this.f47323a;
        c3214r.f47158b = this.f47324b;
        D(c3214r, attributes);
        S(c3214r, attributes);
        C(c3214r, attributes);
        Y(c3214r, attributes);
        J(c3214r, attributes);
        this.f47324b.b(c3214r);
        this.f47324b = c3214r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> x0(i iVar) {
        HashMap map = new HashMap();
        iVar.A();
        String strS = iVar.s('=');
        while (strS != null) {
            iVar.f('=');
            map.put(strS, iVar.q());
            iVar.A();
            strS = iVar.s('=');
        }
        return map;
    }

    private void y(Attributes attributes) throws p314u4.j {
        l("<mask>", new Object[0]);
        if (this.f47324b == null) {
            throw new p314u4.j("Invalid document. Root element must be <svg>");
        }
        p314u4.g.C3215s c3215s = new p314u4.g.C3215s();
        c3215s.f47157a = this.f47323a;
        c3215s.f47158b = this.f47324b;
        D(c3215s, attributes);
        S(c3215s, attributes);
        C(c3215s, attributes);
        K(c3215s, attributes);
        this.f47324b.b(c3215s);
        this.f47324b = c3215s;
    }

    private static u4.g.E.e y0(String str) {
        str.hashCode();
        switch (str) {
            case "optimizeQuality":
                return u4.g.E.e.optimizeQuality;
            case "auto":
                return u4.g.E.e.auto;
            case "optimizeSpeed":
                return u4.g.E.e.optimizeSpeed;
            default:
                return null;
        }
    }

    private static Set<String> z0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            String strR = iVar.r();
            if (strR.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strR.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            iVar.A();
        }
        return hashSet;
    }

    p314u4.g z(InputStream inputStream, boolean z10) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i10 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i10 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            L0(inputStream, z10);
            return this.f47323a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
    }

    private void l(String str, Object... objArr) {
    }
}
