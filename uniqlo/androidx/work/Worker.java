package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.d;
import g5.f;

/* loaded from: classes.dex */
public abstract class Worker extends d {

    /* renamed from: e, reason: collision with root package name */
    public r5.c<d.a> f5966e;

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r5.c f5967a;

        public a(r5.c cVar) {
            this.f5967a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Worker.this.getClass();
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
            } catch (Throwable th2) {
                this.f5967a.j(th2);
            }
        }
    }

    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.d
    @NonNull
    public final ce.e<f> a() {
        r5.c cVar = new r5.c();
        this.f5994b.f5971c.execute(new a(cVar));
        return cVar;
    }

    @Override // androidx.work.d
    @NonNull
    public final r5.c d() {
        this.f5966e = new r5.c<>();
        this.f5994b.f5971c.execute(new e(this));
        return this.f5966e;
    }

    @NonNull
    public abstract d.a.c f();
}
