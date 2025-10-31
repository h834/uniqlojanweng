package vq;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import wq.o;

/* compiled from: HandlerScheduler.java */
/* loaded from: classes2.dex */
public final class c extends o {

    /* renamed from: c, reason: collision with root package name */
    public final Handler f33633c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f33634d = true;

    /* compiled from: HandlerScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a extends o.c {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f33635a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f33636b;

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f33637c;

        public a(Handler handler, boolean z10) {
            this.f33635a = handler;
            this.f33636b = z10;
        }

        @Override // wq.o.c
        public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (runnable != null) {
                if (timeUnit != null) {
                    if (this.f33637c) {
                        return zq.c.INSTANCE;
                    }
                    Handler handler = this.f33635a;
                    b bVar = new b(handler, runnable);
                    Message obtain = Message.obtain(handler, bVar);
                    obtain.obj = this;
                    if (this.f33636b) {
                        obtain.setAsynchronous(true);
                    }
                    this.f33635a.sendMessageDelayed(obtain, timeUnit.toMillis(j10));
                    if (this.f33637c) {
                        this.f33635a.removeCallbacks(bVar);
                        return zq.c.INSTANCE;
                    }
                    return bVar;
                }
                throw new NullPointerException("unit == null");
            }
            throw new NullPointerException("run == null");
        }

        @Override // xq.b
        public final void dispose() {
            this.f33637c = true;
            this.f33635a.removeCallbacksAndMessages(this);
        }
    }

    /* compiled from: HandlerScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b implements Runnable, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f33638a;

        /* renamed from: b, reason: collision with root package name */
        public final Runnable f33639b;

        public b(Handler handler, Runnable runnable) {
            this.f33638a = handler;
            this.f33639b = runnable;
        }

        @Override // xq.b
        public final void dispose() {
            this.f33638a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f33639b.run();
            } catch (Throwable th2) {
                rr.a.a(th2);
            }
        }
    }

    public c(Handler handler) {
        this.f33633c = handler;
    }

    @Override // wq.o
    public final o.c a() {
        return new a(this.f33633c, this.f33634d);
    }

    @Override // wq.o
    public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        if (runnable != null) {
            if (timeUnit != null) {
                Handler handler = this.f33633c;
                b bVar = new b(handler, runnable);
                Message obtain = Message.obtain(handler, bVar);
                if (this.f33634d) {
                    obtain.setAsynchronous(true);
                }
                handler.sendMessageDelayed(obtain, timeUnit.toMillis(j10));
                return bVar;
            }
            throw new NullPointerException("unit == null");
        }
        throw new NullPointerException("run == null");
    }
}
