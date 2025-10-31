package xp;

import java.lang.ref.WeakReference;

/* compiled from: WeakDataObserver.java */
/* loaded from: classes2.dex */
public final class f<T> implements a<T>, e {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<a<T>> f36362a;

    /* renamed from: b, reason: collision with root package name */
    public c f36363b;

    public f(a<T> aVar) {
        this.f36362a = new WeakReference<>(aVar);
    }

    @Override // xp.e
    public final a<T> a() {
        return this.f36362a.get();
    }

    @Override // xp.a
    public final void b(T t7) {
        a<T> aVar = this.f36362a.get();
        if (aVar != null) {
            aVar.b(t7);
        } else {
            ((d) this.f36363b).a();
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            a<T> aVar = this.f36362a.get();
            if (aVar != null && aVar == ((f) obj).f36362a.get()) {
                return true;
            }
            return super.equals(obj);
        }
        return false;
    }

    public final int hashCode() {
        a<T> aVar = this.f36362a.get();
        if (aVar != null) {
            return aVar.hashCode();
        }
        return super.hashCode();
    }
}
