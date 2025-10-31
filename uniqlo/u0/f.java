package u0;

import androidx.annotation.NonNull;

/* compiled from: Pools.java */
/* loaded from: classes.dex */
public final class f<T> extends e<T> {

    /* renamed from: c, reason: collision with root package name */
    public final Object f31959c;

    public f(int i10) {
        super(i10);
        this.f31959c = new Object();
    }

    @Override // u0.e, u0.d
    public final boolean a(@NonNull T t7) {
        boolean a10;
        synchronized (this.f31959c) {
            a10 = super.a(t7);
        }
        return a10;
    }

    @Override // u0.e, u0.d
    public final T b() {
        T t7;
        synchronized (this.f31959c) {
            t7 = (T) super.b();
        }
        return t7;
    }
}
