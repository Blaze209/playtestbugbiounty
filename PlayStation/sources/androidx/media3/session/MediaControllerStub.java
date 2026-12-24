package androidx.media3.session;

import T8.AbstractC1093y;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import p037c1.C1777d;

/* JADX INFO: loaded from: classes.dex */
class MediaControllerStub extends IMediaController.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference<G1> f18531q;

    /* JADX INFO: Access modifiers changed from: private */
    interface a<T extends G1> {
        void a(T t10);
    }

    public MediaControllerStub(G1 g10) {
        this.f18531q = new WeakReference<>(g10);
    }

    private <T extends G1> void S4(final a<T> aVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final G1 g10 = this.f18531q.get();
            if (g10 == null) {
                return;
            }
            p037c1.S.l1(g10.m3().f19864e, new Runnable() { // from class: androidx.media3.session.y2
                @Override // java.lang.Runnable
                public final void run() {
                    MediaControllerStub.U4(g10, aVar);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private int T4() {
        b7 b7VarJ3;
        G1 g10 = this.f18531q.get();
        if (g10 == null || (b7VarJ3 = g10.j3()) == null) {
            return -1;
        }
        return b7VarJ3.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U4(G1 g10, a aVar) {
        if (g10.w3()) {
            return;
        }
        aVar.a(g10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a5(G1 g10) {
        C1658x c1658xM3 = g10.m3();
        C1658x c1658xM4 = g10.m3();
        Objects.requireNonNull(c1658xM4);
        c1658xM3.n1(new RunnableC1660x1(c1658xM4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ C1483b h5(int i10, Bundle bundle) {
        return C1483b.c(bundle, i10);
    }

    private <T> void j5(int i10, T t10) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            G1 g10 = this.f18531q.get();
            if (g10 == null) {
                return;
            }
            g10.c6(i10, t10);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void A(int i10) {
        S4(new a() { // from class: androidx.media3.session.z2
            @Override // androidx.media3.session.MediaControllerStub.a
            public final void a(G1 g10) {
                g10.P5();
            }
        });
    }

    @Override // androidx.media3.session.IMediaController
    public void A4(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            j5(i10, a7.a(bundle));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for SessionResult", e10);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void K2(int i10, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            final X6 x6E = X6.e(bundle);
            try {
                final Z0.N.b bVarE = Z0.N.b.e(bundle2);
                S4(new a() { // from class: androidx.media3.session.A2
                    @Override // androidx.media3.session.MediaControllerStub.a
                    public final void a(G1 g10) {
                        g10.J5(x6E, bVarE);
                    }
                });
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for Commands", e10);
            }
        } catch (RuntimeException e11) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for SessionCommands", e11);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void O1(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            final Z0.N.b bVarE = Z0.N.b.e(bundle);
            S4(new a() { // from class: androidx.media3.session.w2
                @Override // androidx.media3.session.MediaControllerStub.a
                public final void a(G1 g10) {
                    g10.I5(bVarE);
                }
            });
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for Commands", e10);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void Q3(int i10, final Bundle bundle) {
        if (bundle == null) {
            p037c1.r.i("MediaControllerStub", "Ignoring null Bundle for extras");
        } else {
            S4(new a() { // from class: androidx.media3.session.F2
                @Override // androidx.media3.session.MediaControllerStub.a
                public final void a(G1 g10) {
                    g10.N5(bundle);
                }
            });
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void R1(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            final Z6 z6B = Z6.b(bundle);
            S4(new a() { // from class: androidx.media3.session.H2
                @Override // androidx.media3.session.MediaControllerStub.a
                public final void a(G1 g10) {
                    g10.G5(z6B);
                }
            });
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for SessionPositionInfo", e10);
        }
    }

    public void R4() {
        this.f18531q.clear();
    }

    @Override // androidx.media3.session.IMediaController
    public void V1(final int i10, Bundle bundle, final Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            p037c1.r.i("MediaControllerStub", "Ignoring custom command with null args.");
            return;
        }
        try {
            final W6 w6A = W6.a(bundle);
            S4(new a() { // from class: androidx.media3.session.E2
                @Override // androidx.media3.session.MediaControllerStub.a
                public final void a(G1 g10) {
                    g10.L5(i10, w6A, bundle2);
                }
            });
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for SessionCommand", e10);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void d2(int i10, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            int iT4 = T4();
            if (iT4 == -1) {
                return;
            }
            final PlayerInfo playerInfoB = PlayerInfo.B(bundle, iT4);
            try {
                final PlayerInfo.c cVarA = PlayerInfo.c.a(bundle2);
                S4(new a() { // from class: androidx.media3.session.x2
                    @Override // androidx.media3.session.MediaControllerStub.a
                    public final void a(G1 g10) {
                        g10.O5(playerInfoB, cVarA);
                    }
                });
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for BundlingExclusions", e10);
            }
        } catch (RuntimeException e11) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for PlayerInfo", e11);
        }
    }

    @Override // androidx.media3.session.IMediaController
    @Deprecated
    public void d4(int i10, Bundle bundle, boolean z10) {
        d2(i10, bundle, new PlayerInfo.c(z10, true).b());
    }

    @Override // androidx.media3.session.IMediaController
    public void g4(int i10, final String str, final int i11, Bundle bundle) {
        final J2 j2A;
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaControllerStub", "onChildrenChanged(): Ignoring empty parentId");
            return;
        }
        if (i11 < 0) {
            p037c1.r.i("MediaControllerStub", "onChildrenChanged(): Ignoring negative itemCount: " + i11);
            return;
        }
        if (bundle == null) {
            j2A = null;
        } else {
            try {
                j2A = J2.a(bundle);
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        S4(new a() { // from class: androidx.media3.session.C2
            @Override // androidx.media3.session.MediaControllerStub.a
            public final void a(G1 g10) {
                ((C1634u) g10).m6(str, i11, j2A);
            }
        });
    }

    @Override // androidx.media3.session.IMediaController
    public void q0(final int i10, List<Bundle> list) {
        if (list == null) {
            return;
        }
        try {
            final int iT4 = T4();
            if (iT4 == -1) {
                return;
            }
            final AbstractC1093y abstractC1093yD = C1777d.d(new S8.f() { // from class: androidx.media3.session.t2
                @Override // S8.f
                public final Object apply(Object obj) {
                    return MediaControllerStub.h5(iT4, (Bundle) obj);
                }
            }, list);
            S4(new a() { // from class: androidx.media3.session.u2
                @Override // androidx.media3.session.MediaControllerStub.a
                public final void a(G1 g10) {
                    g10.Q5(i10, abstractC1093yD);
                }
            });
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e10);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void r2(final int i10, final PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            p037c1.r.i("MediaControllerStub", "Ignoring null session activity intent");
        } else {
            S4(new a() { // from class: androidx.media3.session.D2
                @Override // androidx.media3.session.MediaControllerStub.a
                public final void a(G1 g10) {
                    g10.R5(i10, pendingIntent);
                }
            });
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void s1(final int i10, Bundle bundle) {
        try {
            final Y6 y6A = Y6.a(bundle);
            S4(new a() { // from class: androidx.media3.session.s2
                @Override // androidx.media3.session.MediaControllerStub.a
                public final void a(G1 g10) {
                    g10.M5(i10, y6A);
                }
            });
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for SessionError", e10);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void t1(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            final ConnectionState connectionStateB = ConnectionState.b(bundle);
            S4(new a() { // from class: androidx.media3.session.G2
                @Override // androidx.media3.session.MediaControllerStub.a
                public final void a(G1 g10) {
                    g10.K5(connectionStateB);
                }
            });
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaControllerStub", "Malformed Bundle for ConnectionResult. Disconnected from the session.", e10);
            v(i10);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void u2(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            j5(i10, C1603q.b(bundle));
        } catch (RuntimeException e10) {
            p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for LibraryResult", e10);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void v(int i10) {
        S4(new a() { // from class: androidx.media3.session.B2
            @Override // androidx.media3.session.MediaControllerStub.a
            public final void a(G1 g10) {
                MediaControllerStub.a5(g10);
            }
        });
    }

    @Override // androidx.media3.session.IMediaController
    public void x2(int i10, final String str, final int i11, Bundle bundle) {
        final J2 j2A;
        if (TextUtils.isEmpty(str)) {
            p037c1.r.i("MediaControllerStub", "onSearchResultChanged(): Ignoring empty query");
            return;
        }
        if (i11 < 0) {
            p037c1.r.i("MediaControllerStub", "onSearchResultChanged(): Ignoring negative itemCount: " + i11);
            return;
        }
        if (bundle == null) {
            j2A = null;
        } else {
            try {
                j2A = J2.a(bundle);
            } catch (RuntimeException e10) {
                p037c1.r.j("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        S4(new a() { // from class: androidx.media3.session.v2
            @Override // androidx.media3.session.MediaControllerStub.a
            public final void a(G1 g10) {
                ((C1634u) g10).n6(str, i11, j2A);
            }
        });
    }
}
