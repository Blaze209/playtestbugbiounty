package p117h2;

import S8.d;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.dylanvann.fastimage.FastImageErrorConstants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p021b1.a;
import p037c1.C;
import p037c1.C1774a;
import p037c1.InterfaceC1782i;
import p037c1.S;
import p054d2.r;

/* JADX INFO: compiled from: SsaParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f35433g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f35435b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, c> f35437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f35438e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f35439f = -3.4028235E38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f35436c = new C();

    public b(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f35434a = false;
            this.f35435b = null;
            return;
        }
        this.f35434a = true;
        String strL = S.L(list.get(0));
        C1774a.a(strL.startsWith("Format:"));
        this.f35435b = (a) C1774a.f(a.a(strL));
        j(new C(list.get(1)), d.f7951c);
    }

    private static int d(long j10, List<Long> list, List<List<a>> list2) {
        int i10;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (list.get(size).longValue() == j10) {
                return size;
            }
            if (list.get(size).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList(list2.get(i10 - 1)));
        return i10;
    }

    private static float e(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static a f(String str, c cVar, c.b bVar, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        a.b bVarO = new a.b().o(spannableString);
        if (cVar != null) {
            if (cVar.f35442c != null) {
                spannableString.setSpan(new ForegroundColorSpan(cVar.f35442c.intValue()), 0, spannableString.length(), 33);
            }
            if (cVar.f35449j == 3 && cVar.f35443d != null) {
                spannableString.setSpan(new BackgroundColorSpan(cVar.f35443d.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = cVar.f35444e;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                bVarO.q(f12 / f11, 1);
            }
            boolean z10 = cVar.f35445f;
            if (z10 && cVar.f35446g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (cVar.f35446g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (cVar.f35447h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (cVar.f35448i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i10 = bVar.f35465a;
        if (i10 == -1) {
            i10 = cVar != null ? cVar.f35441b : -1;
        }
        bVarO.p(p(i10)).l(o(i10)).i(n(i10));
        PointF pointF = bVar.f35466b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            bVarO.k(e(bVarO.d()));
            bVarO.h(e(bVarO.c()), 0);
        } else {
            bVarO.k(pointF.x / f10);
            bVarO.h(bVar.f35466b.y / f11, 0);
        }
        return bVarO.a();
    }

    private Charset g(C c10) {
        Charset charsetP = c10.P();
        return charsetP != null ? charsetP : d.f7951c;
    }

    private void h(String str, a aVar, List<List<a>> list, List<Long> list2) {
        int i10;
        C1774a.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", aVar.f35432e);
        if (strArrSplit.length != aVar.f35432e) {
            p037c1.r.i("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jM = m(strArrSplit[aVar.f35428a]);
        if (jM == -9223372036854775807L) {
            p037c1.r.i("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jM2 = m(strArrSplit[aVar.f35429b]);
        if (jM2 == -9223372036854775807L) {
            p037c1.r.i("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map<String, c> map = this.f35437d;
        c cVar = (map == null || (i10 = aVar.f35430c) == -1) ? null : map.get(strArrSplit[i10].trim());
        String str2 = strArrSplit[aVar.f35431d];
        a aVarF = f(c.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), cVar, c.b.b(str2), this.f35438e, this.f35439f);
        int iD = d(jM2, list2, list);
        for (int iD2 = d(jM, list2, list); iD2 < iD; iD2++) {
            list.get(iD2).add(aVarF);
        }
    }

    private void i(C c10, List<List<a>> list, List<Long> list2, Charset charset) {
        a aVarA = this.f35434a ? this.f35435b : null;
        while (true) {
            String strT = c10.t(charset);
            if (strT == null) {
                return;
            }
            if (strT.startsWith("Format:")) {
                aVarA = a.a(strT);
            } else if (strT.startsWith("Dialogue:")) {
                if (aVarA == null) {
                    p037c1.r.i("SsaParser", "Skipping dialogue line before complete format: " + strT);
                } else {
                    h(strT, aVarA, list, list2);
                }
            }
        }
    }

    private void j(C c10, Charset charset) {
        while (true) {
            String strT = c10.t(charset);
            if (strT == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strT)) {
                k(c10, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strT)) {
                this.f35437d = l(c10, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strT)) {
                p037c1.r.g("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strT)) {
                return;
            }
        }
    }

    private void k(C c10, Charset charset) {
        while (true) {
            String strT = c10.t(charset);
            if (strT == null) {
                return;
            }
            if (c10.a() != 0 && c10.h(charset) == '[') {
                return;
            }
            String[] strArrSplit = strT.split(":");
            if (strArrSplit.length == 2) {
                String strE = S8.b.e(strArrSplit[0].trim());
                strE.hashCode();
                if (strE.equals("playresx")) {
                    this.f35438e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strE.equals("playresy")) {
                    try {
                        this.f35439f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, c> l(C c10, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strT = c10.t(charset);
            if (strT == null || (c10.a() != 0 && c10.h(charset) == '[')) {
                break;
            }
            if (strT.startsWith("Format:")) {
                aVarA = c.a.a(strT);
            } else if (strT.startsWith("Style:")) {
                if (aVarA == null) {
                    p037c1.r.i("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strT);
                } else {
                    c cVarB = c.b(strT, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.f35440a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long m(String str) {
        Matcher matcher = f35433g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) S.l(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) S.l(matcher.group(2))) * 60000000) + (Long.parseLong((String) S.l(matcher.group(3))) * 1000000) + (Long.parseLong((String) S.l(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    private static int n(int i10) {
        switch (i10) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                return Integer.MIN_VALUE;
            case 0:
            default:
                p037c1.r.i("SsaParser", "Unknown alignment: " + i10);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return 1;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                return 0;
        }
    }

    private static int o(int i10) {
        switch (i10) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                return Integer.MIN_VALUE;
            case 0:
            default:
                p037c1.r.i("SsaParser", "Unknown alignment: " + i10);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return 0;
            case 2:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return 1;
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
                return 2;
        }
    }

    private static Layout.Alignment p(int i10) {
        switch (i10) {
            case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                return null;
            case 0:
            default:
                p037c1.r.i("SsaParser", "Unknown alignment: " + i10);
                return null;
            case 1:
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // p054d2.r
    public void b(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1782i<p054d2.d> interfaceC1782i) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.f35436c.S(bArr, i10 + i11);
        this.f35436c.U(i10);
        Charset charsetG = g(this.f35436c);
        if (!this.f35434a) {
            j(this.f35436c, charsetG);
        }
        i(this.f35436c, arrayList3, arrayList4, charsetG);
        ArrayList arrayList5 = (bVar.f30805a == -9223372036854775807L || !bVar.f30806b) ? null : new ArrayList();
        int i12 = 0;
        while (i12 < arrayList3.size()) {
            List<a> list = arrayList3.get(i12);
            if (list.isEmpty() && i12 != 0) {
                arrayList = arrayList3;
                arrayList2 = arrayList4;
            } else {
                if (i12 == arrayList3.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = arrayList4.get(i12).longValue();
                long jLongValue2 = arrayList4.get(i12 + 1).longValue() - arrayList4.get(i12).longValue();
                arrayList = arrayList3;
                arrayList2 = arrayList4;
                long j10 = bVar.f30805a;
                if (j10 == -9223372036854775807L || jLongValue >= j10) {
                    interfaceC1782i.accept(new p054d2.d(list, jLongValue, jLongValue2));
                } else if (arrayList5 != null) {
                    arrayList5.add(new p054d2.d(list, jLongValue, jLongValue2));
                }
            }
            i12++;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        }
        if (arrayList5 != null) {
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                interfaceC1782i.accept((p054d2.d) it.next());
            }
        }
    }

    @Override // p054d2.r
    public int c() {
        return 1;
    }
}
