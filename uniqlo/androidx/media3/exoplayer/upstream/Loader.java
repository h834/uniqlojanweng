package androidx.media3.exoplayer.upstream;

import ac.g;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.facebook.stetho.websocket.CloseCodes;
import d2.k;
import d2.x;
import d2.y;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mp.t;
import x2.h;

/* loaded from: classes.dex */
public final class Loader implements h {

    /* renamed from: d, reason: collision with root package name */
    public static final b f5202d = new b(0, -9223372036854775807L);

    /* renamed from: e, reason: collision with root package name */
    public static final b f5203e = new b(2, -9223372036854775807L);

    /* renamed from: f, reason: collision with root package name */
    public static final b f5204f = new b(3, -9223372036854775807L);

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f5205a;

    /* renamed from: b, reason: collision with root package name */
    public c<? extends d> f5206b;

    /* renamed from: c, reason: collision with root package name */
    public IOException f5207c;

    /* loaded from: classes.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th2) {
            super("Unexpected " + th2.getClass().getSimpleName() + ": " + th2.getMessage(), th2);
        }
    }

    /* loaded from: classes.dex */
    public interface a<T extends d> {
        b k(T t7, long j10, long j11, IOException iOException, int i10);

        void s(T t7, long j10, long j11);

        void v(T t7, long j10, long j11, boolean z10);
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f5208a;

        /* renamed from: b, reason: collision with root package name */
        public final long f5209b;

        public b(int i10, long j10) {
            this.f5208a = i10;
            this.f5209b = j10;
        }

        public final boolean a() {
            int i10 = this.f5208a;
            if (i10 == 0 || i10 == 1) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public final class c<T extends d> extends Handler implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final int f5210a;

        /* renamed from: b, reason: collision with root package name */
        public final T f5211b;

        /* renamed from: c, reason: collision with root package name */
        public final long f5212c;

        /* renamed from: d, reason: collision with root package name */
        public a<T> f5213d;

        /* renamed from: e, reason: collision with root package name */
        public IOException f5214e;

        /* renamed from: f, reason: collision with root package name */
        public int f5215f;

        /* renamed from: i, reason: collision with root package name */
        public Thread f5216i;

        /* renamed from: p, reason: collision with root package name */
        public boolean f5217p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f5218q;

        public c(Looper looper, T t7, a<T> aVar, int i10, long j10) {
            super(looper);
            this.f5211b = t7;
            this.f5213d = aVar;
            this.f5210a = i10;
            this.f5212c = j10;
        }

        public final void a(boolean z10) {
            this.f5218q = z10;
            this.f5214e = null;
            if (hasMessages(0)) {
                this.f5217p = true;
                removeMessages(0);
                if (!z10) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f5217p = true;
                    this.f5211b.b();
                    Thread thread = this.f5216i;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z10) {
                Loader.this.f5206b = null;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                a<T> aVar = this.f5213d;
                aVar.getClass();
                aVar.v(this.f5211b, elapsedRealtime, elapsedRealtime - this.f5212c, true);
                this.f5213d = null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(long j10) {
            boolean z10;
            Loader loader = Loader.this;
            if (loader.f5206b == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            g.i(z10);
            loader.f5206b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(0, j10);
                return;
            }
            this.f5214e = null;
            ExecutorService executorService = loader.f5205a;
            c<? extends d> cVar = loader.f5206b;
            cVar.getClass();
            executorService.execute(cVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (this.f5218q) {
                return;
            }
            int i10 = message.what;
            if (i10 == 0) {
                this.f5214e = null;
                Loader loader = Loader.this;
                ExecutorService executorService = loader.f5205a;
                c<? extends d> cVar = loader.f5206b;
                cVar.getClass();
                executorService.execute(cVar);
                return;
            }
            if (i10 != 3) {
                Loader.this.f5206b = null;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = elapsedRealtime - this.f5212c;
                a<T> aVar = this.f5213d;
                aVar.getClass();
                if (this.f5217p) {
                    aVar.v(this.f5211b, elapsedRealtime, j10, false);
                    return;
                }
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        IOException iOException = (IOException) message.obj;
                        this.f5214e = iOException;
                        int i12 = this.f5215f + 1;
                        this.f5215f = i12;
                        b k10 = aVar.k(this.f5211b, elapsedRealtime, j10, iOException, i12);
                        int i13 = k10.f5208a;
                        if (i13 == 3) {
                            Loader.this.f5207c = this.f5214e;
                            return;
                        } else {
                            if (i13 != 2) {
                                if (i13 == 1) {
                                    this.f5215f = 1;
                                }
                                long j11 = k10.f5209b;
                                if (j11 == -9223372036854775807L) {
                                    j11 = Math.min((this.f5215f - 1) * CloseCodes.NORMAL_CLOSURE, 5000);
                                }
                                b(j11);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                try {
                    aVar.s(this.f5211b, elapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    k.d("LoadTask", "Unexpected exception handling load completed", e10);
                    Loader.this.f5207c = new UnexpectedLoaderException(e10);
                    return;
                }
            }
            throw ((Error) message.obj);
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            try {
                synchronized (this) {
                    if (!this.f5217p) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.f5216i = Thread.currentThread();
                }
                if (z10) {
                    t.c("load:".concat(this.f5211b.getClass().getSimpleName()));
                    try {
                        this.f5211b.a();
                        t.o();
                    } catch (Throwable th2) {
                        t.o();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.f5216i = null;
                    Thread.interrupted();
                }
                if (!this.f5218q) {
                    sendEmptyMessage(1);
                }
            } catch (IOException e10) {
                if (!this.f5218q) {
                    obtainMessage(2, e10).sendToTarget();
                }
            } catch (OutOfMemoryError e11) {
                if (!this.f5218q) {
                    k.d("LoadTask", "OutOfMemory error loading stream", e11);
                    obtainMessage(2, new UnexpectedLoaderException(e11)).sendToTarget();
                }
            } catch (Error e12) {
                if (!this.f5218q) {
                    k.d("LoadTask", "Unexpected error loading stream", e12);
                    obtainMessage(3, e12).sendToTarget();
                }
                throw e12;
            } catch (Exception e13) {
                if (!this.f5218q) {
                    k.d("LoadTask", "Unexpected exception loading stream", e13);
                    obtainMessage(2, new UnexpectedLoaderException(e13)).sendToTarget();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    public interface e {
        void i();
    }

    /* loaded from: classes.dex */
    public static final class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final e f5220a;

        public f(e eVar) {
            this.f5220a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f5220a.i();
        }
    }

    public Loader(String str) {
        String concat = "ExoPlayer:Loader:".concat(str);
        int i10 = y.f11361a;
        this.f5205a = Executors.newSingleThreadExecutor(new x(concat));
    }

    public final void a() {
        c<? extends d> cVar = this.f5206b;
        g.j(cVar);
        cVar.a(false);
    }

    public final boolean b() {
        if (this.f5207c != null) {
            return true;
        }
        return false;
    }

    @Override // x2.h
    public final void c() {
        IOException iOException;
        IOException iOException2 = this.f5207c;
        if (iOException2 == null) {
            c<? extends d> cVar = this.f5206b;
            if (cVar != null && (iOException = cVar.f5214e) != null && cVar.f5215f > cVar.f5210a) {
                throw iOException;
            }
            return;
        }
        throw iOException2;
    }

    public final boolean d() {
        if (this.f5206b != null) {
            return true;
        }
        return false;
    }

    public final void e(e eVar) {
        c<? extends d> cVar = this.f5206b;
        if (cVar != null) {
            cVar.a(true);
        }
        ExecutorService executorService = this.f5205a;
        if (eVar != null) {
            executorService.execute(new f(eVar));
        }
        executorService.shutdown();
    }

    public final <T extends d> long f(T t7, a<T> aVar, int i10) {
        Looper myLooper = Looper.myLooper();
        g.j(myLooper);
        this.f5207c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new c(myLooper, t7, aVar, i10, elapsedRealtime).b(0L);
        return elapsedRealtime;
    }
}
