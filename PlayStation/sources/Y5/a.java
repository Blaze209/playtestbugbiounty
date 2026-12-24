package Y5;

import M5.c;
import O5.e;
import O5.i;
import O5.j;
import O5.o;
import T4.f;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.content.res.h;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: XmlFormatDecoder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001d"}, d2 = {"LY5/a;", "LM5/c;", "Landroid/content/res/Resources;", "resources", "<init>", "(Landroid/content/res/Resources;)V", "", "xmlResourceName", "", "b", "(Ljava/lang/String;)I", "Landroid/net/Uri;", "xmlResource", "c", "(Landroid/net/Uri;)I", "LO5/j;", "encodedImage", "length", "LO5/o;", "qualityInfo", "LJ5/c;", "options", "LO5/e;", "a", "(LO5/j;ILO5/o;LJ5/c;)LO5/e;", "Landroid/content/res/Resources;", "", "Ljava/util/Map;", "resourceIdCache", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Resources resources;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Integer> resourceIdCache;

    public a(Resources resources) {
        l.g(resources, "resources");
        this.resources = resources;
        this.resourceIdCache = new ConcurrentHashMap();
    }

    private final int b(String xmlResourceName) {
        Map<String, Integer> map = this.resourceIdCache;
        Integer numValueOf = map.get(xmlResourceName);
        if (numValueOf == null) {
            Uri uri = Uri.parse(xmlResourceName);
            l.f(uri, "parse(...)");
            numValueOf = Integer.valueOf(c(uri));
            map.put(xmlResourceName, numValueOf);
        }
        return numValueOf.intValue();
    }

    private final int c(Uri xmlResource) {
        Integer numJ;
        if (!f.n(xmlResource) && !f.p(xmlResource)) {
            throw new IllegalStateException(("Unsupported uri " + xmlResource).toString());
        }
        List<String> pathSegments = xmlResource.getPathSegments();
        l.f(pathSegments, "getPathSegments(...)");
        String str = (String) C3181o.t0(pathSegments);
        if (str != null && (numJ = Zd.l.j(str)) != null) {
            return numJ.intValue();
        }
        throw new IllegalStateException(("Unable to read resource ID from " + xmlResource.getPath()).toString());
    }

    @Override // M5.c
    public e a(j encodedImage, int length, o qualityInfo, J5.c options) {
        l.g(encodedImage, "encodedImage");
        l.g(qualityInfo, "qualityInfo");
        l.g(options, "options");
        try {
            String strM0 = encodedImage.m0();
            if (strM0 == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            Drawable drawableF = h.f(this.resources, b(strM0), null);
            if (drawableF != null) {
                return new i(drawableF);
            }
            return null;
        } catch (Throwable th) {
            M4.a.n("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }
}
