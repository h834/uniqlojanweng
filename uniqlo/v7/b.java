package v7;

import com.fastretailing.data.collection.entity.BackInStock;
import com.fastretailing.data.collection.entity.CollectionProductsIdsV2;
import com.fastretailing.data.collection.entity.FavoritesResult;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.favorites.entity.FavoriteAllResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import st.d;
import ut.f;
import ut.o;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: CollectionRemoteV2.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f33048a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f33049b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f33050c;

    /* compiled from: CollectionRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @o("{region}/api/native-app/v5/{locale}/favorites")
        @NotNull
        wq.b a(@s("region") @NotNull String str, @s("locale") String str2, @ut.a @NotNull List<CollectionProductsIdsV2> list, @t("httpFailure") boolean z10);

        @NotNull
        @f("{region}/api/native-app/v5/{locale}/favorites")
        p<d<SPAResponseT<FavoritesResult>>> b(@s("region") @NotNull String str, @s("locale") String str2, @t("limit") Integer num, @t("offset") Integer num2);

        @o("{region}/api/native-app/v5/{locale}/back-in-stock")
        @NotNull
        wq.b c(@s("region") @NotNull String str, @s("locale") String str2, @ut.a @NotNull BackInStock backInStock, @t("httpFailure") boolean z10);

        @NotNull
        @ut.b("{region}/api/native-app/v5/{locale}/favorites")
        wq.b d(@s("region") @NotNull String str, @s("locale") String str2, @t("ids") @NotNull String str3, @t("httpFailure") boolean z10);

        @NotNull
        @f("{region}/api/native-app/v5/{locale}/favorites/all")
        p<d<SPAResponseT<FavoriteAllResult>>> e(@s("region") @NotNull String str, @s("locale") @NotNull String str2);
    }

    public b(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f33048a = api;
        this.f33049b = apiParameter;
        this.f33050c = handler;
    }
}
