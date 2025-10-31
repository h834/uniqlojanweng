package mo;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.sg.catalogue.R;
import ek.g1;
import ij.as;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ProductCollectionLayout.kt */
/* loaded from: classes2.dex */
public final class f0 extends hp.a<as> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Context f23372d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23373e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final g1 f23374f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f23375g;
    public as h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f23376i;

    public f0(@NotNull Context context, @NotNull m1 viewModel, @NotNull g1 items, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f23372d = context;
        this.f23373e = viewModel;
        this.f23374f = items;
        this.f23375g = imageRatio;
        this.f23376i = new gp.e<>();
    }

    @Override // gp.i
    public final int e() {
        return R.layout.layout_product_collection_layout_data;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h;
    }

    @Override // hp.a
    public final void w(as asVar, int i10) {
        boolean z10;
        as viewBinding = asVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(viewBinding, "<set-?>");
        this.h = viewBinding;
        viewBinding.o0(this.f23373e);
        g1 g1Var = this.f23374f;
        CmsContentVariantType cmsContentVariantType = g1Var.f13072d;
        CmsContentVariantType cmsContentVariantType2 = CmsContentVariantType.SETUP;
        if (cmsContentVariantType != cmsContentVariantType2) {
            z10 = true;
        } else {
            z10 = false;
        }
        viewBinding.n0(Boolean.valueOf(z10));
        as asVar2 = this.h;
        if (asVar2 != null) {
            CmsContentVariantType cmsContentVariantType3 = g1Var.f13072d;
            RecyclerView recyclerView = asVar2.C;
            if (cmsContentVariantType3 == cmsContentVariantType2) {
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(0));
            } else {
                recyclerView.getContext();
                recyclerView.setLayoutManager(new GridLayoutManager(1));
            }
            recyclerView.setAdapter(this.f23376i);
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
