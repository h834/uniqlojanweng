package s9;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Window;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import i9.a1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponReceivedDialog.kt */
@Metadata
/* loaded from: classes.dex */
public final class c extends o9.k {

    /* renamed from: z0, reason: collision with root package name */
    public static final /* synthetic */ int f30579z0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public a1 f30580x0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final yr.d f30581y0 = yr.e.a(new a());

    /* compiled from: CouponReceivedDialog.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = c.this.f3302i;
            if (bundle != null) {
                return bundle.getString("image");
            }
            return null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        Window window;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        boolean z10;
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = a1.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        a1 a1Var = (a1) h1.v.Y(from, R.layout.lib_payment_dialog_coupon_received, null, false, null);
        Intrinsics.checkNotNullExpressionValue(a1Var, "inflate(...)");
        this.f30580x0 = a1Var;
        if (a1Var != null) {
            a1Var.E.setOnClickListener(new f4.g(this, 4));
            yr.d dVar = this.f30581y0;
            String str = (String) dVar.getValue();
            if (str != null && str.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                a1 a1Var2 = this.f30580x0;
                if (a1Var2 != null) {
                    ImageView animation = a1Var2.C;
                    Intrinsics.checkNotNullExpressionValue(animation, "animation");
                    String str2 = (String) dVar.getValue();
                    Intrinsics.checkNotNullParameter(animation, "<this>");
                    if (str2 != null) {
                        Context context = animation.getContext();
                        com.bumptech.glide.c.c(context).e(context).p(str2).J(animation);
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            a1 a1Var3 = this.f30580x0;
            if (a1Var3 != null) {
                a1Var3.D.setOnClickListener(new b(this, 0));
                a1 a1Var4 = this.f30580x0;
                if (a1Var4 != null) {
                    a1Var4.f15082e.setOnClickListener(new f4.d(this, 4));
                    Dialog dialog = new Dialog(g0());
                    a1 a1Var5 = this.f30580x0;
                    if (a1Var5 != null) {
                        dialog.setContentView(a1Var5.f15082e);
                        return dialog;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
