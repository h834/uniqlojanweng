package n6;

import androidx.annotation.NonNull;
import i7.a;
import i7.d;

/* compiled from: LockedResource.java */
/* loaded from: classes.dex */
public final class u<Z> implements v<Z>, a.d {

    /* renamed from: e, reason: collision with root package name */
    public static final a.c f24253e = i7.a.a(20, new a());

    /* renamed from: a, reason: collision with root package name */
    public final d.a f24254a = new d.a();

    /* renamed from: b, reason: collision with root package name */
    public v<Z> f24255b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f24256c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f24257d;

    /* compiled from: LockedResource.java */
    /* loaded from: classes.dex */
    public class a implements a.b<u<?>> {
        @Override // i7.a.b
        public final u<?> create() {
            return new u<>();
        }
    }

    public final synchronized void a() {
        this.f24254a.a();
        if (this.f24256c) {
            this.f24256c = false;
            if (this.f24257d) {
                b();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // n6.v
    public final synchronized void b() {
        this.f24254a.a();
        this.f24257d = true;
        if (!this.f24256c) {
            this.f24255b.b();
            this.f24255b = null;
            f24253e.a(this);
        }
    }

    @Override // n6.v
    public final int c() {
        return this.f24255b.c();
    }

    @Override // n6.v
    @NonNull
    public final Class<Z> d() {
        return this.f24255b.d();
    }

    @Override // n6.v
    @NonNull
    public final Z get() {
        return this.f24255b.get();
    }

    @Override // i7.a.d
    @NonNull
    public final d.a i() {
        return this.f24254a;
    }
}
