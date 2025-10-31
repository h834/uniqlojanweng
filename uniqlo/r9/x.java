package r9;

import h9.p0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class x<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f29591a;

    public x(w wVar) {
        this.f29591a = wVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        w wVar = this.f29591a;
        h9.q qVar = wVar.f29580p;
        dr.r a10 = w7.s.a(qVar.f15692b.a(), qVar.f15691a, true, new h9.p(qVar));
        h9.q qVar2 = wVar.f29580p;
        return a10.c(w7.s.a(qVar2.f15692b.b(new k9.v(qVar2.i())), qVar2.f15691a, true, new p0(qVar2)));
    }
}
