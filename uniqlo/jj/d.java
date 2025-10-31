package jj;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import com.uniqlo.ja.catalogue.App;
import com.uniqlo.ja.catalogue.view.mobile.product.styling.StylingDetailActivity;
import com.uniqlo.ja.catalogue.view.mobile.startup.StartupActivity;
import hj.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppInjector.kt */
/* loaded from: classes2.dex */
public final class d extends ms.j implements Function2<Activity, Bundle, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ App f18287a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(App app) {
        super(2);
        this.f18287a = app;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(Activity activity, Bundle bundle) {
        String name;
        String str;
        Activity activity2 = activity;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        boolean z10 = false;
        if ((activity2 instanceof ie0) || (activity2 instanceof kp.a) || (activity2 instanceof j9.c)) {
            if (activity2 != 0) {
                ComponentCallbacks2 application = activity2.getApplication();
                if (application instanceof kp.a) {
                    aj.t.T(activity2, (kp.a) application);
                } else {
                    throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), kp.a.class.getCanonicalName()));
                }
            } else {
                throw new NullPointerException("activity");
            }
        }
        boolean z11 = activity2 instanceof je0;
        App app = this.f18287a;
        if (z11) {
            hj.a d5 = app.d();
            Intrinsics.checkNotNullParameter(activity2, "activity");
            if (activity2 instanceof StylingDetailActivity) {
                StylingDetailActivity stylingDetailActivity = (StylingDetailActivity) activity2;
                int i10 = a.b.f15941a[stylingDetailActivity.f11030c.ordinal()];
                String str2 = stylingDetailActivity.f11029b;
                if (i10 != 1) {
                    if (i10 == 2) {
                        name = a0.a.k("/stylehint/", str2);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    name = a0.a.k("/stylingbook/", str2);
                }
            } else {
                name = activity2.getClass().getName();
                Integer num = hj.a.f15899e.get(name);
                if (num != null) {
                    str = activity2.getString(num.intValue());
                } else {
                    str = null;
                }
                if (str != null) {
                    name = str;
                }
            }
            d5.d(name, null);
            hj.j.h(app.e(), activity2);
        }
        if ((activity2 instanceof j9.d) && ((j9.d) activity2).b()) {
            hj.j.h(app.e(), activity2);
        }
        if (activity2 instanceof r7.b) {
            hj.d dVar = app.f10626p;
            if (dVar != null) {
                dVar.b((r7.b) activity2);
            } else {
                Intrinsics.k("certonaDataCollectionManager");
                throw null;
            }
        }
        if (activity2 instanceof StartupActivity) {
            if (app.f10622d != null) {
                z10 = true;
            }
            if (z10) {
                app.f().X3();
            }
        }
        if (activity2 instanceof androidx.fragment.app.v) {
            ((androidx.fragment.app.v) activity2).getSupportFragmentManager().U(new an.s0(new a(activity2), new b(app), new c(app), null, 32505), true);
        }
        return Unit.f21786a;
    }
}
