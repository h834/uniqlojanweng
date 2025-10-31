package zn;

import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class m extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f39161a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OnboardingActivity f39162b;

    public m(h1.n nVar, OnboardingActivity onboardingActivity) {
        this.f39161a = nVar;
        this.f39162b = onboardingActivity;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.n) {
            if (((h1.n) sender).f15069b) {
                hj.j jVar = this.f39162b.f11008f;
                if (jVar != null) {
                    jVar.s("uniqlo_app");
                    return;
                } else {
                    Intrinsics.k("firebaseAnalyticsManager");
                    throw null;
                }
            }
            return;
        }
        StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f39161a);
        throw new IllegalStateException(o10.toString());
    }
}
