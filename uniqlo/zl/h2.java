package zl;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductRankingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h2<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38654a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2 f38655b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38656c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f38657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f38658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f38659f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Boolean f38660i;

    public h2(String str, p2 p2Var, String str2, Boolean bool, String str3, Boolean bool2, Boolean bool3) {
        this.f38654a = str;
        this.f38655b = p2Var;
        this.f38656c = str2;
        this.f38657d = bool;
        this.f38658e = str3;
        this.f38659f = bool2;
        this.f38660i = bool3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        String str = (String) pair.f21784a;
        String str2 = (String) pair.f21785b;
        p2 p2Var = this.f38655b;
        String str3 = this.f38654a;
        if (str3 == null) {
            r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar = p2Var.f38863v;
            String e10 = p2Var.A.e();
            Intrinsics.c(str);
            Intrinsics.c(str2);
            return aVar.d(str, str2, this.f38656c, this.f38657d, this.f38658e, e10, this.f38659f, this.f38660i);
        }
        return p2Var.u.z0(str3, this.f38656c);
    }
}
