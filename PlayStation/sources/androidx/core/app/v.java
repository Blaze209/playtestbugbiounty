package androidx.core.app;

import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: RemoteInput.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f16096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence[] f16097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f16098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f16099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f16100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<String> f16101g;

    /* JADX INFO: compiled from: RemoteInput.java */
    static class a {
        static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static RemoteInput b(v vVar) {
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(vVar.i()).setLabel(vVar.h()).setChoices(vVar.e()).setAllowFreeFormInput(vVar.c()).addExtras(vVar.g());
            Set<String> setD = vVar.d();
            if (setD != null) {
                Iterator<String> it = setD.iterator();
                while (it.hasNext()) {
                    b.d(builderAddExtras, it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(builderAddExtras, vVar.f());
            }
            return builderAddExtras.build();
        }

        static Bundle c(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    static class b {
        static void a(v vVar, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(v.a(vVar), intent, map);
        }

        static Set<String> b(Object obj) {
            return ((RemoteInput) obj).getAllowedDataTypes();
        }

        static Map<String, Uri> c(Intent intent, String str) {
            return RemoteInput.getDataResultsFromIntent(intent, str);
        }

        static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    static class c {
        static int a(Object obj) {
            return ((RemoteInput) obj).getEditChoicesBeforeSending();
        }

        static RemoteInput.Builder b(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16102a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f16105d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence[] f16106e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<String> f16103b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Bundle f16104c = new Bundle();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16107f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16108g = 0;

        public d(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f16102a = str;
        }

        public v a() {
            return new v(this.f16102a, this.f16105d, this.f16106e, this.f16107f, this.f16108g, this.f16104c, this.f16103b);
        }

        public d b(boolean z10) {
            this.f16107f = z10;
            return this;
        }

        public d c(CharSequence[] charSequenceArr) {
            this.f16106e = charSequenceArr;
            return this;
        }

        public d d(int i10) {
            this.f16108g = i10;
            return this;
        }

        public d e(CharSequence charSequence) {
            this.f16105d = charSequence;
            return this;
        }
    }

    v(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set<String> set) {
        this.f16095a = str;
        this.f16096b = charSequence;
        this.f16097c = charSequenceArr;
        this.f16098d = z10;
        this.f16099e = i10;
        this.f16100f = bundle;
        this.f16101g = set;
        if (f() == 2 && !c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    static RemoteInput a(v vVar) {
        return a.b(vVar);
    }

    static RemoteInput[] b(v[] vVarArr) {
        if (vVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[vVarArr.length];
        for (int i10 = 0; i10 < vVarArr.length; i10++) {
            remoteInputArr[i10] = a(vVarArr[i10]);
        }
        return remoteInputArr;
    }

    public static Bundle j(Intent intent) {
        return a.c(intent);
    }

    public boolean c() {
        return this.f16098d;
    }

    public Set<String> d() {
        return this.f16101g;
    }

    public CharSequence[] e() {
        return this.f16097c;
    }

    public int f() {
        return this.f16099e;
    }

    public Bundle g() {
        return this.f16100f;
    }

    public CharSequence h() {
        return this.f16096b;
    }

    public String i() {
        return this.f16095a;
    }

    public boolean k() {
        return (c() || (e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
