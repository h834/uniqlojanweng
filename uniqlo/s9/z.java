package s9;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import i9.c1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentCompleteDialog.kt */
@Metadata
/* loaded from: classes.dex */
public final class z extends o9.k {

    /* renamed from: z0, reason: collision with root package name */
    public static final /* synthetic */ int f30635z0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public c1 f30636x0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final yr.d f30637y0 = yr.e.a(new b());

    /* compiled from: PaymentCompleteDialog.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static z a(@NotNull String body) {
            Intrinsics.checkNotNullParameter(body, "body");
            z zVar = new z();
            Bundle bundle = new Bundle();
            bundle.putString("body", body);
            zVar.k0(bundle);
            return zVar;
        }
    }

    /* compiled from: PaymentCompleteDialog.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = z.this.f3302i;
            if (bundle != null) {
                return bundle.getString("body");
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
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = c1.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        c1 c1Var = (c1) h1.v.Y(from, R.layout.lib_payment_dialog_payment_complete, null, false, null);
        Intrinsics.checkNotNullExpressionValue(c1Var, "inflate(...)");
        this.f30636x0 = c1Var;
        if (c1Var != null) {
            c1Var.C.setText((String) this.f30637y0.getValue());
            c1 c1Var2 = this.f30636x0;
            if (c1Var2 != null) {
                c1Var2.D.setOnClickListener(new f4.o(this, 3));
                c1 c1Var3 = this.f30636x0;
                if (c1Var3 != null) {
                    c1Var3.f15082e.setOnClickListener(new f4.g(this, 5));
                    Dialog dialog = new Dialog(g0());
                    c1 c1Var4 = this.f30636x0;
                    if (c1Var4 != null) {
                        dialog.setContentView(c1Var4.f15082e);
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
