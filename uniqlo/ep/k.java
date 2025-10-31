package ep;

import android.app.Dialog;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import i2.y;
import ij.bf;
import ij.hk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectableBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class k extends com.google.android.material.bottomsheet.c {

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f13356v0 = 0;

    /* compiled from: SelectableBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<bf> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f13357d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f13358e;

        /* renamed from: f, reason: collision with root package name */
        public final int f13359f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f13360g;

        public a(boolean z10, boolean z11, @NotNull String title, int i10) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.f13357d = title;
            this.f13358e = z10;
            this.f13359f = i10;
            this.f13360g = z11;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_selectable_bottom_sheet;
        }

        @Override // hp.a
        public final void w(bf bfVar, int i10) {
            bf viewBinding = bfVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.C.setChecked(this.f13358e);
            viewBinding.o0(this.f13357d);
            viewBinding.p0(Integer.valueOf(this.f13359f));
            viewBinding.n0(Boolean.valueOf(this.f13360g));
        }
    }

    public abstract Integer A0();

    @NotNull
    public abstract List<String> B0();

    public abstract int C0();

    @NotNull
    public abstract String D0();

    public abstract void E0(int i10);

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = hk.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        hk hkVar = (hk) v.Y(from, R.layout.dialog_selectable_bottom_sheet, null, false, null);
        Intrinsics.checkNotNullExpressionValue(hkVar, "inflate(...)");
        hkVar.n0(D0());
        gp.e eVar = new gp.e();
        RecyclerView recyclerView = hkVar.C;
        recyclerView.setAdapter(eVar);
        int size = B0().size() - 1;
        int i12 = 0;
        for (Object obj : B0()) {
            int i13 = i12 + 1;
            if (i12 >= 0) {
                String str = (String) obj;
                Integer A0 = A0();
                if (A0 != null && A0.intValue() == i12) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                int C0 = C0();
                if (size == i12) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                eVar.D(new a(z10, z11, str, C0));
                i12 = i13;
            } else {
                zr.p.h();
                throw null;
            }
        }
        eVar.f14956e = new y(8, this, eVar);
        u();
        recyclerView.setLayoutManager(new GridLayoutManager(g0().getResources().getInteger(R.integer.product_sort_column_num)));
        dialog.setContentView(hkVar.f15082e);
    }
}
