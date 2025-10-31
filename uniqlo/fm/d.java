package fm;

import an.s1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RegionSettingViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f14014p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<s1> f14015q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull a regionSettingUseCase) {
        super(regionSettingUseCase);
        Intrinsics.checkNotNullParameter(regionSettingUseCase, "regionSettingUseCase");
        this.f14014p = regionSettingUseCase;
        this.f14015q = androidx.activity.b.l("create(...)");
    }
}
