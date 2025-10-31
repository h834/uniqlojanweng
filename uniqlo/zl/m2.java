package zl;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductRankingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class m2<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38807a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2 f38808b;

    public m2(String str, p2 p2Var) {
        this.f38807a = str;
        this.f38808b = p2Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String genderName = (String) obj;
        Intrinsics.checkNotNullParameter(genderName, "genderName");
        p2 p2Var = this.f38808b;
        String str = this.f38807a;
        if (str == null) {
            r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar = p2Var.f38863v;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = genderName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return aVar.k(lowerCase);
        }
        v8.a<am.f, jm.c, jm.b, qm.f> aVar2 = p2Var.u;
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase2 = genderName.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return aVar2.r0(str, lowerCase2);
    }
}
