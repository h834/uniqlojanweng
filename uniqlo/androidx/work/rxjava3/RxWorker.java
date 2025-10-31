package androidx.work.rxjava3;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;
import androidx.work.d;
import ce.e;
import g5.f;
import java.util.concurrent.Executor;
import kr.n;
import q5.t;
import r5.a;
import r5.c;
import wq.p;
import wq.r;
import xq.b;

/* loaded from: classes.dex */
public abstract class RxWorker extends d {

    /* renamed from: f, reason: collision with root package name */
    public static final t f6097f = new t();

    /* renamed from: e, reason: collision with root package name */
    public a<d.a> f6098e;

    /* loaded from: classes.dex */
    public static class a<T> implements r<T>, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final c<T> f6099a;

        /* renamed from: b, reason: collision with root package name */
        public b f6100b;

        public a() {
            c<T> cVar = new c<>();
            this.f6099a = cVar;
            cVar.d(this, RxWorker.f6097f);
        }

        @Override // wq.r
        public final void b(b bVar) {
            this.f6100b = bVar;
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f6099a.j(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f6099a.i(t7);
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar;
            if ((this.f6099a.f29015a instanceof a.b) && (bVar = this.f6100b) != null) {
                bVar.dispose();
            }
        }
    }

    public RxWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.d
    @NonNull
    public final e<f> a() {
        return f(new a(), p.e(new IllegalStateException("Expedited WorkRequests require a RxWorker to provide an implementation for `getForegroundInfo()`")));
    }

    @Override // androidx.work.d
    public void c() {
        a<d.a> aVar = this.f6098e;
        if (aVar != null) {
            b bVar = aVar.f6100b;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f6098e = null;
        }
    }

    @Override // androidx.work.d
    @NonNull
    public final c d() {
        a<d.a> aVar = new a<>();
        this.f6098e = aVar;
        return f(aVar, g());
    }

    public final c f(a aVar, p pVar) {
        WorkerParameters workerParameters = this.f5994b;
        Executor executor = workerParameters.f5971c;
        n nVar = sr.a.f31335a;
        pVar.k(new kr.d(executor)).g(new kr.d(workerParameters.f5972d.c())).c(aVar);
        return aVar.f6099a;
    }

    @NonNull
    public abstract p<d.a> g();
}
