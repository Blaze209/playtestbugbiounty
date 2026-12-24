package p146j1;

import A1.h;
import A1.i;
import E1.B;
import E1.k;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.u0;
import java.util.ArrayList;
import p037c1.r;
import p176l1.InterfaceC2949x;
import p176l1.InterfaceC2950y;
import p176l1.M;
import p176l1.V;
import p266r1.c;
import p266r1.f;
import p281s1.C3195i;
import p281s1.j;
import p281s1.w;
import p296t1.b;

/* JADX INFO: compiled from: DefaultRenderersFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f37494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3195i f37495b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37498e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f37500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f37501h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37496c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f37497d = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w f37499f = w.f46087a;

    public d(Context context) {
        this.f37494a = context;
        this.f37495b = new C3195i(context);
    }

    @Override // p146j1.v
    public u0[] a(Handler handler, B b10, InterfaceC2949x interfaceC2949x, h hVar, b bVar) {
        ArrayList<u0> arrayList = new ArrayList<>();
        i(this.f37494a, this.f37496c, this.f37499f, this.f37498e, handler, b10, this.f37497d, arrayList);
        InterfaceC2950y interfaceC2950yC = c(this.f37494a, this.f37500g, this.f37501h);
        if (interfaceC2950yC != null) {
            b(this.f37494a, this.f37496c, this.f37499f, this.f37498e, interfaceC2950yC, handler, interfaceC2949x, arrayList);
        }
        h(this.f37494a, hVar, handler.getLooper(), this.f37496c, arrayList);
        f(this.f37494a, bVar, handler.getLooper(), this.f37496c, arrayList);
        d(this.f37494a, this.f37496c, arrayList);
        e(arrayList);
        g(this.f37494a, handler, this.f37496c, arrayList);
        return (u0[]) arrayList.toArray(new u0[0]);
    }

    protected void b(Context context, int i10, w wVar, boolean z10, InterfaceC2950y interfaceC2950y, Handler handler, InterfaceC2949x interfaceC2949x, ArrayList<u0> arrayList) {
        int i11;
        InterfaceC2950y interfaceC2950y2;
        Handler handler2;
        String str;
        int i12;
        int i13;
        arrayList.add(new V(context, k(), wVar, z10, handler, interfaceC2949x, interfaceC2950y));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    arrayList.add(size, (u0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class).newInstance(context));
                    r.g("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i11;
                    i11 = size;
                }
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating MIDI extension", e10);
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            try {
                interfaceC2950y2 = interfaceC2950y;
                handler2 = handler;
                str = "DefaultRenderersFactory";
                try {
                    i12 = i11 + 1;
                    try {
                        arrayList.add(i11, (u0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC2949x.class, InterfaceC2950y.class).newInstance(handler2, interfaceC2949x, interfaceC2950y2));
                        r.g(str, "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i11 = i12;
                        i12 = i11;
                    }
                } catch (ClassNotFoundException unused4) {
                }
            } catch (ClassNotFoundException unused5) {
                interfaceC2950y2 = interfaceC2950y;
                handler2 = handler;
                str = "DefaultRenderersFactory";
            }
            try {
                try {
                    i13 = i12 + 1;
                    try {
                        arrayList.add(i12, (u0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC2949x.class, InterfaceC2950y.class).newInstance(handler2, interfaceC2949x, interfaceC2950y2));
                        r.g(str, "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused6) {
                        i12 = i13;
                        i13 = i12;
                    }
                } catch (ClassNotFoundException unused7) {
                }
                try {
                    arrayList.add(i13, (u0) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC2949x.class, InterfaceC2950y.class).newInstance(handler2, interfaceC2949x, interfaceC2950y2));
                    r.g(str, "Loaded FfmpegAudioRenderer.");
                } catch (ClassNotFoundException unused8) {
                } catch (Exception e11) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e11);
                }
            } catch (Exception e12) {
                throw new RuntimeException("Error instantiating FLAC extension", e12);
            }
        } catch (Exception e13) {
            throw new RuntimeException("Error instantiating Opus extension", e13);
        }
    }

    protected InterfaceC2950y c(Context context, boolean z10, boolean z11) {
        return new M.f(context).k(z10).j(z11).i();
    }

    protected void d(Context context, int i10, ArrayList<u0> arrayList) {
        arrayList.add(new F1.b());
    }

    protected void e(ArrayList<u0> arrayList) {
        arrayList.add(new f(c.a.f45564a, null));
    }

    protected void f(Context context, b bVar, Looper looper, int i10, ArrayList<u0> arrayList) {
        arrayList.add(new p296t1.c(bVar, looper));
    }

    protected void h(Context context, h hVar, Looper looper, int i10, ArrayList<u0> arrayList) {
        arrayList.add(new i(hVar, looper));
    }

    protected void i(Context context, int i10, w wVar, boolean z10, Handler handler, B b10, long j10, ArrayList<u0> arrayList) {
        Handler handler2;
        Class cls;
        String str;
        int i11;
        int i12;
        arrayList.add(new k(context, k(), wVar, j10, z10, handler, b10, 50));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                handler2 = handler;
                cls = Handler.class;
                try {
                    i11 = size + 1;
                    try {
                        arrayList.add(size, (u0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, B.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, b10, 50));
                        str = "DefaultRenderersFactory";
                        try {
                            r.g(str, "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i11;
                            i11 = size;
                        }
                    } catch (ClassNotFoundException unused2) {
                        str = "DefaultRenderersFactory";
                    }
                } catch (ClassNotFoundException unused3) {
                    str = "DefaultRenderersFactory";
                    i11 = size;
                    try {
                        i12 = i11 + 1;
                        try {
                            arrayList.add(i11, (u0) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, cls, B.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, b10, 50));
                            r.g(str, "Loaded Libgav1VideoRenderer.");
                        } catch (ClassNotFoundException unused4) {
                            i11 = i12;
                            i12 = i11;
                        }
                    } catch (ClassNotFoundException unused5) {
                    }
                    arrayList.add(i12, (u0) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(Long.TYPE, cls, B.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, b10, 50));
                    r.g(str, "Loaded FfmpegVideoRenderer.");
                }
            } catch (ClassNotFoundException unused6) {
                handler2 = handler;
                cls = Handler.class;
            }
            try {
                i12 = i11 + 1;
                arrayList.add(i11, (u0) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, cls, B.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, b10, 50));
                r.g(str, "Loaded Libgav1VideoRenderer.");
                try {
                    arrayList.add(i12, (u0) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(Long.TYPE, cls, B.class, Integer.TYPE).newInstance(Long.valueOf(j10), handler2, b10, 50));
                    r.g(str, "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused7) {
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e10);
                }
            } catch (Exception e11) {
                throw new RuntimeException("Error instantiating AV1 extension", e11);
            }
        } catch (Exception e12) {
            throw new RuntimeException("Error instantiating VP9 extension", e12);
        }
    }

    public final d j() {
        this.f37495b.b();
        return this;
    }

    protected j.b k() {
        return this.f37495b;
    }

    public final d l(boolean z10) {
        this.f37498e = z10;
        return this;
    }

    public final d m(int i10) {
        this.f37496c = i10;
        return this;
    }

    protected void g(Context context, Handler handler, int i10, ArrayList<u0> arrayList) {
    }
}
