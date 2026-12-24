package p249q;

import A.f1;
import A.g1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GuaranteedConfigurationsUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class E1 {
    public static List<f1> a(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f());
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            arrayList.addAll(h());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(e());
        }
        if (z10) {
            arrayList.addAll(j());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(c());
        }
        if (i10 == 3) {
            arrayList.addAll(g());
        }
        return arrayList;
    }

    public static List<f1> b() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.PRIV;
        g1.a aVar = g1.a.MAXIMUM;
        f1Var.a(g1.a(bVar, aVar));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        g1.b bVar2 = g1.b.YUV;
        f1Var2.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        g1.a aVar2 = g1.a.PREVIEW;
        f1Var3.a(g1.a(bVar, aVar2));
        g1.b bVar3 = g1.b.JPEG;
        f1Var3.a(g1.a(bVar3, aVar));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        f1Var4.a(g1.a(bVar, aVar2));
        f1Var4.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        f1Var5.a(g1.a(bVar2, aVar2));
        f1Var5.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.a(bVar, aVar2));
        g1.a aVar3 = g1.a.RECORD;
        f1Var6.a(g1.a(bVar, aVar3));
        arrayList.add(f1Var6);
        f1 f1Var7 = new f1();
        f1Var7.a(g1.a(bVar, aVar2));
        f1Var7.a(g1.a(bVar, aVar3));
        f1Var7.a(g1.a(bVar2, aVar3));
        arrayList.add(f1Var7);
        f1 f1Var8 = new f1();
        f1Var8.a(g1.a(bVar, aVar2));
        f1Var8.a(g1.a(bVar, aVar3));
        f1Var8.a(g1.a(bVar3, aVar3));
        arrayList.add(f1Var8);
        return arrayList;
    }

    public static List<f1> c() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.PRIV;
        g1.a aVar = g1.a.PREVIEW;
        f1Var.a(g1.a(bVar, aVar));
        g1.a aVar2 = g1.a.MAXIMUM;
        f1Var.a(g1.a(bVar, aVar2));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        f1Var2.a(g1.a(bVar, aVar));
        g1.b bVar2 = g1.b.YUV;
        f1Var2.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        f1Var3.a(g1.a(bVar2, aVar));
        f1Var3.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var3);
        return arrayList;
    }

    public static List<f1> d() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.YUV;
        g1.a aVar = g1.a.s1440p;
        f1Var.a(g1.a(bVar, aVar));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        g1.b bVar2 = g1.b.PRIV;
        f1Var2.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        g1.b bVar3 = g1.b.JPEG;
        f1Var3.a(g1.a(bVar3, aVar));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        g1.a aVar2 = g1.a.s720p;
        f1Var4.a(g1.a(bVar, aVar2));
        f1Var4.a(g1.a(bVar3, aVar));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        f1Var5.a(g1.a(bVar2, aVar2));
        f1Var5.a(g1.a(bVar3, aVar));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.a(bVar, aVar2));
        f1Var6.a(g1.a(bVar, aVar));
        arrayList.add(f1Var6);
        f1 f1Var7 = new f1();
        f1Var7.a(g1.a(bVar, aVar2));
        f1Var7.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var7);
        f1 f1Var8 = new f1();
        f1Var8.a(g1.a(bVar2, aVar2));
        f1Var8.a(g1.a(bVar, aVar));
        arrayList.add(f1Var8);
        f1 f1Var9 = new f1();
        f1Var9.a(g1.a(bVar2, aVar2));
        f1Var9.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var9);
        return arrayList;
    }

    public static List<f1> e() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.PRIV;
        g1.a aVar = g1.a.PREVIEW;
        f1Var.a(g1.a(bVar, aVar));
        g1.a aVar2 = g1.a.MAXIMUM;
        f1Var.a(g1.a(bVar, aVar2));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        f1Var2.a(g1.a(bVar, aVar));
        g1.b bVar2 = g1.b.YUV;
        f1Var2.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        f1Var3.a(g1.a(bVar2, aVar));
        f1Var3.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        f1Var4.a(g1.a(bVar, aVar));
        f1Var4.a(g1.a(bVar, aVar));
        f1Var4.a(g1.a(g1.b.JPEG, aVar2));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        g1.a aVar3 = g1.a.VGA;
        f1Var5.a(g1.a(bVar2, aVar3));
        f1Var5.a(g1.a(bVar, aVar));
        f1Var5.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.a(bVar2, aVar3));
        f1Var6.a(g1.a(bVar2, aVar));
        f1Var6.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var6);
        return arrayList;
    }

    public static List<f1> f() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.PRIV;
        g1.a aVar = g1.a.MAXIMUM;
        f1Var.a(g1.a(bVar, aVar));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        g1.b bVar2 = g1.b.JPEG;
        f1Var2.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        g1.b bVar3 = g1.b.YUV;
        f1Var3.a(g1.a(bVar3, aVar));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        g1.a aVar2 = g1.a.PREVIEW;
        f1Var4.a(g1.a(bVar, aVar2));
        f1Var4.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        f1Var5.a(g1.a(bVar3, aVar2));
        f1Var5.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.a(bVar, aVar2));
        f1Var6.a(g1.a(bVar, aVar2));
        arrayList.add(f1Var6);
        f1 f1Var7 = new f1();
        f1Var7.a(g1.a(bVar, aVar2));
        f1Var7.a(g1.a(bVar3, aVar2));
        arrayList.add(f1Var7);
        f1 f1Var8 = new f1();
        f1Var8.a(g1.a(bVar, aVar2));
        f1Var8.a(g1.a(bVar3, aVar2));
        f1Var8.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var8);
        return arrayList;
    }

    public static List<f1> g() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.PRIV;
        g1.a aVar = g1.a.PREVIEW;
        f1Var.a(g1.a(bVar, aVar));
        g1.a aVar2 = g1.a.VGA;
        f1Var.a(g1.a(bVar, aVar2));
        g1.b bVar2 = g1.b.YUV;
        g1.a aVar3 = g1.a.MAXIMUM;
        f1Var.a(g1.a(bVar2, aVar3));
        g1.b bVar3 = g1.b.RAW;
        f1Var.a(g1.a(bVar3, aVar3));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        f1Var2.a(g1.a(bVar, aVar));
        f1Var2.a(g1.a(bVar, aVar2));
        f1Var2.a(g1.a(g1.b.JPEG, aVar3));
        f1Var2.a(g1.a(bVar3, aVar3));
        arrayList.add(f1Var2);
        return arrayList;
    }

    public static List<f1> h() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.PRIV;
        g1.a aVar = g1.a.PREVIEW;
        f1Var.a(g1.a(bVar, aVar));
        g1.a aVar2 = g1.a.RECORD;
        f1Var.a(g1.a(bVar, aVar2));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        f1Var2.a(g1.a(bVar, aVar));
        g1.b bVar2 = g1.b.YUV;
        f1Var2.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        f1Var3.a(g1.a(bVar2, aVar));
        f1Var3.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        f1Var4.a(g1.a(bVar, aVar));
        f1Var4.a(g1.a(bVar, aVar2));
        g1.b bVar3 = g1.b.JPEG;
        f1Var4.a(g1.a(bVar3, aVar2));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        f1Var5.a(g1.a(bVar, aVar));
        f1Var5.a(g1.a(bVar2, aVar2));
        f1Var5.a(g1.a(bVar3, aVar2));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.a(bVar2, aVar));
        f1Var6.a(g1.a(bVar2, aVar));
        f1Var6.a(g1.a(bVar3, g1.a.MAXIMUM));
        arrayList.add(f1Var6);
        return arrayList;
    }

    public static List<f1> i() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.PRIV;
        g1.a aVar = g1.a.s1440p;
        f1Var.a(g1.a(bVar, aVar));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        g1.b bVar2 = g1.b.YUV;
        f1Var2.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        f1Var3.a(g1.a(bVar, aVar));
        g1.b bVar3 = g1.b.JPEG;
        g1.a aVar2 = g1.a.MAXIMUM;
        f1Var3.a(g1.a(bVar3, aVar2));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        f1Var4.a(g1.a(bVar2, aVar));
        f1Var4.a(g1.a(bVar3, aVar2));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        f1Var5.a(g1.a(bVar, aVar));
        f1Var5.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.a(bVar2, aVar));
        f1Var6.a(g1.a(bVar2, aVar2));
        arrayList.add(f1Var6);
        f1 f1Var7 = new f1();
        g1.a aVar3 = g1.a.PREVIEW;
        f1Var7.a(g1.a(bVar, aVar3));
        f1Var7.a(g1.a(bVar, aVar));
        arrayList.add(f1Var7);
        f1 f1Var8 = new f1();
        f1Var8.a(g1.a(bVar2, aVar3));
        f1Var8.a(g1.a(bVar, aVar));
        arrayList.add(f1Var8);
        f1 f1Var9 = new f1();
        f1Var9.a(g1.a(bVar, aVar3));
        f1Var9.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var9);
        f1 f1Var10 = new f1();
        f1Var10.a(g1.a(bVar2, aVar3));
        f1Var10.a(g1.a(bVar2, aVar));
        arrayList.add(f1Var10);
        return arrayList;
    }

    public static List<f1> j() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.RAW;
        g1.a aVar = g1.a.MAXIMUM;
        f1Var.a(g1.a(bVar, aVar));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        g1.b bVar2 = g1.b.PRIV;
        g1.a aVar2 = g1.a.PREVIEW;
        f1Var2.a(g1.a(bVar2, aVar2));
        f1Var2.a(g1.a(bVar, aVar));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        g1.b bVar3 = g1.b.YUV;
        f1Var3.a(g1.a(bVar3, aVar2));
        f1Var3.a(g1.a(bVar, aVar));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        f1Var4.a(g1.a(bVar2, aVar2));
        f1Var4.a(g1.a(bVar2, aVar2));
        f1Var4.a(g1.a(bVar, aVar));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        f1Var5.a(g1.a(bVar2, aVar2));
        f1Var5.a(g1.a(bVar3, aVar2));
        f1Var5.a(g1.a(bVar, aVar));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.a(bVar3, aVar2));
        f1Var6.a(g1.a(bVar3, aVar2));
        f1Var6.a(g1.a(bVar, aVar));
        arrayList.add(f1Var6);
        f1 f1Var7 = new f1();
        f1Var7.a(g1.a(bVar2, aVar2));
        g1.b bVar4 = g1.b.JPEG;
        f1Var7.a(g1.a(bVar4, aVar));
        f1Var7.a(g1.a(bVar, aVar));
        arrayList.add(f1Var7);
        f1 f1Var8 = new f1();
        f1Var8.a(g1.a(bVar3, aVar2));
        f1Var8.a(g1.a(bVar4, aVar));
        f1Var8.a(g1.a(bVar, aVar));
        arrayList.add(f1Var8);
        return arrayList;
    }

    public static List<f1> k() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.PRIV;
        g1.a aVar = g1.a.s1440p;
        f1Var.a(g1.b(bVar, aVar, 4L));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        g1.b bVar2 = g1.b.YUV;
        f1Var2.a(g1.b(bVar2, aVar, 4L));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        g1.a aVar2 = g1.a.RECORD;
        f1Var3.a(g1.b(bVar, aVar2, 3L));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        f1Var4.a(g1.b(bVar2, aVar2, 3L));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        g1.b bVar3 = g1.b.JPEG;
        g1.a aVar3 = g1.a.MAXIMUM;
        f1Var5.a(g1.b(bVar3, aVar3, 2L));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.b(bVar2, aVar3, 2L));
        arrayList.add(f1Var6);
        f1 f1Var7 = new f1();
        g1.a aVar4 = g1.a.PREVIEW;
        f1Var7.a(g1.b(bVar, aVar4, 1L));
        f1Var7.a(g1.b(bVar3, aVar3, 2L));
        arrayList.add(f1Var7);
        f1 f1Var8 = new f1();
        f1Var8.a(g1.b(bVar, aVar4, 1L));
        f1Var8.a(g1.b(bVar2, aVar3, 2L));
        arrayList.add(f1Var8);
        f1 f1Var9 = new f1();
        f1Var9.a(g1.b(bVar, aVar4, 1L));
        f1Var9.a(g1.b(bVar, aVar2, 3L));
        arrayList.add(f1Var9);
        f1 f1Var10 = new f1();
        f1Var10.a(g1.b(bVar, aVar4, 1L));
        f1Var10.a(g1.b(bVar2, aVar2, 3L));
        arrayList.add(f1Var10);
        f1 f1Var11 = new f1();
        f1Var11.a(g1.b(bVar, aVar4, 1L));
        f1Var11.a(g1.b(bVar2, aVar4, 1L));
        arrayList.add(f1Var11);
        f1 f1Var12 = new f1();
        f1Var12.a(g1.b(bVar, aVar4, 1L));
        f1Var12.a(g1.b(bVar, aVar2, 3L));
        f1Var12.a(g1.b(bVar3, aVar2, 2L));
        arrayList.add(f1Var12);
        f1 f1Var13 = new f1();
        f1Var13.a(g1.b(bVar, aVar4, 1L));
        f1Var13.a(g1.b(bVar2, aVar2, 3L));
        f1Var13.a(g1.b(bVar3, aVar2, 2L));
        arrayList.add(f1Var13);
        f1 f1Var14 = new f1();
        f1Var14.a(g1.b(bVar, aVar4, 1L));
        f1Var14.a(g1.b(bVar2, aVar4, 1L));
        f1Var14.a(g1.b(bVar3, aVar3, 2L));
        arrayList.add(f1Var14);
        return arrayList;
    }

    public static List<f1> l() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.JPEG_R;
        g1.a aVar = g1.a.MAXIMUM;
        f1Var.a(g1.a(bVar, aVar));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        f1Var2.a(g1.a(g1.b.PRIV, g1.a.PREVIEW));
        f1Var2.a(g1.a(bVar, aVar));
        arrayList.add(f1Var2);
        return arrayList;
    }

    public static List<f1> m() {
        ArrayList arrayList = new ArrayList();
        f1 f1Var = new f1();
        g1.b bVar = g1.b.YUV;
        g1.a aVar = g1.a.ULTRA_MAXIMUM;
        f1Var.a(g1.a(bVar, aVar));
        g1.b bVar2 = g1.b.PRIV;
        g1.a aVar2 = g1.a.PREVIEW;
        f1Var.a(g1.a(bVar2, aVar2));
        g1.a aVar3 = g1.a.RECORD;
        f1Var.a(g1.a(bVar2, aVar3));
        arrayList.add(f1Var);
        f1 f1Var2 = new f1();
        g1.b bVar3 = g1.b.JPEG;
        f1Var2.a(g1.a(bVar3, aVar));
        f1Var2.a(g1.a(bVar2, aVar2));
        f1Var2.a(g1.a(bVar2, aVar3));
        arrayList.add(f1Var2);
        f1 f1Var3 = new f1();
        g1.b bVar4 = g1.b.RAW;
        f1Var3.a(g1.a(bVar4, aVar));
        f1Var3.a(g1.a(bVar2, aVar2));
        f1Var3.a(g1.a(bVar2, aVar3));
        arrayList.add(f1Var3);
        f1 f1Var4 = new f1();
        f1Var4.a(g1.a(bVar, aVar));
        f1Var4.a(g1.a(bVar2, aVar2));
        g1.a aVar4 = g1.a.MAXIMUM;
        f1Var4.a(g1.a(bVar3, aVar4));
        arrayList.add(f1Var4);
        f1 f1Var5 = new f1();
        f1Var5.a(g1.a(bVar3, aVar));
        f1Var5.a(g1.a(bVar2, aVar2));
        f1Var5.a(g1.a(bVar3, aVar4));
        arrayList.add(f1Var5);
        f1 f1Var6 = new f1();
        f1Var6.a(g1.a(bVar4, aVar));
        f1Var6.a(g1.a(bVar2, aVar2));
        f1Var6.a(g1.a(bVar3, aVar4));
        arrayList.add(f1Var6);
        f1 f1Var7 = new f1();
        f1Var7.a(g1.a(bVar, aVar));
        f1Var7.a(g1.a(bVar2, aVar2));
        f1Var7.a(g1.a(bVar, aVar4));
        arrayList.add(f1Var7);
        f1 f1Var8 = new f1();
        f1Var8.a(g1.a(bVar3, aVar));
        f1Var8.a(g1.a(bVar2, aVar2));
        f1Var8.a(g1.a(bVar, aVar4));
        arrayList.add(f1Var8);
        f1 f1Var9 = new f1();
        f1Var9.a(g1.a(bVar4, aVar));
        f1Var9.a(g1.a(bVar2, aVar2));
        f1Var9.a(g1.a(bVar, aVar4));
        arrayList.add(f1Var9);
        f1 f1Var10 = new f1();
        f1Var10.a(g1.a(bVar, aVar));
        f1Var10.a(g1.a(bVar2, aVar2));
        f1Var10.a(g1.a(bVar4, aVar4));
        arrayList.add(f1Var10);
        f1 f1Var11 = new f1();
        f1Var11.a(g1.a(bVar3, aVar));
        f1Var11.a(g1.a(bVar2, aVar2));
        f1Var11.a(g1.a(bVar4, aVar4));
        arrayList.add(f1Var11);
        f1 f1Var12 = new f1();
        f1Var12.a(g1.a(bVar4, aVar));
        f1Var12.a(g1.a(bVar2, aVar2));
        f1Var12.a(g1.a(bVar4, aVar4));
        arrayList.add(f1Var12);
        return arrayList;
    }
}
