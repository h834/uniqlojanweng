package lj;

import an.i1;
import an.q1;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.lifecycle.k;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import java.util.ArrayList;
import java.util.List;
import jj.he0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentExt.kt */
/* loaded from: classes2.dex */
public final class o {

    /* compiled from: FragmentExt.kt */
    /* loaded from: classes2.dex */
    public static final class a extends androidx.activity.p {

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function0<Boolean> f22527d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Fragment f22528e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment, Function0 function0) {
            super(true);
            this.f22527d = function0;
            this.f22528e = fragment;
        }

        @Override // androidx.activity.p
        public final void a() {
            if (!this.f22527d.invoke().booleanValue()) {
                this.f2054a = false;
                Function0<Unit> function0 = this.f2056c;
                if (function0 != null) {
                    function0.invoke();
                }
                this.f22528e.f0().onBackPressed();
            }
        }
    }

    public static final Boolean a(@NotNull Fragment fragment, @NotNull String key) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = fragment.f3302i;
        if (bundle != null && bundle.containsKey(key)) {
            return Boolean.valueOf(bundle.getBoolean(key));
        }
        return null;
    }

    public static final wi.a b(@NotNull Fragment fragment) {
        int i10;
        String z10;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        String z11;
        he0 he0Var;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        ActivityManager activityManager = null;
        try {
            v0.h s10 = fragment.s();
            if (s10 instanceof he0) {
                he0Var = (he0) s10;
            } else {
                he0Var = null;
            }
            if (he0Var == null) {
                return null;
            }
            return he0Var.f();
        } catch (Exception e10) {
            String simpleName = fragment.f0().getClass().getSimpleName();
            k.b b9 = fragment.f0().getLifecycle().b();
            androidx.fragment.app.h0 h0Var = fragment.A;
            String str = "not found";
            if (h0Var == null) {
                z10 = "fragment manager is null";
            } else {
                ArrayList<androidx.fragment.app.a> arrayList = h0Var.f3421d;
                boolean z12 = false;
                if (arrayList != null) {
                    i10 = arrayList.size();
                } else {
                    i10 = 0;
                }
                IntRange c10 = kotlin.ranges.f.c(0, i10 - 1);
                ArrayList arrayList2 = new ArrayList(zr.q.i(c10));
                ss.b it = c10.iterator();
                while (it.f31349c) {
                    arrayList2.add(h0Var.y(h0Var.f3421d.get(it.nextInt()).getId()));
                }
                boolean isEmpty = arrayList2.isEmpty();
                List<Fragment> list = arrayList2;
                if (isEmpty) {
                    List<Fragment> E = h0Var.E();
                    Intrinsics.checkNotNullExpressionValue(E, "getFragments(...)");
                    list = E;
                }
                z10 = zr.z.z(zr.z.r(list), null, null, null, n.f22526a, 31);
                if (z10.length() == 0) {
                    z12 = true;
                }
                if (z12) {
                    z10 = "not found";
                }
            }
            Context g0 = fragment.g0();
            Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
            Object systemService = g0.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            }
            if (activityManager != null && (runningTasks = activityManager.getRunningTasks(10)) != null && (z11 = zr.z.z(runningTasks, null, null, null, m.f22525a, 31)) != null) {
                str = z11;
            }
            te.c.a().c(new IllegalStateException("activity class is " + simpleName + ", activity current lifecycle: " + b9 + ", fragment history: " + z10 + ", stack activities: " + str, e10));
            throw e10;
        }
    }

    public static final boolean c(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Context g0 = fragment.g0();
        Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
        return i.f(g0);
    }

    public static final boolean d(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Context g0 = fragment.g0();
        Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
        Intrinsics.checkNotNullParameter(g0, "<this>");
        Object systemService = g0.getSystemService("location");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled("gps");
    }

    public static final boolean e(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Context g0 = fragment.g0();
        Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
        return i.g(g0);
    }

    @NotNull
    public static final i.c f(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return (i.c) fragment.f0();
    }

    public static final void g(@NotNull Fragment fragment, @NotNull Function0<Boolean> action) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        fragment.f0().getOnBackPressedDispatcher().a(fragment, new a(fragment, action));
    }

    public static void h(Fragment fragment, gk.n errorData, View view, i1 observer, Function0 action, Function0 dismissAction, int i10, int i11) {
        String str;
        androidx.lifecycle.t tVar;
        Integer num;
        if ((i11 & 16) != 0) {
            dismissAction = q.f22531a;
        }
        if ((i11 & 32) != 0) {
            i10 = 0;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        Resources resources = fragment.x();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        errorData.getClass();
        Intrinsics.checkNotNullParameter(resources, "resources");
        Integer num2 = errorData.f14836b;
        if (num2 != null) {
            num2.intValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(resources.getString(num2.intValue(), errorData.f14837c));
            if (errorData.f14841g) {
                sb2.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
                o.b bVar = errorData.f14840f;
                sb2.append(bVar.b() + ": " + bVar.a());
            }
            str = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        if (str != null) {
            Snackbar i12 = Snackbar.i(view, str, -2);
            Intrinsics.checkNotNullExpressionValue(i12, "make(...)");
            boolean z10 = errorData.f14835a;
            BaseTransientBottomBar.f fVar = i12.f9442i;
            if (z10 && (num = errorData.f14838d) != null) {
                Intrinsics.checkNotNullParameter(i12, "<this>");
                ((TextView) fVar.findViewById(R.id.snackbar_action)).setAllCaps(false);
                i12.j(num.intValue(), new l(0, action));
            } else {
                Intrinsics.checkNotNullParameter(i12, "<this>");
                ((TextView) fVar.findViewById(R.id.snackbar_action)).setAllCaps(false);
                i12.j(R.string.text_ok, new f4.g(i12, 8));
            }
            h0 h0Var = new h0(observer, new s(errorData, action, i12));
            if (fragment.O == null) {
                tVar = fragment.W;
            } else {
                a1 A = fragment.A();
                A.b();
                tVar = A.f3345d;
            }
            Intrinsics.c(tVar);
            tVar.a(h0Var);
            r rVar = new r(h0Var, tVar, dismissAction);
            if (i12.f9452s == null) {
                i12.f9452s = new ArrayList();
            }
            i12.f9452s.add(rVar);
            q1.a(i12, i10);
            i12.l();
        }
    }

    public static void i(Fragment fragment, gk.n errorData, View view, rj.a viewModel, i1 observer, int i10, boolean z10, int i11) {
        if ((i11 & 16) != 0) {
            i10 = 0;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(observer, "observer");
        h(fragment, errorData, view, observer, new p(viewModel), null, i10, 144);
    }
}
