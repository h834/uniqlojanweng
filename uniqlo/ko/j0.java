package ko;

import an.i1;
import android.os.Bundle;
import androidx.fragment.app.a1;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ko.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zl.k3;

/* compiled from: RankingListTabFragment.kt */
/* loaded from: classes2.dex */
public final class j0 extends ms.j implements Function1<List<? extends gk.n>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f21679a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(f0 f0Var) {
        super(1);
        this.f21679a = f0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends gk.n> list) {
        boolean z10;
        boolean z11;
        Integer num;
        List<? extends gk.n> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        f0.a aVar = f0.E0;
        f0 fragment = this.f21679a;
        fragment.getClass();
        List<? extends gk.n> list2 = it;
        boolean z12 = true;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((gk.n) it2.next()).h == o.a.ACCESS_RESTRICTION) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    z11 = true;
                    break;
                }
            }
        }
        z11 = false;
        if (z11) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Bundle bundle = new Bundle();
            androidx.fragment.app.h0 t7 = fragment.t();
            if (t7 == null) {
                t7 = null;
            }
            if (t7 != null) {
                a1 A = fragment.A();
                bundle.putInt("title", R.string.text_app_error_excessive_access_dialog_title);
                k3 k3Var = fragment.f21561v0;
                if (k3Var != null) {
                    String message = k3Var.A.a();
                    if (message.length() != 0) {
                        z12 = false;
                    }
                    if (z12) {
                        message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                        Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                    }
                    Intrinsics.checkNotNullParameter(message, "message");
                    bundle.putString("message_string", message);
                    bundle.putBoolean("should_dismiss_on_touched_outside", false);
                    t7.c0("positive_listener", A, new a1.d(new k0(fragment), 7));
                    bundle.putInt("positive_label", R.string.text_ok);
                    e9.a aVar2 = new e9.a();
                    aVar2.k0(bundle);
                    aVar2.z0(fragment.t(), "");
                } else {
                    Intrinsics.k("tabListVm");
                    throw null;
                }
            } else {
                throw new IllegalStateException("Required value was null.");
            }
        } else {
            gk.n nVar = (gk.n) zr.z.v(it);
            if (nVar != null) {
                num = nVar.f14836b;
            } else {
                num = null;
            }
            if (num != null) {
                ViewPager viewPager = fragment.z0().G;
                Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
                i1 i1Var = fragment.f21558s0;
                if (i1Var != null) {
                    lj.o.h(fragment, nVar, viewPager, i1Var, new l0(fragment), null, 0, 240);
                } else {
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
            }
        }
        return Unit.f21786a;
    }
}
