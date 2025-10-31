package uj;

import an.o1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationSettingViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final hj.j f32647p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final k f32648q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final h1.n f32649r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f32650s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f32651t;

    @NotNull
    public final h1.m<Integer, Boolean> u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull hj.j firebaseAnalyticsManager, @NotNull k notificationSettingsUseCase) {
        super(notificationSettingsUseCase);
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(notificationSettingsUseCase, "notificationSettingsUseCase");
        this.f32647p = firebaseAnalyticsManager;
        this.f32648q = notificationSettingsUseCase;
        this.f32649r = new h1.n(true);
        this.f32650s = androidx.activity.b.l("create(...)");
        this.f32651t = androidx.activity.b.l("create(...)");
        this.u = new h1.m<>();
    }

    public static int x(int i10) {
        if (i10 == f.MESSAGE.getDeliverySegmentId()) {
            return 1;
        }
        if (i10 == f.NEWS.getDeliverySegmentId()) {
            return 2;
        }
        return 3;
    }
}
