package lh;

import java.lang.reflect.Method;

/* compiled from: UnsafeAllocator.java */
/* loaded from: classes2.dex */
public final class q extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f22496b;

    public q(Method method) {
        this.f22496b = method;
    }

    @Override // lh.s
    public final <T> T b(Class<T> cls) {
        s.a(cls);
        return (T) this.f22496b.invoke(null, cls, Object.class);
    }
}
