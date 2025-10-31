package y1;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.os.OperationCanceledException;
import com.google.android.gms.common.api.d;
import db.f;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import x1.b;
import y1.b;
import y1.c;

/* compiled from: AsyncTaskLoader.java */
/* loaded from: classes.dex */
public abstract class a<D> extends b<D> {

    /* renamed from: g, reason: collision with root package name */
    public final Executor f36452g;
    public volatile a<D>.RunnableC0523a h;

    /* renamed from: i, reason: collision with root package name */
    public volatile a<D>.RunnableC0523a f36453i;

    /* compiled from: AsyncTaskLoader.java */
    /* renamed from: y1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class RunnableC0523a extends c<Void, Void, D> implements Runnable {

        /* renamed from: p, reason: collision with root package name */
        public final CountDownLatch f36454p = new CountDownLatch(1);

        public RunnableC0523a() {
        }

        @Override // y1.c
        public final void a(Object[] objArr) {
            try {
                a.this.c();
            } catch (OperationCanceledException e10) {
                if (this.f36467d.get()) {
                } else {
                    throw e10;
                }
            }
        }

        @Override // y1.c
        public final void b(D d5) {
            CountDownLatch countDownLatch = this.f36454p;
            try {
                a aVar = a.this;
                if (aVar.f36453i == this) {
                    SystemClock.uptimeMillis();
                    aVar.f36453i = null;
                    aVar.b();
                }
            } finally {
                countDownLatch.countDown();
            }
        }

        @Override // y1.c
        public final void c(D d5) {
            try {
                a aVar = a.this;
                if (aVar.h != this) {
                    if (aVar.f36453i == this) {
                        SystemClock.uptimeMillis();
                        aVar.f36453i = null;
                        aVar.b();
                    }
                } else if (!aVar.f36459d) {
                    SystemClock.uptimeMillis();
                    aVar.h = null;
                    b.a<D> aVar2 = aVar.f36457b;
                    if (aVar2 != null) {
                        b.a aVar3 = (b.a) aVar2;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            aVar3.h(d5);
                        } else {
                            aVar3.i(d5);
                        }
                    }
                }
            } finally {
                this.f36454p.countDown();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NonNull Context context) {
        super(context);
        ThreadPoolExecutor threadPoolExecutor = c.f36462f;
        this.f36452g = threadPoolExecutor;
    }

    public final void b() {
        if (this.f36453i == null && this.h != null) {
            this.h.getClass();
            a<D>.RunnableC0523a runnableC0523a = this.h;
            Executor executor = this.f36452g;
            if (runnableC0523a.f36466c != c.g.PENDING) {
                int i10 = c.d.f36472a[runnableC0523a.f36466c.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("We should never reach this state");
                    }
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                }
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            runnableC0523a.f36466c = c.g.RUNNING;
            runnableC0523a.f36464a.f36475a = null;
            executor.execute(runnableC0523a.f36465b);
        }
    }

    public final void c() {
        f fVar = (f) this;
        Iterator it = fVar.f11920k.iterator();
        if (!it.hasNext()) {
            try {
                fVar.f11919j.tryAcquire(0, 5L, TimeUnit.SECONDS);
                return;
            } catch (InterruptedException e10) {
                Log.i("GACSignInLoader", "Unexpected InterruptedException", e10);
                Thread.currentThread().interrupt();
                return;
            }
        }
        ((d) it.next()).getClass();
        throw new UnsupportedOperationException();
    }
}
