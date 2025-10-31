package tn;

import ag.x;
import an.o1;
import an.p;
import an.r;
import an.s;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.h;
import androidx.lifecycle.r0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import h1.g;
import h1.v;
import hr.l;
import ij.tj;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import yr.e;

/* compiled from: LoginPromotionDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends com.google.android.material.bottomsheet.c implements ie0 {
    public static final /* synthetic */ int B0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f31790v0;

    /* renamed from: w0, reason: collision with root package name */
    public r f31791w0;

    /* renamed from: x0, reason: collision with root package name */
    public bl.a f31792x0;

    /* renamed from: y0, reason: collision with root package name */
    public tj f31793y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final xq.a f31794z0 = new xq.a();

    @NotNull
    public final yr.d A0 = e.a(new d());

    /* compiled from: LoginPromotionDialog.kt */
    /* renamed from: tn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0444a {
        @NotNull
        public static a a(int i10, @NotNull Fragment targetFragment) {
            Intrinsics.checkNotNullParameter(targetFragment, "targetFragment");
            a aVar = new a();
            aVar.n0(0, targetFragment);
            Bundle bundle = new Bundle();
            bundle.putInt("args_type", i10);
            aVar.k0(bundle);
            return aVar;
        }
    }

    /* compiled from: LoginPromotionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            tn.b bVar;
            a aVar = a.this;
            h z10 = aVar.z(true);
            if (z10 instanceof tn.b) {
                bVar = (tn.b) z10;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar.j(((Number) aVar.A0.getValue()).intValue());
            }
            aVar.s0();
            return Unit.f21786a;
        }
    }

    /* compiled from: LoginPromotionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            tn.b bVar;
            a aVar = a.this;
            h z10 = aVar.z(true);
            if (z10 instanceof tn.b) {
                bVar = (tn.b) z10;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar.o(((Number) aVar.A0.getValue()).intValue());
            }
            aVar.s0();
            return Unit.f21786a;
        }
    }

    /* compiled from: LoginPromotionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<Integer> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Integer num;
            Bundle bundle = a.this.f3302i;
            if (bundle != null) {
                num = Integer.valueOf(bundle.getInt("args_type"));
            } else {
                num = null;
            }
            if (num != null) {
                return num;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f31790v0;
        if (bVar != null) {
            this.f31792x0 = (bl.a) new r0(this, bVar).a(bl.a.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f31794z0.d();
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
        l a10;
        l a11;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = tj.F;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        tj tjVar = (tj) v.Y(from, R.layout.dialog_login_promotion, null, false, null);
        Intrinsics.checkNotNullExpressionValue(tjVar, "inflate(...)");
        this.f31793y0 = tjVar;
        if (tjVar != null) {
            bl.a aVar = this.f31792x0;
            if (aVar != null) {
                tjVar.n0(aVar);
                r rVar = this.f31791w0;
                if (rVar != null) {
                    k a12 = rVar.a();
                    xq.a aVar2 = this.f31794z0;
                    or.a.a(a12, aVar2);
                    bl.a aVar3 = this.f31792x0;
                    if (aVar3 != null) {
                        r rVar2 = this.f31791w0;
                        if (rVar2 != null) {
                            a10 = p.a(aVar3.f6849d, rVar2, s.f1595a);
                            or.a.a(or.c.h(x.e(a10, "observeOn(...)"), null, null, new b(), 3), aVar2);
                            bl.a aVar4 = this.f31792x0;
                            if (aVar4 != null) {
                                r rVar3 = this.f31791w0;
                                if (rVar3 != null) {
                                    a11 = p.a(aVar4.f6850e, rVar3, s.f1595a);
                                    or.a.a(or.c.h(x.e(a11, "observeOn(...)"), null, null, new c(), 3), aVar2);
                                    tj tjVar2 = this.f31793y0;
                                    if (tjVar2 != null) {
                                        dialog.setContentView(tjVar2.f15082e);
                                        return;
                                    } else {
                                        Intrinsics.k("binding");
                                        throw null;
                                    }
                                }
                                Intrinsics.k("doubleClickPreventer");
                                throw null;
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
                Intrinsics.k("doubleClickPreventer");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
