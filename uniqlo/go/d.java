package go;

import a2.p;
import ag.x;
import an.o1;
import an.r;
import an.s;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.fastretailing.data.collection.entity.BackInStock;
import com.fastretailing.data.collection.entity.RegistrationItem;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import gk.n;
import h1.g;
import h1.v;
import hj.j;
import hr.l;
import ij.fk;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wl.e;

/* compiled from: BackInStockRegistrationDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class d extends gn.a<fk> implements ie0 {
    public static final /* synthetic */ int D0 = 0;
    public hj.a A0;
    public j B0;
    public r C0;

    /* renamed from: y0, reason: collision with root package name */
    public r0.b f14943y0;

    /* renamed from: z0, reason: collision with root package name */
    public e f14944z0;

    /* compiled from: BackInStockRegistrationDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static d a(@NotNull RegistrationItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            d dVar = new d();
            Bundle bundle = new Bundle(5);
            bundle.putString("l2id", item.getL2Id());
            bundle.putString("productId", item.getProductId());
            bundle.putString("colorCode", item.getColorCode());
            bundle.putString("sizeCode", item.getSizeCode());
            bundle.putString("pldCode", item.getPldCode());
            dVar.k0(bundle);
            return dVar;
        }
    }

    /* compiled from: BackInStockRegistrationDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            o1 it = o1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.f("Back in Stock registration succeeded.", new Object[0]);
            d dVar = d.this;
            hj.a aVar = dVar.A0;
            if (aVar != null) {
                hj.a.b(aVar, "Products", "Click_BackInStock_Completion", null, 0L, dVar.C0(), null, null, null, null, null, null, null, null, null, 131004);
                j jVar = dVar.B0;
                if (jVar != null) {
                    j.t(jVar, "Products", "Click_BackInStock_Completion", null, null, null, null, null, dVar.C0(), null, null, null, null, null, null, null, null, null, null, null, 1048316);
                    e eVar = dVar.f14944z0;
                    if (eVar != null) {
                        eVar.f34402r.c("");
                        dVar.s0();
                        return Unit.f21786a;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
            Intrinsics.k("analyticsManager");
            throw null;
        }
    }

    /* compiled from: BackInStockRegistrationDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<n, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(n nVar) {
            n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            d.this.s0();
            return Unit.f21786a;
        }
    }

    /* compiled from: BackInStockRegistrationDialogFragment.kt */
    /* renamed from: go.d$d, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0202d extends ms.j implements Function1<o1, Unit> {
        public C0202d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            d.this.s0();
            return Unit.f21786a;
        }
    }

    @Override // gn.a
    public final fk B0(LayoutInflater inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = fk.G;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        fk fkVar = (fk) v.Y(inflater, R.layout.dialog_register_back_in_stock, null, false, null);
        Intrinsics.checkNotNullExpressionValue(fkVar, "inflate(...)");
        return fkVar;
    }

    public final String C0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("l2id");
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f14943y0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f14944z0 = (e) p.d(h02, "requireParentFragment(...)", h02, bVar, e.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // gn.a, i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        String productId;
        String colorCode;
        String sizeCode;
        String pldCode;
        l a10;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.y0(dialog, i10);
        fk A0 = A0();
        e eVar = this.f14944z0;
        if (eVar != null) {
            A0.n0(eVar);
            r rVar = this.C0;
            if (rVar != null) {
                k a11 = rVar.a();
                xq.a aVar = this.f14937w0;
                or.a.a(a11, aVar);
                e eVar2 = this.f14944z0;
                if (eVar2 != null) {
                    String l2Id = C0();
                    Bundle bundle = this.f3302i;
                    if (bundle != null) {
                        productId = bundle.getString("productId");
                    } else {
                        productId = null;
                    }
                    if (productId != null) {
                        Bundle bundle2 = this.f3302i;
                        if (bundle2 != null) {
                            colorCode = bundle2.getString("colorCode");
                        } else {
                            colorCode = null;
                        }
                        if (colorCode != null) {
                            Bundle bundle3 = this.f3302i;
                            if (bundle3 != null) {
                                sizeCode = bundle3.getString("sizeCode");
                            } else {
                                sizeCode = null;
                            }
                            if (sizeCode != null) {
                                Bundle bundle4 = this.f3302i;
                                if (bundle4 != null) {
                                    pldCode = bundle4.getString("pldCode");
                                } else {
                                    pldCode = null;
                                }
                                if (pldCode != null) {
                                    Intrinsics.checkNotNullParameter(l2Id, "l2Id");
                                    Intrinsics.checkNotNullParameter(productId, "productId");
                                    Intrinsics.checkNotNullParameter(colorCode, "colorCode");
                                    Intrinsics.checkNotNullParameter(sizeCode, "sizeCode");
                                    Intrinsics.checkNotNullParameter(pldCode, "pldCode");
                                    eVar2.f34403s.s(new BackInStock(l2Id, productId, colorCode, sizeCode, pldCode));
                                    e eVar3 = this.f14944z0;
                                    if (eVar3 != null) {
                                        or.a.a(or.c.h(p.h(eVar3.f34400p.q4(), "observeOn(...)"), null, null, new b(), 3), aVar);
                                        e eVar4 = this.f14944z0;
                                        if (eVar4 != null) {
                                            or.a.a(or.c.h(a0.a.h(eVar4.s(), "observeOn(...)"), null, null, new c(), 3), aVar);
                                            e eVar5 = this.f14944z0;
                                            if (eVar5 != null) {
                                                r rVar2 = this.C0;
                                                if (rVar2 != null) {
                                                    a10 = an.p.a(eVar5.f34401q, rVar2, s.f1595a);
                                                    or.a.a(or.c.h(x.e(a10, "observeOn(...)"), null, null, new C0202d(), 3), aVar);
                                                    return;
                                                } else {
                                                    Intrinsics.k("doubleClickPreventer");
                                                    throw null;
                                                }
                                            }
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    throw new IllegalStateException("Required value was null.".toString());
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("doubleClickPreventer");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
