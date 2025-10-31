package h9;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DocomoRemote.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f15636a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.a f15637b;

    /* compiled from: DocomoRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @ut.o("/token")
        @NotNull
        wq.p<st.d<k9.o>> a(@NotNull @ut.j Map<String, String> map, @ut.t("grant_type") @NotNull String str, @ut.t("code") @NotNull String str2, @ut.t("redirect_uri") @NotNull String str3);
    }

    public c(@NotNull a api, @NotNull w7.a apiErrorHandler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        this.f15636a = api;
        this.f15637b = apiErrorHandler;
    }
}
