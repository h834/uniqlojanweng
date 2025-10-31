package jj;

import android.app.Application;
import androidx.fragment.app.Fragment;
import com.uniqlo.ja.catalogue.App;
import com.uniqlo.ja.catalogue.optout.view.mobile.withdrawn.WithdrawnActivity;
import com.uniqlo.ja.catalogue.view.mobile.forceupdate.ForceUpdateActivity;
import com.uniqlo.ja.catalogue.view.mobile.maintenance.MaintenanceModeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppInjector.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function2<androidx.fragment.app.h0, Fragment, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ App f18217a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(App app) {
        super(2);
        this.f18217a = app;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(androidx.fragment.app.h0 h0Var, Fragment fragment) {
        androidx.fragment.app.v s10;
        Fragment fragment2 = fragment;
        Intrinsics.checkNotNullParameter(h0Var, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        boolean z10 = fragment2 instanceof je0;
        Application application = null;
        App app = this.f18217a;
        if (z10) {
            je0 je0Var = (je0) fragment2;
            if (je0Var.b()) {
                hj.j.i(app.e(), fragment2, je0Var.m(), je0Var.n(), 18);
                if (!(fragment2.s() instanceof MaintenanceModeActivity) && !(fragment2.s() instanceof ForceUpdateActivity) && !(fragment2.s() instanceof WithdrawnActivity)) {
                    s10 = fragment2.s();
                    if (s10 != null) {
                        application = s10.getApplication();
                    }
                    Intrinsics.d(application, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.App");
                    ((App) application).f().x();
                }
                return Unit.f21786a;
            }
        }
        if ((fragment2 instanceof j9.d) && ((j9.d) fragment2).b()) {
            hj.j.i(app.e(), fragment2, null, null, 30);
        }
        if (!(fragment2.s() instanceof MaintenanceModeActivity)) {
            s10 = fragment2.s();
            if (s10 != null) {
            }
            Intrinsics.d(application, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.App");
            ((App) application).f().x();
        }
        return Unit.f21786a;
    }
}
