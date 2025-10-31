package pn;

import an.o1;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.c;
import com.uniqlo.sg.catalogue.R;
import gp.e;
import gp.h;
import h1.g;
import h1.v;
import hr.h0;
import ij.hj;
import java.util.ArrayList;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import ok.d;
import ok.i;
import org.jetbrains.annotations.NotNull;
import zr.q;

/* compiled from: FavoriteActionMenuDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends c implements ie0 {

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f27740v0;

    /* renamed from: w0, reason: collision with root package name */
    public d f27741w0;

    /* renamed from: x0, reason: collision with root package name */
    public hj f27742x0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final xq.a f27743y0 = new xq.a();

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final e<h> f27744z0 = new e<>();

    @NotNull
    public final tr.b<o1> A0 = androidx.activity.b.l("create(...)");

    /* compiled from: FavoriteActionMenuDialog.kt */
    /* renamed from: pn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0373a extends j implements Function1<ArrayList<ok.j>, Unit> {
        public C0373a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(ArrayList<ok.j> arrayList) {
            ArrayList<ok.j> arrayList2 = arrayList;
            boolean isEmpty = arrayList2.isEmpty();
            a aVar = a.this;
            if (isEmpty) {
                aVar.f27744z0.F();
                d dVar = aVar.f27741w0;
                if (dVar != null) {
                    dVar.x(d.a.ALL_ITEM_DELETED);
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                e<h> eVar = aVar.f27744z0;
                ArrayList arrayList3 = new ArrayList(q.i(arrayList2));
                for (ok.j jVar : arrayList2) {
                    d dVar2 = aVar.f27741w0;
                    if (dVar2 != null) {
                        arrayList3.add(new b(jVar, dVar2));
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                eVar.L(arrayList3);
            }
            return Unit.f21786a;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f27740v0;
        if (bVar != null) {
            this.f27741w0 = (d) new r0(this, bVar).a(d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f27743y0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        com.google.android.material.bottomsheet.b bVar;
        FrameLayout frameLayout;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog instanceof com.google.android.material.bottomsheet.b) {
            bVar = (com.google.android.material.bottomsheet.b) dialog;
        } else {
            bVar = null;
        }
        if (bVar != null && (frameLayout = (FrameLayout) bVar.findViewById(R.id.design_bottom_sheet)) != null) {
            BottomSheetBehavior D = BottomSheetBehavior.D(frameLayout);
            Intrinsics.checkNotNullExpressionValue(D, "from(...)");
            D.K(3);
        }
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        String productId;
        Boolean bool;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = hj.G;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        hj hjVar = (hj) v.Y(from, R.layout.dialog_favorite_action_menu, null, false, null);
        Intrinsics.checkNotNullExpressionValue(hjVar, "inflate(...)");
        this.f27742x0 = hjVar;
        if (hjVar != null) {
            d dVar = this.f27741w0;
            if (dVar != null) {
                hjVar.n0(dVar);
                hj hjVar2 = this.f27742x0;
                if (hjVar2 != null) {
                    g0();
                    hjVar2.D.setLayoutManager(new LinearLayoutManager(1));
                    hj hjVar3 = this.f27742x0;
                    if (hjVar3 != null) {
                        hjVar3.D.setAdapter(this.f27744z0);
                        d dVar2 = this.f27741w0;
                        if (dVar2 != null) {
                            h0 r10 = dVar2.u.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            or.a.a(or.c.h(r10, null, null, new C0373a(), 3), this.f27743y0);
                            d dVar3 = this.f27741w0;
                            if (dVar3 != null) {
                                Bundle bundle = this.f3302i;
                                if (bundle != null) {
                                    productId = bundle.getString("product_id");
                                } else {
                                    productId = null;
                                }
                                if (productId != null) {
                                    Intrinsics.checkNotNullExpressionValue(productId, "checkNotNull(...)");
                                    Bundle bundle2 = this.f3302i;
                                    if (bundle2 != null) {
                                        bool = Boolean.valueOf(bundle2.getBoolean("favorite"));
                                    } else {
                                        bool = null;
                                    }
                                    if (bool != null) {
                                        boolean booleanValue = bool.booleanValue();
                                        Intrinsics.checkNotNullParameter(productId, "productId");
                                        or.a.a(or.c.h(dVar3.f25869p.T4(productId), ok.h.f25879a, null, new i(dVar3), 2), dVar3.f29715i);
                                        if (booleanValue) {
                                            dVar3.x(d.a.ADD_SUCCESSFULLY);
                                        } else {
                                            dVar3.x(d.a.HAS_BEEN_ADDED);
                                        }
                                        hj hjVar4 = this.f27742x0;
                                        if (hjVar4 != null) {
                                            dialog.setContentView(hjVar4.f15082e);
                                            return;
                                        } else {
                                            Intrinsics.k("binding");
                                            throw null;
                                        }
                                    }
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
