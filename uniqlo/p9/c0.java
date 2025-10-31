package p9;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardMenuBottomSheetDialog.kt */
@Metadata
/* loaded from: classes.dex */
public final class c0 extends com.google.android.material.bottomsheet.c implements j9.c {

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f27229v0;

    /* renamed from: w0, reason: collision with root package name */
    public t f27230w0;

    /* compiled from: CardMenuBottomSheetDialog.kt */
    /* loaded from: classes.dex */
    public static final class a extends RecyclerView.f<C0366a> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final t f27231d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final List<Integer> f27232e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final List<Integer> f27233f;

        /* compiled from: CardMenuBottomSheetDialog.kt */
        /* renamed from: p9.c0$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0366a extends RecyclerView.d0 {

            @NotNull
            public final i9.i0 u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0366a(@NotNull i9.i0 binding) {
                super(binding.f15082e);
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.u = binding;
            }
        }

        public a(@NotNull t cardListViewModel) {
            Intrinsics.checkNotNullParameter(cardListViewModel, "cardListViewModel");
            this.f27231d = cardListViewModel;
            this.f27232e = zr.o.b(Integer.valueOf(R.drawable.lib_payment_ic_store));
            this.f27233f = zr.o.b(Integer.valueOf(R.string.lib_payment_card_menu_store_list));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int m() {
            return this.f27232e.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void s(C0366a c0366a, int i10) {
            C0366a holder = c0366a;
            Intrinsics.checkNotNullParameter(holder, "holder");
            i9.i0 i0Var = holder.u;
            if (i10 == 0) {
                i0Var.f15082e.setOnClickListener(new f4.g(this, 1));
            }
            String title = i0Var.f15082e.getContext().getResources().getString(this.f27233f.get(i10).intValue());
            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            Drawable itemImage = i0Var.f15082e.getContext().getResources().getDrawable(this.f27232e.get(i10).intValue(), null);
            Intrinsics.checkNotNullExpressionValue(itemImage, "getDrawable(...)");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(itemImage, "itemImage");
            i0Var.p0(title);
            i0Var.o0(itemImage);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.d0 u(RecyclerView parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater from = LayoutInflater.from(parent.getContext());
            int i11 = i9.i0.H;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            i9.i0 i0Var = (i9.i0) h1.v.Y(from, R.layout.lib_payment_cell_card_option, parent, false, null);
            Intrinsics.checkNotNullExpressionValue(i0Var, "inflate(...)");
            return new C0366a(i0Var);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r0.b bVar = this.f27229v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f27230w0 = (t) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, t.class);
            LayoutInflater from = LayoutInflater.from(u());
            int i10 = i9.u0.F;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            i9.u0 u0Var = (i9.u0) h1.v.Y(from, R.layout.lib_payment_dialog_card_menu, viewGroup, false, null);
            Intrinsics.checkNotNullExpressionValue(u0Var, "inflate(...)");
            u0Var.n0(x().getString(R.string.text_help));
            RecyclerView menuList = u0Var.D;
            Intrinsics.checkNotNullExpressionValue(menuList, "menuList");
            t tVar = this.f27230w0;
            if (tVar != null) {
                menuList.setAdapter(new a(tVar));
                menuList.getContext();
                menuList.setLayoutManager(new GridLayoutManager(1));
                return u0Var.f15082e;
            }
            Intrinsics.k("parentViewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }
}
