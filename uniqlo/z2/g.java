package z2;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import android.view.Surface;
import android.view.WindowManager;
import d2.y;
import z2.a;

/* compiled from: VideoFrameReleaseHelper.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final z2.a f37918a = new z2.a();

    /* renamed from: b, reason: collision with root package name */
    public final b f37919b;

    /* renamed from: c, reason: collision with root package name */
    public final e f37920c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f37921d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f37922e;

    /* renamed from: f, reason: collision with root package name */
    public float f37923f;

    /* renamed from: g, reason: collision with root package name */
    public float f37924g;
    public float h;

    /* renamed from: i, reason: collision with root package name */
    public float f37925i;

    /* renamed from: j, reason: collision with root package name */
    public int f37926j;

    /* renamed from: k, reason: collision with root package name */
    public long f37927k;

    /* renamed from: l, reason: collision with root package name */
    public long f37928l;

    /* renamed from: m, reason: collision with root package name */
    public long f37929m;

    /* renamed from: n, reason: collision with root package name */
    public long f37930n;

    /* renamed from: o, reason: collision with root package name */
    public long f37931o;

    /* renamed from: p, reason: collision with root package name */
    public long f37932p;

    /* renamed from: q, reason: collision with root package name */
    public long f37933q;

    /* compiled from: VideoFrameReleaseHelper.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static void a(Surface surface, float f10) {
            int i10;
            if (f10 == 0.0f) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            try {
                surface.setFrameRate(f10, i10);
            } catch (IllegalStateException e10) {
                d2.k.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* loaded from: classes.dex */
    public interface b {

        /* compiled from: VideoFrameReleaseHelper.java */
        /* loaded from: classes.dex */
        public interface a {
        }

        void a(a1.g gVar);

        void b();
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* loaded from: classes.dex */
    public static final class e implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: e, reason: collision with root package name */
        public static final e f37937e = new e();

        /* renamed from: a, reason: collision with root package name */
        public volatile long f37938a = -9223372036854775807L;

        /* renamed from: b, reason: collision with root package name */
        public final Handler f37939b;

        /* renamed from: c, reason: collision with root package name */
        public Choreographer f37940c;

        /* renamed from: d, reason: collision with root package name */
        public int f37941d;

        public e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            int i10 = y.f11361a;
            Handler handler = new Handler(looper, this);
            this.f37939b = handler;
            handler.sendEmptyMessage(0);
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            this.f37938a = j10;
            Choreographer choreographer = this.f37940c;
            choreographer.getClass();
            choreographer.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return false;
                    }
                    Choreographer choreographer = this.f37940c;
                    if (choreographer != null) {
                        int i11 = this.f37941d - 1;
                        this.f37941d = i11;
                        if (i11 == 0) {
                            choreographer.removeFrameCallback(this);
                            this.f37938a = -9223372036854775807L;
                        }
                    }
                    return true;
                }
                Choreographer choreographer2 = this.f37940c;
                if (choreographer2 != null) {
                    int i12 = this.f37941d + 1;
                    this.f37941d = i12;
                    if (i12 == 1) {
                        choreographer2.postFrameCallback(this);
                    }
                }
                return true;
            }
            try {
                this.f37940c = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                d2.k.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g(Context context) {
        b bVar;
        DisplayManager displayManager;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (y.f11361a >= 17 && (displayManager = (DisplayManager) applicationContext.getSystemService("display")) != null) {
                bVar = new d(displayManager);
            } else {
                bVar = null;
            }
            if (bVar == null) {
                WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
                if (windowManager != null) {
                    bVar = new c(windowManager);
                }
            }
            this.f37919b = bVar;
            this.f37920c = bVar != null ? e.f37937e : null;
            this.f37927k = -9223372036854775807L;
            this.f37928l = -9223372036854775807L;
            this.f37923f = -1.0f;
            this.f37925i = 1.0f;
            this.f37926j = 0;
        }
        bVar = null;
        this.f37919b = bVar;
        this.f37920c = bVar != null ? e.f37937e : null;
        this.f37927k = -9223372036854775807L;
        this.f37928l = -9223372036854775807L;
        this.f37923f = -1.0f;
        this.f37925i = 1.0f;
        this.f37926j = 0;
    }

    public final void a() {
        Surface surface;
        if (y.f11361a >= 30 && (surface = this.f37922e) != null && this.f37926j != Integer.MIN_VALUE && this.h != 0.0f) {
            this.h = 0.0f;
            a.a(surface, 0.0f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (java.lang.Math.abs(r2 - r9.f37924g) < r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0084, code lost:
    
        if (r0.f37860e >= 30) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        float f10;
        boolean z10;
        float f11;
        long j10;
        if (y.f11361a >= 30 && this.f37922e != null) {
            z2.a aVar = this.f37918a;
            if (aVar.a()) {
                if (aVar.a()) {
                    a.C0542a c0542a = aVar.f37856a;
                    long j11 = c0542a.f37865e;
                    long j12 = 0;
                    if (j11 != 0) {
                        j12 = c0542a.f37866f / j11;
                    }
                    f10 = (float) (1.0E9d / j12);
                } else {
                    f10 = -1.0f;
                }
            } else {
                f10 = this.f37923f;
            }
            float f12 = this.f37924g;
            if (f10 == f12) {
                return;
            }
            boolean z11 = true;
            if (f10 != -1.0f && f12 != -1.0f) {
                if (aVar.a()) {
                    if (aVar.a()) {
                        j10 = aVar.f37856a.f37866f;
                    } else {
                        j10 = -9223372036854775807L;
                    }
                    if (j10 >= 5000000000L) {
                        z10 = true;
                        if (!z10) {
                            f11 = 0.02f;
                        } else {
                            f11 = 1.0f;
                        }
                    }
                }
                z10 = false;
                if (!z10) {
                }
            } else {
                if (f10 == -1.0f) {
                }
                if (z11) {
                    this.f37924g = f10;
                    c(false);
                }
            }
        }
    }

    public final void c(boolean z10) {
        Surface surface;
        float f10;
        if (y.f11361a >= 30 && (surface = this.f37922e) != null && this.f37926j != Integer.MIN_VALUE) {
            if (this.f37921d) {
                float f11 = this.f37924g;
                if (f11 != -1.0f) {
                    f10 = f11 * this.f37925i;
                    if (z10 && this.h == f10) {
                        return;
                    }
                    this.h = f10;
                    a.a(surface, f10);
                }
            }
            f10 = 0.0f;
            if (z10) {
            }
            this.h = f10;
            a.a(surface, f10);
        }
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* loaded from: classes.dex */
    public static final class c implements b {

        /* renamed from: a, reason: collision with root package name */
        public final WindowManager f37934a;

        public c(WindowManager windowManager) {
            this.f37934a = windowManager;
        }

        @Override // z2.g.b
        public final void a(a1.g gVar) {
            gVar.f(this.f37934a.getDefaultDisplay());
        }

        @Override // z2.g.b
        public final void b() {
        }
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* loaded from: classes.dex */
    public static final class d implements b, DisplayManager.DisplayListener {

        /* renamed from: a, reason: collision with root package name */
        public final DisplayManager f37935a;

        /* renamed from: b, reason: collision with root package name */
        public b.a f37936b;

        public d(DisplayManager displayManager) {
            this.f37935a = displayManager;
        }

        @Override // z2.g.b
        public final void a(a1.g gVar) {
            this.f37936b = gVar;
            Handler k10 = y.k(null);
            DisplayManager displayManager = this.f37935a;
            displayManager.registerDisplayListener(this, k10);
            gVar.f(displayManager.getDisplay(0));
        }

        @Override // z2.g.b
        public final void b() {
            this.f37935a.unregisterDisplayListener(this);
            this.f37936b = null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i10) {
            b.a aVar = this.f37936b;
            if (aVar != null && i10 == 0) {
                ((a1.g) aVar).f(this.f37935a.getDisplay(0));
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i10) {
        }
    }
}
