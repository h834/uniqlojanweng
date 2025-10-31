package n6;

import androidx.annotation.NonNull;

/* compiled from: EngineResource.java */
/* loaded from: classes.dex */
public final class q<Z> implements v<Z> {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f24241a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f24242b;

    /* renamed from: c, reason: collision with root package name */
    public final v<Z> f24243c;

    /* renamed from: d, reason: collision with root package name */
    public final a f24244d;

    /* renamed from: e, reason: collision with root package name */
    public final k6.e f24245e;

    /* renamed from: f, reason: collision with root package name */
    public int f24246f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f24247i;

    /* compiled from: EngineResource.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(k6.e eVar, q<?> qVar);
    }

    public q(v<Z> vVar, boolean z10, boolean z11, k6.e eVar, a aVar) {
        h7.j.b(vVar);
        this.f24243c = vVar;
        this.f24241a = z10;
        this.f24242b = z11;
        this.f24245e = eVar;
        h7.j.b(aVar);
        this.f24244d = aVar;
    }

    public final synchronized void a() {
        if (!this.f24247i) {
            this.f24246f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    @Override // n6.v
    public final synchronized void b() {
        if (this.f24246f <= 0) {
            if (!this.f24247i) {
                this.f24247i = true;
                if (this.f24242b) {
                    this.f24243c.b();
                }
            } else {
                throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
    }

    @Override // n6.v
    public final int c() {
        return this.f24243c.c();
    }

    @Override // n6.v
    @NonNull
    public final Class<Z> d() {
        return this.f24243c.d();
    }

    public final void e() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f24246f;
            if (i10 > 0) {
                z10 = true;
                int i11 = i10 - 1;
                this.f24246f = i11;
                if (i11 != 0) {
                    z10 = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z10) {
            this.f24244d.a(this.f24245e, this);
        }
    }

    @Override // n6.v
    @NonNull
    public final Z get() {
        return this.f24243c.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f24241a + ", listener=" + this.f24244d + ", key=" + this.f24245e + ", acquired=" + this.f24246f + ", isRecycled=" + this.f24247i + ", resource=" + this.f24243c + '}';
    }
}
