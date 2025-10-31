package lh;

import java.lang.reflect.Method;

/* compiled from: UnsafeAllocator.java */
/* loaded from: classes2.dex */
public final class o extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f22492b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22493c;

    public o(Method method, Object obj) {
        this.f22492b = method;
        this.f22493c = obj;
    }

    @Override // lh.s
    public final <T> T b(Class<T> cls) {
        s.a(cls);
        return (T) this.f22492b.invoke(this.f22493c, cls);
    }
}
