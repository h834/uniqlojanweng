package rk;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class t<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f29828a;

    public t(o oVar) {
        this.f29828a = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        String str;
        boolean z10;
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        int intValue = ((Number) lVar.f37747a).intValue();
        String str2 = (String) lVar.f37748b;
        ll.b bVar = (ll.b) lVar.f37749c;
        if (intValue > 0) {
            return Boolean.TRUE;
        }
        ll.d dVar = (ll.d) zr.z.B(bVar.f22565c);
        boolean z11 = false;
        if (dVar != null && (str = dVar.f22566a) != null) {
            if (str2.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            o oVar = this.f29828a;
            if (z10) {
                oVar.f29789m.d0(str).m();
            } else if (!Intrinsics.a(str2, str)) {
                q8.w wVar = oVar.f29789m;
                xq.b m4 = wVar.g0(1).c(wVar.d0(str)).c(wVar.L(true)).o(oVar.f14800a).l().m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                or.a.a(m4, oVar.f14805f);
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }
}
