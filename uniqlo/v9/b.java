package v9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import i9.k1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardCvvDescriptionFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class b extends androidx.fragment.app.n {

    /* renamed from: v0, reason: collision with root package name */
    public c f33196v0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final xq.a f33197w0 = new xq.a();

    /* compiled from: CardCvvDescriptionFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function1<y9.g, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            b.this.u0(false, false);
            return Unit.f21786a;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        Fragment h02 = h0();
        Intrinsics.checkNotNullExpressionValue(h02, "requireParentFragment(...)");
        this.f33196v0 = (c) new r0(h02).a(c.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f33197w0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = k1.D;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        k1 k1Var = (k1) h1.v.Y(from, R.layout.lib_payment_fragment_card_cvv_description, null, false, null);
        Intrinsics.checkNotNullExpressionValue(k1Var, "inflate(...)");
        c cVar = this.f33196v0;
        if (cVar != null) {
            k1Var.n0(cVar);
            c cVar2 = this.f33196v0;
            if (cVar2 != null) {
                h0 r10 = cVar2.f33200p.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new a(), 3), this.f33197w0);
                androidx.appcompat.app.b create = new b.a(g0()).setView(k1Var.f15082e).create();
                Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                return create;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
