package mo;

import com.uniqlo.sg.catalogue.R;
import ij.da;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccordionTitleItem.kt */
/* loaded from: classes2.dex */
public final class a extends hp.a<da> implements gp.c {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f23347g = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f23348d;

    /* renamed from: e, reason: collision with root package name */
    public gp.b f23349e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final h1.n f23350f;

    public a(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f23348d = title;
        this.f23350f = new h1.n(false);
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_about_title;
    }

    @Override // gp.c
    public final void j(@NotNull gp.b expandableGroup) {
        Intrinsics.checkNotNullParameter(expandableGroup, "expandableGroup");
        this.f23349e = expandableGroup;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof a) && Intrinsics.a(((a) other).f23348d, this.f23348d)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0.f14952b == true) goto L8;
     */
    @Override // hp.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(da daVar, int i10) {
        boolean z10;
        da viewBinding = daVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        h1.n nVar = this.f23350f;
        gp.b bVar = this.f23349e;
        if (bVar != null) {
            z10 = true;
        }
        z10 = false;
        lj.g.c(nVar, z10);
        viewBinding.o0(this.f23348d);
        viewBinding.n0(nVar);
        viewBinding.f15082e.setOnClickListener(new f4.d(this, 11));
        viewBinding.H();
    }
}
