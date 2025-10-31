package l7;

import com.fastretailing.data.account.entity.Account;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class h<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Object, Object> f22269a;

    public h(p<Object, Object> pVar) {
        this.f22269a = pVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Account it = (Account) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f22269a.f22299c.a(it);
    }
}
