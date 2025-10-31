package vi;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: CameraThread.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static f f33486e;

    /* renamed from: a, reason: collision with root package name */
    public Handler f33487a;

    /* renamed from: b, reason: collision with root package name */
    public HandlerThread f33488b;

    /* renamed from: c, reason: collision with root package name */
    public int f33489c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Object f33490d = new Object();

    public final void a() {
        synchronized (this.f33490d) {
            if (this.f33487a == null) {
                if (this.f33489c > 0) {
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.f33488b = handlerThread;
                    handlerThread.start();
                    this.f33487a = new Handler(this.f33488b.getLooper());
                } else {
                    throw new IllegalStateException("CameraThread is not open");
                }
            }
        }
    }

    public final void b(Runnable runnable) {
        synchronized (this.f33490d) {
            a();
            this.f33487a.post(runnable);
        }
    }
}
