package kl;

import an.o1;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageListViewModel.kt */
/* loaded from: classes2.dex */
public final class g extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final kl.a f21445p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final rk.l f21446q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final hj.a f21447r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final hj.j f21448s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f21449t;

    @NotNull
    public final tr.b<o1> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f21450v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.n f21451w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final h1.n f21452x;

    /* compiled from: MessageListViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21453a;

        static {
            int[] iArr = new int[ll.e.values().length];
            try {
                iArr[ll.e.WHATS_NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ll.e.FOR_YOU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ll.e.ORDER_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21453a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull kl.a useCase, @NotNull rk.l homeUseCase, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(homeUseCase, "homeUseCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        this.f21445p = useCase;
        this.f21446q = homeUseCase;
        this.f21447r = analyticsManager;
        this.f21448s = firebaseAnalyticsManager;
        this.f21449t = new LinkedHashMap();
        this.u = androidx.activity.b.l("create(...)");
        this.f21450v = androidx.activity.b.l("create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        this.f21451w = new h1.n(false);
        this.f21452x = new h1.n(false);
    }
}
