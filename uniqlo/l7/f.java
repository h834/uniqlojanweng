package l7;

import com.fastretailing.data.account.entity.AccountLinkage;
import com.fastretailing.data.account.entity.AccountLinkageResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class f<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Object, Object> f22259a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22260b;

    public f(p<Object, Object> pVar, boolean z10) {
        this.f22259a = pVar;
        this.f22260b = z10;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Integer num;
        AccountLinkage accountLinkage;
        st.d<T> it = (st.d) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        rt.z<T> zVar = it.f31366a;
        AccountLinkageResult accountLinkageResult = null;
        if (zVar != null) {
            num = Integer.valueOf(zVar.f30223a.f26130d);
        } else {
            num = null;
        }
        p<Object, Object> pVar = this.f22259a;
        if (num != null && num.intValue() == 200) {
            rt.z<T> zVar2 = it.f31366a;
            if (zVar2 != null && (accountLinkage = (AccountLinkage) zVar2.f30224b) != null) {
                accountLinkageResult = accountLinkage.getResult();
            }
            pVar.f22304i.c(new Pair<>(Boolean.TRUE, accountLinkageResult));
            i0 i0Var = pVar.f22298b;
            i0Var.getClass();
            dr.h hVar = new dr.h(new h0(0, i0Var, accountLinkageResult, this.f22260b));
            Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
            return hVar;
        }
        if (num != null && num.intValue() == 404) {
            pVar.f22304i.c(new Pair<>(Boolean.FALSE, null));
            return pVar.f22301e.a();
        }
        return wq.b.i(pVar.f22303g.b(it));
    }
}
