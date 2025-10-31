package rt;

import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import rt.h;

/* compiled from: DefaultCallAdapterFactory.java */
/* loaded from: classes2.dex */
public final class g implements c<Object, b<?>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Type f30087a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Executor f30088b;

    public g(Type type, Executor executor) {
        this.f30087a = type;
        this.f30088b = executor;
    }

    @Override // rt.c
    public final Type a() {
        return this.f30087a;
    }

    @Override // rt.c
    public final Object b(r rVar) {
        Executor executor = this.f30088b;
        if (executor != null) {
            return new h.a(executor, rVar);
        }
        return rVar;
    }
}
