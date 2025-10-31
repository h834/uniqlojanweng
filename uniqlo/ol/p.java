package ol;

import an.a0;
import an.i1;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;

/* compiled from: OnboardingUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class p extends gk.a implements o {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w f26669g;

    @NotNull
    public final q8.b h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final a0 f26670i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull w commonPreferencesDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull a0 featureFlagsConfiguration) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f26669g = commonPreferencesDataManager;
        this.h = accountPreferencesDataManager;
        this.f26670i = featureFlagsConfiguration;
    }

    @Override // ol.o
    @NotNull
    public final wq.j<Boolean> c() {
        return this.h.c();
    }

    @Override // ol.o
    @NotNull
    public final ir.m n1() {
        List list;
        List list2;
        List list3;
        a0 a0Var = this.f26670i;
        if (a0Var.z0()) {
            if (Intrinsics.a(Locale.getDefault().getLanguage(), Locale.CANADA_FRENCH.getLanguage())) {
                m.Companion.getClass();
                list3 = m.NativeCAOnboarding;
            } else {
                m.Companion.getClass();
                list3 = m.allGlobalOnboardings;
            }
            return wq.p.f(list3);
        }
        if (a0Var.B0()) {
            m.Companion.getClass();
            list2 = m.allPlstOnboadings;
            ir.m f10 = wq.p.f(list2);
            Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
            return f10;
        }
        m.Companion.getClass();
        list = m.allOnboardings;
        ir.m f11 = wq.p.f(list);
        Intrinsics.checkNotNullExpressionValue(f11, "just(...)");
        return f11;
    }

    @Override // ol.o
    public final void w0() {
        xq.b m4 = this.f26669g.I0().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }
}
