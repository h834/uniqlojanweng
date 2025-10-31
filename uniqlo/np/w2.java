package np;

import java.util.IdentityHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: SharedResourceHolder.java */
/* loaded from: classes2.dex */
public final class w2 {

    /* renamed from: d, reason: collision with root package name */
    public static final w2 f25365d = new w2(new a());

    /* renamed from: a, reason: collision with root package name */
    public final IdentityHashMap<c<?>, b> f25366a = new IdentityHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    public final d f25367b;

    /* renamed from: c, reason: collision with root package name */
    public ScheduledExecutorService f25368c;

    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes2.dex */
    public class a implements d {
    }

    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final Object f25369a;

        /* renamed from: b, reason: collision with root package name */
        public int f25370b;

        /* renamed from: c, reason: collision with root package name */
        public ScheduledFuture<?> f25371c;

        public b(Object obj) {
            this.f25369a = obj;
        }
    }

    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes2.dex */
    public interface c<T> {
        void b(T t7);

        T create();
    }

    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes2.dex */
    public interface d {
    }

    public w2(a aVar) {
        this.f25367b = aVar;
    }

    public static <T> T a(c<T> cVar) {
        T t7;
        w2 w2Var = f25365d;
        synchronized (w2Var) {
            b bVar = w2Var.f25366a.get(cVar);
            if (bVar == null) {
                bVar = new b(cVar.create());
                w2Var.f25366a.put(cVar, bVar);
            }
            ScheduledFuture<?> scheduledFuture = bVar.f25371c;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                bVar.f25371c = null;
            }
            bVar.f25370b++;
            t7 = (T) bVar.f25369a;
        }
        return t7;
    }

    public static void b(c cVar, Executor executor) {
        boolean z10;
        boolean z11;
        w2 w2Var = f25365d;
        synchronized (w2Var) {
            b bVar = w2Var.f25366a.get(cVar);
            if (bVar != null) {
                boolean z12 = false;
                if (executor == bVar.f25369a) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aj.t.n("Releasing the wrong instance", z10);
                if (bVar.f25370b > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                aj.t.D("Refcount has already reached zero", z11);
                int i10 = bVar.f25370b - 1;
                bVar.f25370b = i10;
                if (i10 == 0) {
                    if (bVar.f25371c == null) {
                        z12 = true;
                    }
                    aj.t.D("Destroy task already scheduled", z12);
                    if (w2Var.f25368c == null) {
                        ((a) w2Var.f25367b).getClass();
                        w2Var.f25368c = Executors.newSingleThreadScheduledExecutor(v0.d("grpc-shared-destroyer-%d"));
                    }
                    bVar.f25371c = w2Var.f25368c.schedule(new n1(new x2(w2Var, bVar, cVar, executor)), 1L, TimeUnit.SECONDS);
                }
            } else {
                throw new IllegalArgumentException("No cached instance found for " + cVar);
            }
        }
    }
}
