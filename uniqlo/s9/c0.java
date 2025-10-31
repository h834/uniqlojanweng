package s9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentRegisterConfirmDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class c0 extends o9.k implements j9.c {
    public static final /* synthetic */ int B0 = 0;
    public k A0;

    /* renamed from: x0, reason: collision with root package name */
    public final Function0<Unit> f30583x0;

    /* renamed from: y0, reason: collision with root package name */
    public final boolean f30584y0;

    /* renamed from: z0, reason: collision with root package name */
    public r0.b f30585z0;

    /* compiled from: PaymentRegisterConfirmDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            k kVar = c0.this.A0;
            if (kVar != null) {
                xq.b m4 = kVar.f30606p.F(true).m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                or.a.a(m4, kVar.f14664d);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: PaymentRegisterConfirmDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            Function0<Unit> function0 = c0.this.f30583x0;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f21786a;
        }
    }

    public c0() {
        this(0);
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f30585z0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.A0 = (k) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, k.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        return D0(R.string.text_uqpay_model_change_new_title, R.string.text_uqpay_model_change_new_description, R.string.text_ok, new a(), new b(), this.f30584y0);
    }

    public /* synthetic */ c0(int i10) {
        this(null, true);
    }

    public c0(Function0<Unit> function0, boolean z10) {
        this.f30583x0 = function0;
        this.f30584y0 = z10;
    }
}
