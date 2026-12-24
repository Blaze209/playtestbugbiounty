package p389z4;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import java.net.URL;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p359x4.b;
import p374y4.d;

/* JADX INFO: compiled from: BackgroundReporter.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f50623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f50624d;

    public a(Context context, String str, String str2, String str3) {
        this.f50624d = context;
        this.f50621a = str;
        this.f50622b = str2;
        this.f50623c = str3;
    }

    private static String b(X509Certificate x509Certificate) {
        try {
            return ("-----BEGIN CERTIFICATE-----\n" + Base64.encodeToString(x509Certificate.getEncoded(), 0)) + "-----END CERTIFICATE-----\n";
        } catch (CertificateEncodingException unused) {
            throw new IllegalStateException("Should never happen - certificate was previously parsed by the system");
        }
    }

    protected void a(c cVar) {
        Intent intent = new Intent("com.datatheorem.android.trustkit.reporting.BackgroundReporter:REPORT_VALIDATION_EVENT");
        intent.putExtra("Report", cVar);
        X0.a.b(this.f50624d).d(intent);
    }

    public void c(String str, Integer num, List<X509Certificate> list, List<X509Certificate> list2, b bVar, d dVar) {
        A4.a.a("Generating pin failure report for " + str);
        ArrayList arrayList = new ArrayList();
        Iterator<X509Certificate> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<X509Certificate> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b(it2.next()));
        }
        c cVar = new c(this.f50621a, this.f50622b, this.f50623c, str, num.intValue(), bVar.a(), bVar.e(), bVar.d(), arrayList2, arrayList, new Date(System.currentTimeMillis()), bVar.b(), dVar);
        if (!d.a(cVar)) {
            d(cVar, bVar.c());
            a(cVar);
            return;
        }
        A4.a.a("Report for " + str + " was not sent due to rate-limiting");
    }

    protected void d(c cVar, Set<URL> set) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar);
        arrayList.addAll(set);
        new b().execute(arrayList.toArray());
    }
}
