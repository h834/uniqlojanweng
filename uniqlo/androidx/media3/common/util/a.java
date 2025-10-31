package androidx.media3.common.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* compiled from: EGLSurfaceTexture.java */
/* loaded from: classes.dex */
public final class a implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f4245i = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: a, reason: collision with root package name */
    public final Handler f4246a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f4247b = new int[1];

    /* renamed from: c, reason: collision with root package name */
    public EGLDisplay f4248c;

    /* renamed from: d, reason: collision with root package name */
    public EGLContext f4249d;

    /* renamed from: e, reason: collision with root package name */
    public EGLSurface f4250e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f4251f;

    public a(Handler handler) {
        this.f4246a = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f4246a.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f4251f;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
