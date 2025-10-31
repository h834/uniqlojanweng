package h9;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayRemoteConfig.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ah.d f15643a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, Object> f15644b;

    public e(@NotNull ah.d remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.f15643a = remoteConfig;
        Map<String, Object> f10 = zr.l0.f(new Pair("pay_maintenance_enabled", Boolean.FALSE), new Pair("promotionCode", "UQPayTest"), new Pair("uniqlopay_dpay_registration_enabled", Boolean.TRUE));
        this.f15644b = f10;
        remoteConfig.i(f10);
    }
}
