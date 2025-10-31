package s9;

import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import i9.e2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardFragment.kt */
/* loaded from: classes.dex */
public final class i extends ms.j implements Function1<Long, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentCardFragment f30602a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(PaymentCardFragment paymentCardFragment) {
        super(1);
        this.f30602a = paymentCardFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l10) {
        Long it = l10;
        Intrinsics.checkNotNullParameter(it, "it");
        long longValue = it.longValue();
        PaymentCardFragment paymentCardFragment = this.f30602a;
        if (longValue == 40) {
            int i10 = PaymentCardFragment.f8288q0;
            float f10 = paymentCardFragment.f8295n0;
            androidx.fragment.app.v f02 = paymentCardFragment.f0();
            WindowManager.LayoutParams attributes = f02.getWindow().getAttributes();
            attributes.screenBrightness = f10;
            f02.getWindow().setAttributes(attributes);
            paymentCardFragment.v0();
        } else {
            e2 e2Var = paymentCardFragment.f8291j0;
            if (e2Var != null) {
                ViewGroup.LayoutParams layoutParams = e2Var.D.getLayoutParams();
                Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = ((int) y9.c.b(it)) / 2;
                e2 e2Var2 = paymentCardFragment.f8291j0;
                if (e2Var2 != null) {
                    e2Var2.D.setLayoutParams(layoutParams2);
                    e2 e2Var3 = paymentCardFragment.f8291j0;
                    if (e2Var3 != null) {
                        e2Var3.D.invalidate();
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
