package zl;

import android.app.Application;
import com.google.android.gms.common.api.a;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTabListViewModel.kt */
/* loaded from: classes2.dex */
public final class k3 extends rj.d {

    @NotNull
    public final vk.b A;

    @NotNull
    public final tr.b<gk.n> B;

    @NotNull
    public final tr.b<an.o1> C;

    @NotNull
    public final LinkedHashMap D;

    @NotNull
    public final tr.a<Integer> E;

    @NotNull
    public final h1.o<String> F;

    @NotNull
    public final tr.b<an.o1> G;

    @NotNull
    public final tr.b<an.o1> H;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final Application f38719x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final g2 f38720y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final an.a0 f38721z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(@NotNull Application application, @NotNull g2 productTabUseCase, @NotNull an.a0 featureFlagsConfiguration, @NotNull vk.b iqUseCase, @NotNull hj.j firebaseAnalyticsManager) {
        super(productTabUseCase, iqUseCase);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(productTabUseCase, "productTabUseCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(iqUseCase, "iqUseCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        this.f38719x = application;
        this.f38720y = productTabUseCase;
        this.f38721z = featureFlagsConfiguration;
        this.A = iqUseCase;
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = new LinkedHashMap();
        tr.a<Integer> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.E = D;
        this.F = new h1.o<>("");
        this.G = androidx.activity.b.l("create(...)");
        this.H = androidx.activity.b.l("create(...)");
    }

    @NotNull
    public final hr.s G() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tr.b<gk.n> bVar = this.B;
        bVar.getClass();
        kr.b bVar2 = sr.a.f31336b;
        yq.l asSupplier = nr.b.asSupplier();
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar2, "scheduler is null");
        Objects.requireNonNull(asSupplier, "bufferSupplier is null");
        ar.b.a(a.e.API_PRIORITY_OTHER, "count");
        hr.s sVar = new hr.s(new hr.e(bVar, timeUnit, bVar2, asSupplier), h9.b0.f15635b);
        Intrinsics.checkNotNullExpressionValue(sVar, "filter(...)");
        return sVar;
    }
}
