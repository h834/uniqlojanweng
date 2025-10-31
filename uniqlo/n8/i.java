package n8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.order.entity.OrderStatusResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: OrderStatusRemoteImpl.kt */
/* loaded from: classes.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f24296a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f24297b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f24298c;

    /* compiled from: OrderStatusRemoteImpl.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/orders")
        p<st.d<SPAResponseT<OrderStatusResult>>> a(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @t("offset") int i10, @t("limit") int i11, @t("httpFailure") boolean z10, @t("includePayAtStore") boolean z11);
    }

    public i(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f24296a = api;
        this.f24297b = apiParameter;
        this.f24298c = handler;
    }

    @Override // n8.h
    @NotNull
    public final ir.h a(int i10, int i11) {
        a aVar = this.f24296a;
        w7.b bVar = this.f24297b;
        return w7.s.f(aVar.a(bVar.B0(), bVar.getLocale(), i10, i11, true, true), this.f24298c);
    }
}
