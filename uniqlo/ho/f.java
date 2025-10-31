package ho;

import a2.p;
import android.content.Context;
import androidx.fragment.app.v;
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

/* compiled from: QuantityBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class f extends k implements ie0 {

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f16114w0;

    /* renamed from: x0, reason: collision with root package name */
    public i1 f16115x0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final yr.d f16116y0 = yr.e.a(new d());

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final yr.d f16117z0 = yr.e.a(new b());

    @NotNull
    public final yr.d A0 = yr.e.a(new a());

    @NotNull
    public final yr.d B0 = yr.e.a(new c());

    /* compiled from: QuantityBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function0<Integer> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            i1 i1Var = f.this.f16115x0;
            if (i1Var != null) {
                Integer num = i1Var.f34553g3.f15070b;
                if (num == null) {
                    return null;
                }
                return Integer.valueOf(i1Var.f34581m2.indexOf(num));
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: QuantityBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function0<List<? extends String>> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            i1 i1Var = f.this.f16115x0;
            if (i1Var != null) {
                l lVar = i1Var.f34581m2;
                ArrayList arrayList = new ArrayList(q.i(lVar));
                Iterator<T> it = lVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf((Integer) it.next()));
                }
                return arrayList;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: QuantityBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function0<Integer> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(j0.a.getColor(f.this.g0(), R.color.secondary_teal));
        }
    }

    /* compiled from: QuantityBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String y10 = f.this.y(R.string.text_quantity);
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
        return (List) this.f16117z0.getValue();
    }

    @Override // ep.k
    public final int C0() {
        return ((Number) this.B0.getValue()).intValue();
    }

    @Override // ep.k
    @NotNull
    public final String D0() {
        return (String) this.f16116y0.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ep.k
    public final void E0(int i10) {
        i1 i1Var = this.f16115x0;
        if (i1Var != null) {
            i1Var.f34553g3.s(i1Var.f34581m2.get(i10));
            s0();
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f16114w0;
        if (bVar != null) {
            v f02 = f0();
            this.f16115x0 = (i1) p.e(f02, "requireActivity(...)", f02, bVar, i1.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }
}
