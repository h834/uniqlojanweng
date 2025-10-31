package zm;

import kotlin.jvm.internal.Intrinsics;
import zm.e;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class m<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39108a;

    public m(e eVar) {
        this.f39108a = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        ir.m mVar;
        e.a it = (e.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        e.a aVar = e.a.Green;
        if (it == aVar) {
            e eVar = this.f39108a;
            a aVar2 = eVar.f39083p;
            if (aVar2 != null) {
                if (aVar2.f39055f && eVar.f39075g < aVar2.f39056g) {
                    aVar = e.a.MaintenanceMode;
                }
                if (aVar != null) {
                    mVar = wq.p.f(aVar);
                    if (mVar != null) {
                        ir.n nVar = new ir.n(new ir.r(eVar.K5(), null, new a(null, null, null, null, 0, null, -1)), new i(eVar));
                        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
                        return nVar;
                    }
                    return mVar;
                }
            }
            mVar = null;
            if (mVar != null) {
            }
        } else {
            ir.m f10 = wq.p.f(it);
            Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
            return f10;
        }
    }
}
