package jk;

import jk.c;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f20346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f20347b;

    public i(boolean z10, j jVar) {
        this.f20346a = z10;
        this.f20347b = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        kk.a aVar = (kk.a) pair.f21784a;
        boolean booleanValue = ((Boolean) pair.f21785b).booleanValue();
        if (this.f20346a) {
            return wq.p.f(new yr.l(aVar.f21416a, c.a.a(aVar.f21417b, false), Boolean.valueOf(booleanValue)));
        }
        j jVar = this.f20347b;
        ir.k q02 = jVar.f20351k.q0();
        h hVar = new h(aVar, jVar, booleanValue);
        q02.getClass();
        return new ir.h(q02, hVar);
    }
}
