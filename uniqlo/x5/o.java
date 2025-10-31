package x5;

import java.util.Collections;

/* compiled from: ValueCallbackKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class o<K, A> extends a<K, A> {

    /* renamed from: i, reason: collision with root package name */
    public final A f35173i;

    public o(h6.c cVar, A a10) {
        super(Collections.emptyList());
        j(cVar);
        this.f35173i = a10;
    }

    @Override // x5.a
    public final float c() {
        return 1.0f;
    }

    @Override // x5.a
    public final A f() {
        h6.c cVar = this.f35137e;
        A a10 = this.f35173i;
        return (A) cVar.d(a10, a10);
    }

    @Override // x5.a
    public final A g(h6.a<K> aVar, float f10) {
        return f();
    }

    @Override // x5.a
    public final void h() {
        if (this.f35137e != null) {
            super.h();
        }
    }

    @Override // x5.a
    public final void i(float f10) {
        this.f35136d = f10;
    }
}
