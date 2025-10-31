package re;

import androidx.annotation.NonNull;
import fg.a;

/* compiled from: OptionalProvider.java */
/* loaded from: classes2.dex */
public final class p<T> implements fg.b<T>, fg.a<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final a2.d f29657c = new a2.d(13);

    /* renamed from: d, reason: collision with root package name */
    public static final o f29658d = new o(0);

    /* renamed from: a, reason: collision with root package name */
    public a.InterfaceC0183a<T> f29659a;

    /* renamed from: b, reason: collision with root package name */
    public volatile fg.b<T> f29660b;

    public p(a2.d dVar, fg.b bVar) {
        this.f29659a = dVar;
        this.f29660b = bVar;
    }

    @Override // fg.a
    public final void a(@NonNull a.InterfaceC0183a<T> interfaceC0183a) {
        fg.b<T> bVar;
        fg.b<T> bVar2;
        fg.b<T> bVar3 = this.f29660b;
        o oVar = f29658d;
        if (bVar3 != oVar) {
            interfaceC0183a.f(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f29660b;
            if (bVar != oVar) {
                bVar2 = bVar;
            } else {
                this.f29659a = new i2.d(8, this.f29659a, interfaceC0183a);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC0183a.f(bVar);
        }
    }

    @Override // fg.b
    public final T get() {
        return this.f29660b.get();
    }
}
