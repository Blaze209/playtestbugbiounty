package M7;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: renamed from: M7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0863m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f5970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5971b;

    public C0863m(Context context) {
        C0860j.l(context);
        Resources resources = context.getResources();
        this.f5970a = resources;
        this.f5971b = resources.getResourcePackageName(com.google.android.gms.common.i.f26723a);
    }

    public String a(String str) {
        int identifier = this.f5970a.getIdentifier(str, "string", this.f5971b);
        if (identifier == 0) {
            return null;
        }
        return this.f5970a.getString(identifier);
    }
}
