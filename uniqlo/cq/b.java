package cq;

import android.os.Handler;
import android.os.Message;
import bq.p;
import gq.c;
import java.util.concurrent.TimeUnit;

/* compiled from: HandlerScheduler.java */
/* loaded from: classes2.dex */
public final class b extends p {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f11240a;

    /* compiled from: HandlerScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a extends p.b {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f11241a;

        /* renamed from: b, reason: collision with root package name */
        public volatile boolean f11242b;

        public a(Handler handler) {
            this.f11241a = handler;
        }

        @Override // bq.p.b
        public final dq.b a(Runnable runnable, TimeUnit timeUnit) {
            if (runnable != null) {
                if (timeUnit != null) {
                    if (this.f11242b) {
                        return c.INSTANCE;
                    }
                    Handler handler = this.f11241a;
                    RunnableC0151b runnableC0151b = new RunnableC0151b(handler, runnable);
                    Message obtain = Message.obtain(handler, runnableC0151b);
                    obtain.obj = this;
                    this.f11241a.sendMessageDelayed(obtain, timeUnit.toMillis(0L));
                    if (this.f11242b) {
                        this.f11241a.removeCallbacks(runnableC0151b);
                        return c.INSTANCE;
                    }
                    return runnableC0151b;
                }
                throw new NullPointerException("unit == null");
            }
            throw new NullPointerException("run == null");
        }

        @Override // dq.b
        public final void dispose() {
            this.f11242b = true;
            this.f11241a.removeCallbacksAndMessages(this);
        }
    }

    /* compiled from: HandlerScheduler.java */
    /* renamed from: cq.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class RunnableC0151b implements Runnable, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f11243a;

        /* renamed from: b, reason: collision with root package name */
        public final Runnable f11244b;

        public RunnableC0151b(Handler handler, Runnable runnable) {
            this.f11243a = handler;
            this.f11244b = runnable;
        }

        @Override // dq.b
        public final void dispose() {
            this.f11243a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f11244b.run();
            } catch (Throwable th2) {
                uq.a.b(th2);
            }
        }
    }

    public b(Handler handler) {
        this.f11240a = handler;
    }

    @Override // bq.p
    public final p.b a() {
        return new a(this.f11240a);
    }

    @Override // bq.p
    public final dq.b c(Runnable runnable, TimeUnit timeUnit) {
        if (runnable != null) {
            if (timeUnit != null) {
                Handler handler = this.f11240a;
                RunnableC0151b runnableC0151b = new RunnableC0151b(handler, runnable);
                handler.postDelayed(runnableC0151b, timeUnit.toMillis(0L));
                return runnableC0151b;
            }
            throw new NullPointerException("unit == null");
        }
        throw new NullPointerException("run == null");
    }
}
