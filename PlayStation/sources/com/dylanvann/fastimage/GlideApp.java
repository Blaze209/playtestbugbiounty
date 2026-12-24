package com.dylanvann.fastimage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.i;
import androidx.fragment.app.j;
import com.bumptech.glide.d;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class GlideApp {
    private GlideApp() {
    }

    @SuppressLint({"VisibleForTests"})
    public static void enableHardwareBitmaps() {
        com.bumptech.glide.c.d();
    }

    public static com.bumptech.glide.c get(Context context) {
        return com.bumptech.glide.c.e(context);
    }

    public static File getPhotoCacheDir(Context context) {
        return com.bumptech.glide.c.l(context);
    }

    @SuppressLint({"VisibleForTests"})
    @Deprecated
    public static void init(com.bumptech.glide.c cVar) {
        com.bumptech.glide.c.r(cVar);
    }

    @SuppressLint({"VisibleForTests"})
    public static void tearDown() {
        com.bumptech.glide.c.w();
    }

    public static GlideRequests with(Context context) {
        return (GlideRequests) com.bumptech.glide.c.C(context);
    }

    public static File getPhotoCacheDir(Context context, String str) {
        return com.bumptech.glide.c.m(context, str);
    }

    @SuppressLint({"VisibleForTests"})
    public static void init(Context context, d dVar) {
        com.bumptech.glide.c.q(context, dVar);
    }

    public static GlideRequests with(Activity activity) {
        return (GlideRequests) com.bumptech.glide.c.A(activity);
    }

    public static GlideRequests with(j jVar) {
        return (GlideRequests) com.bumptech.glide.c.F(jVar);
    }

    public static GlideRequests with(i iVar) {
        return (GlideRequests) com.bumptech.glide.c.E(iVar);
    }

    @Deprecated
    public static GlideRequests with(Fragment fragment) {
        return (GlideRequests) com.bumptech.glide.c.B(fragment);
    }

    public static GlideRequests with(View view) {
        return (GlideRequests) com.bumptech.glide.c.D(view);
    }
}
