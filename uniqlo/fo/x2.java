package fo;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import ij.be;
import ij.dk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: QuantityDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class x2 extends androidx.fragment.app.n implements ie0 {

    @NotNull
    public static final a B0;
    public static final /* synthetic */ ts.h<Object>[] C0;
    public int A0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f14387v0;

    /* renamed from: x0, reason: collision with root package name */
    public wl.i1 f14389x0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final an.i f14388w0 = an.j.a(this);

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f14390y0 = new gp.e<>();

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final ArrayList f14391z0 = new ArrayList();

    /* compiled from: QuantityDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: QuantityDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<be> {
        public static final /* synthetic */ int h = 0;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f14392d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f14393e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f14394f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final Function1<Integer, Unit> f14395g;

        public b(@NotNull String text, boolean z10, boolean z11, @NotNull c listener) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f14392d = text;
            this.f14393e = z10;
            this.f14394f = z11;
            this.f14395g = listener;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_quantity_item;
        }

        @Override // hp.a
        public final void w(be beVar, int i10) {
            be viewBinding = beVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.p0(this.f14392d);
            viewBinding.o0(Boolean.valueOf(this.f14393e));
            viewBinding.n0(Boolean.valueOf(this.f14394f));
            viewBinding.C.setOnClickListener(new en.c(this, i10, 2));
        }
    }

    /* compiled from: QuantityDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<Integer, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            int intValue = num.intValue();
            x2 x2Var = x2.this;
            ArrayList arrayList = x2Var.f14391z0;
            ((b) arrayList.get(x2Var.A0)).f14394f = false;
            ((b) arrayList.get(intValue)).f14394f = true;
            gp.e<gp.h> eVar = x2Var.f14390y0;
            eVar.q(x2Var.A0);
            eVar.q(intValue);
            x2Var.A0 = intValue;
            wl.i1 i1Var = x2Var.f14389x0;
            if (i1Var != null) {
                i1Var.f34553g3.s(Integer.valueOf(Integer.parseInt(((b) arrayList.get(intValue)).f14392d)));
                x2Var.u0(false, false);
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    static {
        ms.l lVar = new ms.l(x2.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogQuantityBinding;");
        ms.z.f23717a.getClass();
        C0 = new ts.h[]{lVar};
        B0 = new a();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f14387v0;
        if (bVar != null) {
            Fragment h02 = h0();
            r0.b bVar2 = this.f14387v0;
            if (bVar2 != null) {
                androidx.fragment.app.v f02 = f0();
                this.f14389x0 = (wl.i1) a2.p.e(f02, "requireActivity(...)", f02, bVar2, wl.i1.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        Window window;
        Window window2;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        int dimensionPixelSize = x().getDimensionPixelSize(R.dimen.quantity_dialog_width);
        Dialog dialog2 = this.f3505q0;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setLayout(dimensionPixelSize, -2);
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        List M;
        WindowManager.LayoutParams attributes;
        boolean z10;
        boolean z11;
        wl.i1 i1Var = this.f14389x0;
        if (i1Var != null) {
            int i10 = i1Var.T;
            if (i10 != 0 && i10 <= 5) {
                wl.i1 i1Var2 = this.f14389x0;
                if (i1Var2 != null) {
                    M = zr.z.M(new IntRange(1, i1Var2.T));
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            } else {
                M = zr.z.M(new IntRange(1, 5));
            }
            LayoutInflater from = LayoutInflater.from(g0());
            int i11 = dk.D;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            dk dkVar = (dk) h1.v.Y(from, R.layout.dialog_quantity, null, false, null);
            Intrinsics.checkNotNullExpressionValue(dkVar, "inflate(...)");
            ts.h<?>[] hVarArr = C0;
            ts.h<?> hVar = hVarArr[0];
            an.i iVar = this.f14388w0;
            iVar.b(this, hVar, dkVar);
            dk dkVar2 = (dk) iVar.a(this, hVarArr[0]);
            gp.e<gp.h> eVar = this.f14390y0;
            dkVar2.C.setAdapter(eVar);
            wl.i1 i1Var3 = this.f14389x0;
            if (i1Var3 != null) {
                Integer num = i1Var3.f34553g3.f15070b;
                if (num == null) {
                    num = 1;
                }
                this.A0 = num.intValue() - 1;
                int size = M.size() - 1;
                Iterator it = M.iterator();
                int i12 = 0;
                while (true) {
                    boolean hasNext = it.hasNext();
                    ArrayList arrayList = this.f14391z0;
                    if (hasNext) {
                        Object next = it.next();
                        int i13 = i12 + 1;
                        if (i12 >= 0) {
                            String valueOf = String.valueOf(((Number) next).intValue());
                            if (size == i12) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (this.A0 == i12) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            arrayList.add(new b(valueOf, z10, z11, new c()));
                            i12 = i13;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    } else {
                        eVar.E(arrayList);
                        androidx.appcompat.app.b create = new b.a(g0()).setView(((dk) iVar.a(this, hVarArr[0])).f15082e).create();
                        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                        Window window = create.getWindow();
                        if (window != null && (attributes = window.getAttributes()) != null) {
                            attributes.gravity = 80;
                            attributes.verticalMargin = 0.1f;
                        }
                        return create;
                    }
                }
            } else {
                Intrinsics.k("productViewModel");
                throw null;
            }
        } else {
            Intrinsics.k("productViewModel");
            throw null;
        }
    }
}
