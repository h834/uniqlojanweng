package q5;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: SerialExecutorImpl.java */
/* loaded from: classes.dex */
public final class q implements s5.a {

    /* renamed from: b, reason: collision with root package name */
    public final Executor f28127b;

    /* renamed from: c, reason: collision with root package name */
    public Runnable f28128c;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque<a> f28126a = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    public final Object f28129d = new Object();

    /* compiled from: SerialExecutorImpl.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final q f28130a;

        /* renamed from: b, reason: collision with root package name */
        public final Runnable f28131b;

        public a(@NonNull q qVar, @NonNull Runnable runnable) {
            this.f28130a = qVar;
            this.f28131b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f28131b.run();
                synchronized (this.f28130a.f28129d) {
                    this.f28130a.a();
                }
            } catch (Throwable th2) {
                synchronized (this.f28130a.f28129d) {
                    this.f28130a.a();
                    throw th2;
                }
            }
        }
    }

    public q(@NonNull ExecutorService executorService) {
        this.f28127b = executorService;
    }

    public final void a() {
        a poll = this.f28126a.poll();
        this.f28128c = poll;
        if (poll != null) {
            this.f28127b.execute(poll);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        synchronized (this.f28129d) {
            this.f28126a.add(new a(this, runnable));
            if (this.f28128c == null) {
                a();
            }
        }
    }
}
