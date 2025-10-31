package ho;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import ep.k;
import h1.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import wl.i1;
import zr.q;

/* compiled from: AlterationLengthBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends k implements ie0 {

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f16069w0;

    /* renamed from: x0, reason: collision with root package name */
    public i1 f16070x0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final yr.d f16071y0 = yr.e.a(new d());

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final yr.d f16072z0 = yr.e.a(new b());

    @NotNull
    public final yr.d A0 = yr.e.a(new C0217a());

    @NotNull
    public final yr.d B0 = yr.e.a(new c());

    /* compiled from: AlterationLengthBottomSheetDialog.kt */
    /* renamed from: ho.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0217a extends j implements Function0<Integer> {
        public C0217a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            i1 i1Var = a.this.f16070x0;
            if (i1Var != null) {
                String str = i1Var.f34638y1.f15070b;
                if (str == null) {
                    return null;
                }
                return Integer.valueOf(i1Var.t1.indexOf(str));
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: AlterationLengthBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function0<List<? extends String>> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            a aVar = a.this;
            i1 i1Var = aVar.f16070x0;
            if (i1Var != null) {
                l lVar = i1Var.t1;
                ArrayList arrayList = new ArrayList(q.i(lVar));
                Iterator<T> it = lVar.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    i1 i1Var2 = aVar.f16070x0;
                    if (i1Var2 != null) {
                        arrayList.add(str + ((Object) i1Var2.f34644z1.f15070b));
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                return arrayList;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: AlterationLengthBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function0<Integer> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(j0.a.getColor(a.this.g0(), R.color.primary_black));
        }
    }

    /* compiled from: AlterationLengthBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String y10 = a.this.y(R.string.text_alteration_details);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            return y10;
        }
    }

    @Override // ep.k
    public final Integer A0() {
        return (Integer) this.A0.getValue();
    }

    @Override // ep.k
    @NotNull
    public final List<String> B0() {
        return (List) this.f16072z0.getValue();
    }

    @Override // ep.k
    public final int C0() {
        return ((Number) this.B0.getValue()).intValue();
    }

    @Override // ep.k
    @NotNull
    public final String D0() {
        return (String) this.f16071y0.getValue();
    }

    @Override // ep.k
    public final void E0(int i10) {
        i1 i1Var = this.f16070x0;
        if (i1Var != null) {
            i1Var.E1(Integer.valueOf(i10));
            s0();
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f16069w0;
        if (bVar != null) {
            Fragment fragment2 = this.D;
            if (fragment2 != null) {
                fragment = fragment2.h0();
            } else {
                fragment = this;
            }
            this.f16070x0 = (i1) new r0(fragment, bVar).a(i1.class);
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }
}
