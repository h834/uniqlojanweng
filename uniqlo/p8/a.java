package p8;

import com.fastretailing.data.personalcheckout.entity.PersonalCheckoutBasketRequest;
import com.fastretailing.data.personalcheckout.entity.PersonalCheckoutBasketResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.o;
import ut.s;
import wq.p;

/* compiled from: PersonalCheckOutRemote.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC0364a f27199a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f27200b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f27201c;

    /* compiled from: PersonalCheckOutRemote.kt */
    @Metadata
    /* renamed from: p8.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0364a {
        @o("{region}/api/native-app/v5/{locale}/baskets/personal-checkout/mine/l3s")
        @NotNull
        p<st.d<PersonalCheckoutBasketResponse>> a(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @ut.a @NotNull PersonalCheckoutBasketRequest personalCheckoutBasketRequest);
    }

    public a(@NotNull InterfaceC0364a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f27199a = api;
        this.f27200b = apiParameter;
        this.f27201c = handler;
    }
}
