package np;

import java.util.concurrent.Executor;
import np.w2;

/* compiled from: SharedResourcePool.java */
/* loaded from: classes2.dex */
public final class y2<T> implements c2<T> {

    /* renamed from: a, reason: collision with root package name */
    public final w2.c<T> f25399a;

    public y2(w2.c<T> cVar) {
        this.f25399a = cVar;
    }

    @Override // np.c2
    public final void a(Executor executor) {
        w2.b(this.f25399a, executor);
    }

    @Override // np.c2
    public final T b() {
        return (T) w2.a(this.f25399a);
    }
}
