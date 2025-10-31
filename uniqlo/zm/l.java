package zm;

import kotlin.jvm.internal.Intrinsics;
import zm.e;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39107a;

    public l(e eVar) {
        this.f39107a = eVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        e.a it = (e.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == e.a.Green) {
            e eVar = this.f39107a;
            ir.n nVar = new ir.n(new ir.r(eVar.K5(), null, new a(null, null, null, null, 0, null, -1)), new f(eVar));
            Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
            return nVar;
        }
        ir.m f10 = wq.p.f(it);
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }
}
