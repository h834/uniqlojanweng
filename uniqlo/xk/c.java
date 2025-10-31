package xk;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import r8.a;
import xk.a;
import xl.q0;
import xl.r;
import xl.t;
import xl.y;

/* compiled from: ItemRecommendationUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f35776a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a.C0518a f35777b;

    public c(g gVar, a.C0518a c0518a) {
        this.f35776a = gVar;
        this.f35777b = c0518a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        String str = (String) pair.f21784a;
        String str2 = (String) pair.f21785b;
        g gVar = this.f35776a;
        r8.a<y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, t, r, xl.f> aVar = gVar.f35783j;
        a.C0518a c0518a = this.f35777b;
        String str3 = c0518a.f35763a;
        Intrinsics.c(str);
        Intrinsics.c(str2);
        return a.C0406a.b(aVar, str3, str, str2, c0518a.f35764b, c0518a.f35765c, c0518a.f35766d, c0518a.f35770p, null, c0518a.f35767e, false, false, false, c0518a.f35768f, c0518a.f35769i, c0518a.f35772r, gVar.h.e(), c0518a.f35773s, 3584);
    }
}
