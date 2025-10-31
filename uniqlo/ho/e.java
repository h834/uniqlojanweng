package ho;

import a2.p;
import an.i;
import an.j;
import an.o1;
import an.r;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import h1.v;
import ij.zj;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import wl.s;

/* compiled from: PickupStoreChangeBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class e extends com.google.android.material.bottomsheet.c implements ie0 {

    @NotNull
    public static final a B0;
    public static final /* synthetic */ ts.h<Object>[] C0;

    /* renamed from: v0, reason: collision with root package name */
    public fn.a f16107v0;

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f16108w0;

    /* renamed from: x0, reason: collision with root package name */
    public r f16109x0;

    /* renamed from: z0, reason: collision with root package name */
    public s f16111z0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final i f16110y0 = j.a(this);

    @NotNull
    public final xq.a A0 = new xq.a();

    /* compiled from: PickupStoreChangeBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: PickupStoreChangeBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            e.this.s0();
            return Unit.f21786a;
        }
    }

    /* compiled from: PickupStoreChangeBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            e eVar = e.this;
            fn.a aVar = eVar.f16107v0;
            if (aVar != null) {
                aVar.I();
                eVar.s0();
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    static {
        l lVar = new l(e.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogPickupStoreChangeBottomSheetBinding;");
        z.f23717a.getClass();
        C0 = new ts.h[]{lVar};
        B0 = new a();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f16108w0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f16111z0 = (s) p.d(h02, "requireParentFragment(...)", h02, bVar, s.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        this.A0.d();
        super.O();
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        String str;
        String str2;
        hr.l a10;
        hr.l a11;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = zj.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        zj zjVar = (zj) v.Y(from, R.layout.dialog_pickup_store_change_bottom_sheet, null, false, null);
        Intrinsics.checkNotNullExpressionValue(zjVar, "inflate(...)");
        ts.h<?>[] hVarArr = C0;
        ts.h<?> hVar = hVarArr[0];
        i iVar = this.f16110y0;
        iVar.b(this, hVar, zjVar);
        zj zjVar2 = (zj) iVar.a(this, hVarArr[0]);
        s sVar = this.f16111z0;
        if (sVar != null) {
            zjVar2.n0(sVar);
            s sVar2 = this.f16111z0;
            if (sVar2 != null) {
                Bundle bundle = this.f3302i;
                if (bundle != null) {
                    str = bundle.getString("arg_prev_store_name");
                } else {
                    str = null;
                }
                if (str != null) {
                    sVar2.f34769p.s(str);
                    s sVar3 = this.f16111z0;
                    if (sVar3 != null) {
                        Bundle bundle2 = this.f3302i;
                        if (bundle2 != null) {
                            str2 = bundle2.getString("arg_store_name");
                        } else {
                            str2 = null;
                        }
                        if (str2 != null) {
                            sVar3.f34770q.s(str2);
                            long integer = x().getInteger(R.integer.delay_ripple);
                            s sVar4 = this.f16111z0;
                            if (sVar4 != null) {
                                r rVar = this.f16109x0;
                                if (rVar != null) {
                                    a10 = an.p.a(sVar4.f34768i, rVar, an.s.f1595a);
                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                    k h = or.c.h(a0.a.g(a10.i(integer, timeUnit), "observeOn(...)"), null, null, new b(), 3);
                                    xq.a aVar = this.A0;
                                    or.a.a(h, aVar);
                                    s sVar5 = this.f16111z0;
                                    if (sVar5 != null) {
                                        r rVar2 = this.f16109x0;
                                        if (rVar2 != null) {
                                            a11 = an.p.a(sVar5.f34767f, rVar2, an.s.f1595a);
                                            or.a.a(or.c.h(a0.a.g(a11.i(integer, timeUnit), "observeOn(...)"), null, null, new c(), 3), aVar);
                                            dialog.setContentView(((zj) iVar.a(this, hVarArr[0])).f15082e);
                                            return;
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
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
