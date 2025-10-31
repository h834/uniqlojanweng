package x8;

import com.fastretailing.data.store.entity.StoreArea;
import com.fastretailing.data.store.entity.StoreDetailV1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;

/* compiled from: StoreRemoteV1.kt */
/* loaded from: classes.dex */
public final class n implements m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f35202a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f35203b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.b f35204c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.a f35205d;

    /* compiled from: StoreRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @ut.k({"Cache-Control: max-age=10000"})
        @NotNull
        @ut.f("{brand}/{region}/stores/new-areas")
        wq.p<StoreArea> a(@NotNull @ut.j Map<String, String> map, @s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3);

        @NotNull
        @ut.f("{brand}/{region}/stores/new-details/{storeId}")
        wq.p<st.d<StoreDetailV1>> b(@NotNull @ut.j Map<String, String> map, @s("brand") @NotNull String str, @s("region") @NotNull String str2, @s("storeId") @NotNull String str3, @t("locale") String str4);
    }

    public n(@NotNull a api, @NotNull Map<String, String> dummyHeader, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(dummyHeader, "dummyHeader");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f35202a = api;
        this.f35203b = dummyHeader;
        this.f35204c = apiParameter;
        this.f35205d = handler;
    }

    @Override // x8.m
    @NotNull
    public final ir.h a(@NotNull String g1ImsStoreId6, boolean z10) {
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        a aVar = this.f35202a;
        Map<String, String> map = this.f35203b;
        w7.b bVar = this.f35204c;
        ir.h hVar = new ir.h(w7.s.d(aVar.b(map, bVar.a(), bVar.B0(), g1ImsStoreId6, bVar.getLocale()), this.f35205d), new o(this));
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return hVar;
    }

    @Override // x8.m
    @NotNull
    public final wq.p<StoreArea> b() {
        w7.b bVar = this.f35204c;
        return this.f35202a.a(this.f35203b, bVar.a(), bVar.B0(), bVar.getLocale());
    }
}
