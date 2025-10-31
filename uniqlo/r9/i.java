package r9;

import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentOnboardingViewModel.kt */
/* loaded from: classes.dex */
public final class i extends g9.b {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f29530p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f29531q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f29532r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f29533s;

    /* renamed from: t, reason: collision with root package name */
    public int f29534t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f29535v;

    /* compiled from: PaymentOnboardingViewModel.kt */
    /* loaded from: classes.dex */
    public interface a extends Parcelable {
        void n(int i10);
    }

    /* compiled from: PaymentOnboardingViewModel.kt */
    /* loaded from: classes.dex */
    public interface b extends Parcelable {
        void A();
    }

    public i(@NotNull h9.q manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f29530p = manager;
        this.f29531q = androidx.activity.b.l("create(...)");
        this.f29532r = androidx.activity.b.l("create(...)");
        this.f29533s = androidx.activity.b.l("create(...)");
    }
}
