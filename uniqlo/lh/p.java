package lh;

import java.lang.reflect.Method;

/* compiled from: UnsafeAllocator.java */
/* loaded from: classes2.dex */
public final class p extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f22494b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22495c;

    public p(int i10, Method method) {
        this.f22494b = method;
        this.f22495c = i10;
    }

    @Override // lh.s
    public final <T> T b(Class<T> cls) {
        s.a(cls);
        return (T) this.f22494b.invoke(null, cls, Integer.valueOf(this.f22495c));
    }
}
