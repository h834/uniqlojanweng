package l7;

import com.fastretailing.data.account.entity.AccountLinkageWithPayInfoResult;
import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class x<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f22325a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22326b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f22327c;

    public x(e0 e0Var, boolean z10, boolean z11) {
        this.f22325a = z10;
        this.f22326b = e0Var;
        this.f22327c = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair cachedLinkage = (Pair) obj;
        Intrinsics.checkNotNullParameter(cachedLinkage, "cachedLinkage");
        boolean booleanValue = ((Boolean) cachedLinkage.f21784a).booleanValue();
        boolean z10 = this.f22325a;
        e0<Object, Object> e0Var = this.f22326b;
        if (booleanValue && !z10) {
            return new dr.h(new c(1, e0Var, cachedLinkage));
        }
        g0 g0Var = e0Var.f22250a;
        w7.b bVar = g0Var.f22267b;
        wq.p<st.d<SPAResponseT<AccountLinkageWithPayInfoResult>>> e10 = g0Var.f22266a.e(bVar.B0(), bVar.getLocale());
        v vVar = new v(e0Var);
        e10.getClass();
        ir.i iVar = new ir.i(e10, vVar);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        w wVar = new w(e0Var, z10);
        return w7.s.a(iVar, e0Var.f22255f, this.f22327c, wVar);
    }
}
