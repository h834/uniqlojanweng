package zl;

import kotlin.jvm.internal.Intrinsics;
import r8.a;

/* compiled from: ProductRecommendationListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class y2<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d3 f39028a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f39029b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f39030c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f39031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f39032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f39033f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f39034i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Integer f39035p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Boolean f39036q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f39037r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Boolean f39038s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Boolean f39039t;

    public y2(d3 d3Var, String str, String str2, String str3, String str4, String str5, String str6, Integer num, Boolean bool, String str7, Boolean bool2, Boolean bool3) {
        this.f39028a = d3Var;
        this.f39029b = str;
        this.f39030c = str2;
        this.f39031d = str3;
        this.f39032e = str4;
        this.f39033f = str5;
        this.f39034i = str6;
        this.f39035p = num;
        this.f39036q = bool;
        this.f39037r = str7;
        this.f39038s = bool2;
        this.f39039t = bool3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        String str = (String) lVar.f37747a;
        String str2 = (String) lVar.f37748b;
        String str3 = (String) lVar.f37749c;
        d3 d3Var = this.f39028a;
        r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar = d3Var.u;
        String str4 = this.f39029b;
        Intrinsics.c(str);
        Intrinsics.c(str2);
        String str5 = this.f39030c;
        String str6 = this.f39031d;
        String str7 = this.f39032e;
        String str8 = this.f39033f;
        if (!lj.o0.f(str8)) {
            if (!Intrinsics.a(this.f39029b, "home")) {
                str3 = null;
            }
            str8 = str3;
        }
        return a.C0406a.b(aVar, str4, str, str2, str5, str6, str7, str8, this.f39034i, this.f39035p, false, false, false, this.f39036q, this.f39037r, this.f39038s, d3Var.f38571y.e(), this.f39039t, 3584);
    }
}
