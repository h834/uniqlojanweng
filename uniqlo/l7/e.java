package l7;

import com.fastretailing.data.account.entity.AccountLinkageResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class e<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Object, Object> f22249a;

    public e(p<Object, Object> pVar) {
        this.f22249a = pVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Pair<Boolean, AccountLinkageResult> pair = (Pair) obj;
        w7.x<Object, Pair<Boolean, AccountLinkageResult>> xVar = this.f22249a.f22300d;
        Intrinsics.c(pair);
        return xVar.a(pair);
    }
}
