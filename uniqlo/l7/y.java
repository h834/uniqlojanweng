package l7;

import com.fastretailing.data.account.entity.AccountLinkageResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class y<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22328a;

    public y(e0<Object, Object> e0Var) {
        this.f22328a = e0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Pair<Boolean, AccountLinkageResult> pair = (Pair) obj;
        w7.x<Object, Pair<Boolean, AccountLinkageResult>> xVar = this.f22328a.f22253d;
        Intrinsics.c(pair);
        return xVar.a(pair);
    }
}
