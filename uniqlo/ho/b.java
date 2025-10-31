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
import xl.v;
import zr.q;

/* compiled from: AlterationTypeBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends k implements ie0 {

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f16077w0;

    /* renamed from: x0, reason: collision with root package name */
    public i1 f16078x0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final yr.d f16079y0 = yr.e.a(new d());

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final yr.d f16080z0 = yr.e.a(new C0218b());

    @NotNull
    public final yr.d A0 = yr.e.a(new c());

    @NotNull
    public final yr.d B0 = yr.e.a(new a());

    /* compiled from: AlterationTypeBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function0<Integer> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            i1 i1Var = b.this.f16078x0;
            if (i1Var != null) {
                v vVar = i1Var.f34632x1.f15070b;
                if (vVar == null) {
                    return null;
                }
                return Integer.valueOf(i1Var.f34608s1.indexOf(vVar));
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: AlterationTypeBottomSheetDialog.kt */
    /* renamed from: ho.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0218b extends j implements Function0<List<? extends String>> {
        public C0218b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            i1 i1Var = b.this.f16078x0;
            if (i1Var != null) {
                l lVar = i1Var.f34608s1;
                ArrayList arrayList = new ArrayList(q.i(lVar));
                Iterator<T> it = lVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(((v) it.next()).f36152f);
                }
                return arrayList;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: AlterationTypeBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function0<Integer> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(j0.a.getColor(b.this.g0(), R.color.primary_black));
        }
    }

    /* compiled from: AlterationTypeBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String y10 = b.this.y(R.string.text_alteration_details);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            return y10;
        }
    }

    @Override // ep.k
    public final Integer A0() {
        return (Integer) this.B0.getValue();
    }

    @Override // ep.k
    @NotNull
    public final List<String> B0() {
        return (List) this.f16080z0.getValue();
    }

    @Override // ep.k
    public final int C0() {
        return ((Number) this.A0.getValue()).intValue();
    }

    @Override // ep.k
    @NotNull
    public final String D0() {
        return (String) this.f16079y0.getValue();
    }

    @Override // ep.k
    public final void E0(int i10) {
        i1 i1Var = this.f16078x0;
        if (i1Var != null) {
            i1Var.F1(i10);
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
        r0.b bVar = this.f16077w0;
        if (bVar != null) {
            Fragment fragment2 = this.D;
            if (fragment2 != null) {
                fragment = fragment2.h0();
            } else {
                fragment = this;
            }
            this.f16078x0 = (i1) new r0(fragment, bVar).a(i1.class);
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }
}
