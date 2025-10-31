package p8;

import com.fastretailing.data.personalcheckout.entity.PersonalCheckoutBasketRequest;
import dr.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;

/* compiled from: PersonalCheckoutDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f27202a;

    public c(@NotNull a remote) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        this.f27202a = remote;
    }

    @Override // p8.b
    @NotNull
    public final j a(@NotNull PersonalCheckoutBasketRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        a aVar = this.f27202a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        w7.b bVar = aVar.f27200b;
        j jVar = new j(s.f(aVar.f27199a.a(bVar.B0(), bVar.getLocale(), request), aVar.f27201c));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }
}
