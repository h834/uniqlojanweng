package r7;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.f;
import ut.t;

/* compiled from: CertonaRemote.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f29126a;

    /* compiled from: CertonaRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @f("/ws/r2/resonance.aspx")
        rt.b<Void> a(@t("appid") @NotNull String str, @t("trackingid") @NotNull String str2, @t("url") @NotNull String str3, @t("customerid") @NotNull String str4, @t("event") String str5, @t("itemid") String str6);
    }

    public c(@NotNull a api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.f29126a = api;
    }
}
