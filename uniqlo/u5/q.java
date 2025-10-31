package u5;

import android.os.Handler;
import android.os.Looper;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* compiled from: LottieTask.java */
/* loaded from: classes.dex */
public final class q<T> {

    /* renamed from: e, reason: collision with root package name */
    public static final ExecutorService f32155e = Executors.newCachedThreadPool();

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f32156a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f32157b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f32158c;

    /* renamed from: d, reason: collision with root package name */
    public volatile o<T> f32159d;

    /* compiled from: LottieTask.java */
    /* loaded from: classes.dex */
    public class a extends FutureTask<o<T>> {
        public a(Callable<o<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            q qVar = q.this;
            if (isCancelled()) {
                return;
            }
            try {
                qVar.a(get());
            } catch (InterruptedException | ExecutionException e10) {
                qVar.a(new o<>(e10));
            }
        }
    }

    public q() {
        throw null;
    }

    public q(Callable<o<T>> callable) {
        this.f32156a = new LinkedHashSet(1);
        this.f32157b = new LinkedHashSet(1);
        this.f32158c = new Handler(Looper.getMainLooper());
        this.f32159d = null;
        f32155e.execute(new a(callable));
    }

    public final void a(o<T> oVar) {
        if (this.f32159d == null) {
            this.f32159d = oVar;
            this.f32158c.post(new p(this));
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }
}
