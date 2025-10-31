package fo;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.zc;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class j2 extends hp.a<zc> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14110d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f14111e;

    /* renamed from: f, reason: collision with root package name */
    public zc f14112f;

    /* renamed from: g, reason: collision with root package name */
    public xl.v0 f14113g;

    public j2(@NotNull wl.i1 productViewModel, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f14110d = productViewModel;
        this.f14111e = imageRatio;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_recommendation;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof j2) {
            xl.v0 v0Var = ((j2) other).f14113g;
            if (v0Var != null) {
                xl.v0 v0Var2 = this.f14113g;
                if (v0Var2 != null) {
                    if (Intrinsics.a(v0Var, v0Var2)) {
                        return true;
                    }
                } else {
                    Intrinsics.k("recommendationItem");
                    throw null;
                }
            } else {
                Intrinsics.k("recommendationItem");
                throw null;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof j2;
    }

    @Override // hp.a
    public final void w(zc zcVar, int i10) {
        zc viewBinding = zcVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f14110d);
        gp.e eVar = new gp.e();
        RecyclerView recyclerView = viewBinding.D;
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0));
        recyclerView.setAdapter(eVar);
        this.f14112f = viewBinding;
    }

    public final void y(@NotNull xl.v0 recommendationBusinessModel) {
        boolean z10;
        boolean z11;
        gp.e eVar;
        boolean z12;
        Intrinsics.checkNotNullParameter(recommendationBusinessModel, "recommendationBusinessModel");
        this.f14113g = recommendationBusinessModel;
        zc zcVar = this.f14112f;
        if (zcVar == null) {
            return;
        }
        if (recommendationBusinessModel != null) {
            boolean z13 = true;
            if (recommendationBusinessModel.f36153a > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            zcVar.r0(Boolean.valueOf(z10));
            zc zcVar2 = this.f14112f;
            if (zcVar2 != null) {
                xl.v0 v0Var = this.f14113g;
                if (v0Var != null) {
                    Boolean bool = v0Var.f36156d;
                    if (bool != null) {
                        z11 = bool.booleanValue();
                    } else {
                        z11 = false;
                    }
                    zcVar2.q0(this.f14110d.T0(z11));
                    zc zcVar3 = this.f14112f;
                    if (zcVar3 != null) {
                        xl.v0 v0Var2 = this.f14113g;
                        if (v0Var2 != null) {
                            if (v0Var2.f36153a <= 3) {
                                z13 = false;
                            }
                            zcVar3.p0(Boolean.valueOf(z13));
                            zc zcVar4 = this.f14112f;
                            if (zcVar4 != null) {
                                xl.v0 v0Var3 = this.f14113g;
                                if (v0Var3 != null) {
                                    Boolean bool2 = v0Var3.f36156d;
                                    if (bool2 == null) {
                                        bool2 = Boolean.FALSE;
                                    }
                                    zcVar4.n0(bool2);
                                    xl.v0 v0Var4 = this.f14113g;
                                    if (v0Var4 != null) {
                                        int min = Integer.min(v0Var4.f36153a, 10);
                                        zc zcVar5 = this.f14112f;
                                        if (zcVar5 != null) {
                                            zcVar5.D.setItemViewCacheSize(min);
                                            zc zcVar6 = this.f14112f;
                                            if (zcVar6 != null) {
                                                RecyclerView.f adapter = zcVar6.D.getAdapter();
                                                if (adapter instanceof gp.e) {
                                                    eVar = (gp.e) adapter;
                                                } else {
                                                    eVar = null;
                                                }
                                                if (eVar != null) {
                                                    eVar.F();
                                                    xl.v0 v0Var5 = this.f14113g;
                                                    if (v0Var5 != null) {
                                                        List<xl.p> I = zr.z.I(v0Var5.f36155c, min);
                                                        ArrayList arrayList = new ArrayList(zr.q.i(I));
                                                        for (xl.p pVar : I) {
                                                            wl.i1 i1Var = this.f14110d;
                                                            xl.v0 v0Var6 = this.f14113g;
                                                            if (v0Var6 != null) {
                                                                Boolean bool3 = v0Var6.f36156d;
                                                                if (bool3 != null) {
                                                                    z12 = bool3.booleanValue();
                                                                } else {
                                                                    z12 = false;
                                                                }
                                                                arrayList.add(new z2(i1Var, pVar, false, z12, this.f14111e, 4));
                                                            } else {
                                                                Intrinsics.k("recommendationItem");
                                                                throw null;
                                                            }
                                                        }
                                                        eVar.L(arrayList);
                                                        return;
                                                    }
                                                    Intrinsics.k("recommendationItem");
                                                    throw null;
                                                }
                                                return;
                                            }
                                            Intrinsics.k("binding");
                                            throw null;
                                        }
                                        Intrinsics.k("binding");
                                        throw null;
                                    }
                                    Intrinsics.k("recommendationItem");
                                    throw null;
                                }
                                Intrinsics.k("recommendationItem");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("recommendationItem");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("recommendationItem");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("recommendationItem");
        throw null;
    }
}
