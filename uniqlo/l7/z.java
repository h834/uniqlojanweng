package l7;

import com.fastretailing.data.account.entity.Account;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class z<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22329a;

    public z(e0<Object, Object> e0Var) {
        this.f22329a = e0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Account it = (Account) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f22329a.f22252c.a(it);
    }
}
