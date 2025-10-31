package l7;

import com.fastretailing.data.account.entity.AccountLinkageResultSpa;
import com.fastretailing.data.common.entity.SPAResponseT;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class u<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f22317a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22318b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f22319c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22321e;

    public u(boolean z10, e0<Object, Object> e0Var, boolean z11, boolean z12, boolean z13) {
        this.f22317a = z10;
        this.f22318b = e0Var;
        this.f22319c = z11;
        this.f22320d = z12;
        this.f22321e = z13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair cachedLinkage = (Pair) obj;
        Intrinsics.checkNotNullParameter(cachedLinkage, "cachedLinkage");
        boolean booleanValue = ((Boolean) cachedLinkage.f21784a).booleanValue();
        boolean z10 = this.f22317a;
        e0<Object, Object> e0Var = this.f22318b;
        if (booleanValue && !z10) {
            return new dr.h(new r(0, e0Var, cachedLinkage));
        }
        g0 g0Var = e0Var.f22250a;
        w7.b bVar = g0Var.f22267b;
        wq.p<st.d<SPAResponseT<List<AccountLinkageResultSpa>>>> a10 = g0Var.f22266a.a(bVar.B0(), bVar.getLocale());
        boolean z11 = this.f22320d;
        s sVar = new s(e0Var, z11);
        a10.getClass();
        ir.i iVar = new ir.i(a10, sVar);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        t tVar = new t(e0Var, z10, z11, this.f22321e);
        return w7.s.a(iVar, e0Var.f22255f, this.f22319c, tVar);
    }
}
