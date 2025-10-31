package se;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import x.a;

/* compiled from: DelegatingScheduledFuture.java */
/* loaded from: classes2.dex */
public final class h<V> extends x.a<V> implements ScheduledFuture<V> {

    /* renamed from: p, reason: collision with root package name */
    public final ScheduledFuture<?> f30745p;

    /* compiled from: DelegatingScheduledFuture.java */
    /* loaded from: classes2.dex */
    public class a implements b<V> {
        public a() {
        }
    }

    /* compiled from: DelegatingScheduledFuture.java */
    /* loaded from: classes2.dex */
    public interface b<T> {
    }

    /* compiled from: DelegatingScheduledFuture.java */
    /* loaded from: classes2.dex */
    public interface c<T> {
        ScheduledFuture a(a aVar);
    }

    public h(c<V> cVar) {
        this.f30745p = cVar.a(new a());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f30745p.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f30745p.getDelay(timeUnit);
    }

    @Override // x.a
    public final void h() {
        boolean z10;
        ScheduledFuture<?> scheduledFuture = this.f30745p;
        Object obj = this.f35025a;
        if ((obj instanceof a.b) && ((a.b) obj).f35030a) {
            z10 = true;
        } else {
            z10 = false;
        }
        scheduledFuture.cancel(z10);
    }
}
