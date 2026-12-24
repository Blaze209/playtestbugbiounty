package G5;

import K5.C0793u;
import android.content.Context;
import ke.z;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: OkHttpImagePipelineConfigFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LG5/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lke/z;", "okHttpClient", "LK5/u$a;", "a", "(Landroid/content/Context;Lke/z;)LK5/u$a;", "imagepipeline-okhttp3_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3209a = new a();

    private a() {
    }

    public static final C0793u.a a(Context context, z okHttpClient) {
        l.g(context, "context");
        l.g(okHttpClient, "okHttpClient");
        return C0793u.INSTANCE.i(context).S(new b(okHttpClient));
    }
}
