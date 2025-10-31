package x8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.StoreArea;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;

/* compiled from: StoreRemoteV2.kt */
/* loaded from: classes.dex */
public final class p implements m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f35207a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f35208b;

    /* compiled from: StoreRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/stores/{storeId}")
        wq.p<SPAResponseT<Store>> a(@s("region") @NotNull String str, @s("locale") String str2, @s("storeId") @NotNull String str3, @t("includeClosed") String str4);

        @ut.k({"Cache-Control: max-age=10000"})
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/stores/areas")
        wq.p<StoreArea> b(@s("region") @NotNull String str, @s("locale") String str2, @t("httpFailure") boolean z10);
    }

    public p(@NotNull a api, @NotNull w7.b apiParameter) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f35207a = api;
        this.f35208b = apiParameter;
    }

    @Override // x8.m
    @NotNull
    public final ir.h a(@NotNull String g1ImsStoreId6, boolean z10) {
        String str;
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        w7.b bVar = this.f35208b;
        String B0 = bVar.B0();
        String locale = bVar.getLocale();
        if (z10) {
            str = "true";
        } else {
            str = "false";
        }
        wq.p<SPAResponseT<Store>> a10 = this.f35207a.a(B0, locale, g1ImsStoreId6, str);
        q qVar = new q(this);
        a10.getClass();
        ir.h hVar = new ir.h(a10, qVar);
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return hVar;
    }

    @Override // x8.m
    @NotNull
    public final wq.p<StoreArea> b() {
        w7.b bVar = this.f35208b;
        return this.f35207a.b(bVar.B0(), bVar.getLocale(), true);
    }
}
