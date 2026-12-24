package p376y6;

import G5.b;
import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.modules.network.k;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import ke.B;
import ke.C2911d;
import ke.t;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ReactOkHttpNetworkFetcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ly6/c;", "LG5/b;", "Lke/z;", "okHttpClient", "<init>", "(Lke/z;)V", "Lcom/facebook/react/bridge/ReadableMap;", "readableMap", "", "", "p", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;", "LG5/b$b;", "fetchState", "Lcom/facebook/imagepipeline/producers/Y$a;", "callback", "Lqc/E;", "j", "(LG5/b$b;Lcom/facebook/imagepipeline/producers/Y$a;)V", "e", "Lke/z;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z okHttpClient;

    /* JADX INFO: compiled from: ReactOkHttpNetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49888a;

        static {
            int[] iArr = new int[p376y6.a.values().length];
            try {
                iArr[p376y6.a.RELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p376y6.a.FORCE_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p376y6.a.ONLY_IF_CACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p376y6.a.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f49888a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(z okHttpClient) {
        super(okHttpClient);
        l.g(okHttpClient, "okHttpClient");
        this.okHttpClient = okHttpClient;
    }

    private final Map<String, String> p(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        HashMap map = new HashMap();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            String string = readableMap.getString(strNextKey);
            if (string != null) {
                map.put(strNextKey, string);
            }
        }
        return map;
    }

    @Override // G5.b, com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: j */
    public void d(b.C0046b fetchState, Y.a callback) {
        Map<String, String> mapP;
        l.g(fetchState, "fetchState");
        l.g(callback, "callback");
        fetchState.submitTime = SystemClock.elapsedRealtime();
        Uri uriG = fetchState.g();
        l.f(uriG, "getUri(...)");
        C2911d.a aVar = new C2911d.a();
        if (fetchState.b().p() instanceof b) {
            U5.b bVarP = fetchState.b().p();
            l.e(bVarP, "null cannot be cast to non-null type com.facebook.react.modules.fresco.ReactNetworkImageRequest");
            b bVar = (b) bVarP;
            mapP = p(bVar.getHeaders());
            int i10 = a.f49888a[bVar.getCacheControl().ordinal()];
            if (i10 == 1) {
                aVar.e().d();
            } else if (i10 == 2) {
                aVar.c(Integer.MAX_VALUE, TimeUnit.SECONDS);
            } else if (i10 == 3) {
                aVar.f().c(Integer.MAX_VALUE, TimeUnit.SECONDS);
            } else {
                if (i10 != 4) {
                    throw new p262qc.l();
                }
                aVar.e();
            }
        } else {
            aVar.e();
            mapP = null;
        }
        t tVarB = k.b(mapP);
        B.a aVarC = new B.a().c(aVar.a());
        String string = uriG.toString();
        l.f(string, "toString(...)");
        B.a aVarL = aVarC.l(string);
        l.d(tVarB);
        k(fetchState, callback, aVarL.f(tVarB).d().b());
    }
}
