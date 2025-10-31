package i8;

import com.fastretailing.data.login.entity.Login;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d<Object> f16940a;

    public b(d<Object> dVar) {
        this.f16940a = dVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Login it = (Login) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        d<Object> dVar = this.f16940a;
        dVar.f16947d.c(dVar.f16945b.a(it));
    }
}
