package zn;

import an.o1;
import android.os.Build;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.NewOnboardingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: NewOnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewOnboardingActivity f39127a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(NewOnboardingActivity newOnboardingActivity) {
        super(1);
        this.f39127a = newOnboardingActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        int i10 = Build.VERSION.SDK_INT;
        NewOnboardingActivity newOnboardingActivity = this.f39127a;
        if (i10 >= 33) {
            newOnboardingActivity.f10998q.a(new String[]{"android.permission.POST_NOTIFICATIONS"});
        } else {
            newOnboardingActivity.u().z();
        }
        return Unit.f21786a;
    }
}
