package wl;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import r8.a;
import wl.b0;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class n0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34750a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0.a f34751b;

    public n0(e0 e0Var, b0.a aVar) {
        this.f34750a = e0Var;
        this.f34751b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        String str = (String) pair.f21784a;
        String str2 = (String) pair.f21785b;
        e0 e0Var = this.f34750a;
        r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar = e0Var.f34404g;
        b0.a aVar2 = this.f34751b;
        String str3 = aVar2.f34377a;
        String str4 = aVar2.f34378b;
        String str5 = aVar2.f34379c;
        String str6 = aVar2.f34380d;
        String str7 = aVar2.h;
        Integer num = aVar2.f34381e;
        Boolean bool = aVar2.f34382f;
        String str8 = aVar2.f34383g;
        String e10 = e0Var.f34416t.e();
        Boolean bool2 = aVar2.f34384i;
        Boolean bool3 = aVar2.f34385j;
        Intrinsics.c(str);
        Intrinsics.c(str2);
        return a.C0406a.b(aVar, str3, str, str2, str4, str5, str6, str7, null, num, false, false, false, bool, str8, bool2, e10, bool3, 3584);
    }
}
