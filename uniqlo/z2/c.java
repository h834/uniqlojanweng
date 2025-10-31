package z2;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.GlUtil;
import d2.y;

/* compiled from: PlaceholderSurface.java */
/* loaded from: classes.dex */
public final class c extends Surface {

    /* renamed from: d, reason: collision with root package name */
    public static int f37894d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f37895e;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f37896a;

    /* renamed from: b, reason: collision with root package name */
    public final a f37897b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f37898c;

    /* compiled from: PlaceholderSurface.java */
    /* loaded from: classes.dex */
    public static class a extends HandlerThread implements Handler.Callback {

        /* renamed from: a, reason: collision with root package name */
        public androidx.media3.common.util.a f37899a;

        /* renamed from: b, reason: collision with root package name */
        public Handler f37900b;

        /* renamed from: c, reason: collision with root package name */
        public Error f37901c;

        /* renamed from: d, reason: collision with root package name */
        public RuntimeException f37902d;

        /* renamed from: e, reason: collision with root package name */
        public c f37903e;

        public a() {
            super("ExoPlayer:PlaceholderSurface");
        }

        public final void a(int i10) {
            boolean z10;
            boolean z11;
            int[] iArr;
            boolean z12;
            int[] iArr2;
            EGLSurface eglCreatePbufferSurface;
            boolean z13;
            this.f37899a.getClass();
            androidx.media3.common.util.a aVar = this.f37899a;
            aVar.getClass();
            boolean z14 = false;
            EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
            if (eglGetDisplay != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            GlUtil.c("eglGetDisplay failed", z10);
            int[] iArr3 = new int[2];
            GlUtil.c("eglInitialize failed", EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1));
            aVar.f4248c = eglGetDisplay;
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr4 = new int[1];
            boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, androidx.media3.common.util.a.f4245i, 0, eGLConfigArr, 0, 1, iArr4, 0);
            if (eglChooseConfig && iArr4[0] > 0 && eGLConfigArr[0] != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            GlUtil.c(y.l("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr4[0]), eGLConfigArr[0]), z11);
            EGLConfig eGLConfig = eGLConfigArr[0];
            EGLDisplay eGLDisplay = aVar.f4248c;
            if (i10 == 0) {
                iArr = new int[]{12440, 2, 12344};
            } else {
                iArr = new int[]{12440, 2, 12992, 1, 12344};
            }
            EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
            if (eglCreateContext != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            GlUtil.c("eglCreateContext failed", z12);
            aVar.f4249d = eglCreateContext;
            EGLDisplay eGLDisplay2 = aVar.f4248c;
            if (i10 == 1) {
                eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
            } else {
                if (i10 == 2) {
                    iArr2 = new int[]{12375, 1, 12374, 1, 12992, 1, 12344};
                } else {
                    iArr2 = new int[]{12375, 1, 12374, 1, 12344};
                }
                eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay2, eGLConfig, iArr2, 0);
                if (eglCreatePbufferSurface != null) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                GlUtil.c("eglCreatePbufferSurface failed", z13);
            }
            GlUtil.c("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay2, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext));
            aVar.f4250e = eglCreatePbufferSurface;
            int[] iArr5 = aVar.f4247b;
            GLES20.glGenTextures(1, iArr5, 0);
            GlUtil.b();
            SurfaceTexture surfaceTexture = new SurfaceTexture(iArr5[0]);
            aVar.f4251f = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(aVar);
            SurfaceTexture surfaceTexture2 = this.f37899a.f4251f;
            surfaceTexture2.getClass();
            if (i10 != 0) {
                z14 = true;
            }
            this.f37903e = new c(this, surfaceTexture2, z14);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b() {
            this.f37899a.getClass();
            androidx.media3.common.util.a aVar = this.f37899a;
            aVar.f4246a.removeCallbacks(aVar);
            try {
                SurfaceTexture surfaceTexture = aVar.f4251f;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    GLES20.glDeleteTextures(1, aVar.f4247b, 0);
                }
            } finally {
                EGLDisplay eGLDisplay = aVar.f4248c;
                if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGLDisplay eGLDisplay2 = aVar.f4248c;
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                }
                EGLSurface eGLSurface2 = aVar.f4250e;
                if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(aVar.f4248c, aVar.f4250e);
                }
                EGLContext eGLContext = aVar.f4249d;
                if (eGLContext != null) {
                    EGL14.eglDestroyContext(aVar.f4248c, eGLContext);
                }
                if (y.f11361a >= 19) {
                    EGL14.eglReleaseThread();
                }
                EGLDisplay eGLDisplay3 = aVar.f4248c;
                if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGL14.eglTerminate(aVar.f4248c);
                }
                aVar.f4248c = null;
                aVar.f4249d = null;
                aVar.f4250e = null;
                aVar.f4251f = null;
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        b();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e10) {
                    d2.k.d("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f37902d = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    d2.k.d("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f37901c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    d2.k.d("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f37902d = e12;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    public c(a aVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f37897b = aVar;
        this.f37896a = z10;
    }

    public static int a(Context context) {
        boolean z10;
        String eglQueryString;
        String eglQueryString2;
        int i10 = y.f11361a;
        boolean z11 = false;
        if (i10 >= 24 && ((i10 >= 26 || (!"samsung".equals(y.f11363c) && !"XT1650".equals(y.f11364d))) && ((i10 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString2.contains("EGL_EXT_protected_content")))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return 0;
        }
        if (i10 >= 17 && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_KHR_surfaceless_context")) {
            z11 = true;
        }
        if (z11) {
            return 1;
        }
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c b(Context context, boolean z10) {
        boolean z11;
        a aVar;
        int i10;
        boolean z12;
        boolean z13 = false;
        if (z10) {
            synchronized (c.class) {
                if (!f37895e) {
                    f37894d = a(context);
                    f37895e = true;
                }
                if (f37894d != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            if (!z12) {
                z11 = false;
                ac.g.i(z11);
                aVar = new a();
                if (!z10) {
                    i10 = f37894d;
                } else {
                    i10 = 0;
                }
                aVar.start();
                Handler handler = new Handler(aVar.getLooper(), aVar);
                aVar.f37900b = handler;
                aVar.f37899a = new androidx.media3.common.util.a(handler);
                synchronized (aVar) {
                    aVar.f37900b.obtainMessage(1, i10, 0).sendToTarget();
                    while (aVar.f37903e == null && aVar.f37902d == null && aVar.f37901c == null) {
                        try {
                            aVar.wait();
                        } catch (InterruptedException unused) {
                            z13 = true;
                        }
                    }
                }
                if (z13) {
                    Thread.currentThread().interrupt();
                }
                RuntimeException runtimeException = aVar.f37902d;
                if (runtimeException == null) {
                    Error error = aVar.f37901c;
                    if (error == null) {
                        c cVar = aVar.f37903e;
                        cVar.getClass();
                        return cVar;
                    }
                    throw error;
                }
                throw runtimeException;
            }
        }
        z11 = true;
        ac.g.i(z11);
        aVar = new a();
        if (!z10) {
        }
        aVar.start();
        Handler handler2 = new Handler(aVar.getLooper(), aVar);
        aVar.f37900b = handler2;
        aVar.f37899a = new androidx.media3.common.util.a(handler2);
        synchronized (aVar) {
        }
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f37897b) {
            if (!this.f37898c) {
                a aVar = this.f37897b;
                aVar.f37900b.getClass();
                aVar.f37900b.sendEmptyMessage(2);
                this.f37898c = true;
            }
        }
    }
}
