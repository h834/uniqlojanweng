package o9;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o9.o;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public class k extends androidx.fragment.app.n {

    /* renamed from: w0 */
    public static final /* synthetic */ int f25739w0 = 0;

    /* renamed from: v0 */
    public boolean f25740v0 = true;

    public static /* synthetic */ androidx.appcompat.app.b B0(k kVar, int i10, int i11, int i12) {
        return kVar.A0(i10, i11, i12, g.f25735a);
    }

    public static androidx.appcompat.app.b C0(k kVar, String message) {
        f onClickOkAction = f.f25734a;
        kVar.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onClickOkAction, "onClickOkAction");
        b.a aVar = new b.a(kVar.g0(), R.style.lib_payment_DialogTheme);
        aVar.b(R.string.text_uqpay_error_title);
        aVar.f2134a.f2115f = message;
        androidx.appcompat.app.b create = aVar.setPositiveButton(R.string.text_ok, new a(0, onClickOkAction)).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        create.setOnShowListener(new b(0));
        TextView textView = (TextView) create.findViewById(android.R.id.message);
        if (textView != null) {
            textView.setTextSize(0, kVar.x().getDimension(R.dimen.lib_payment_textsize_body_2));
        }
        return create;
    }

    public static /* synthetic */ androidx.appcompat.app.b F0(k kVar, int i10, int i11, int i12, Function0 function0, o.b bVar, int i13) {
        boolean z10;
        if ((i13 & 16) != 0) {
            function0 = h.f25736a;
        }
        Function0 function02 = function0;
        Function0 function03 = bVar;
        if ((i13 & 32) != 0) {
            function03 = i.f25737a;
        }
        Function0 function04 = function03;
        if ((i13 & 64) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return kVar.D0(i10, i11, i12, function02, function04, z10);
    }

    @NotNull
    public final androidx.appcompat.app.b A0(int i10, int i11, int i12, @NotNull Function0 onClickYesAction) {
        Intrinsics.checkNotNullParameter(onClickYesAction, "onClickYesAction");
        b.a aVar = new b.a(g0(), R.style.lib_payment_DialogTheme);
        aVar.b(i10);
        aVar.a(i11);
        androidx.appcompat.app.b create = aVar.setPositiveButton(i12, new c(onClickYesAction, 0)).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        create.setOnShowListener(new d(0));
        TextView textView = (TextView) create.findViewById(android.R.id.message);
        if (textView != null) {
            textView.setTextSize(0, x().getDimension(R.dimen.lib_payment_textsize_body_2));
        }
        return create;
    }

    @NotNull
    public final androidx.appcompat.app.b D0(int i10, int i11, int i12, @NotNull Function0 onClickYesAction, @NotNull Function0 onClickNoAction, boolean z10) {
        Intrinsics.checkNotNullParameter(onClickYesAction, "onClickYesAction");
        Intrinsics.checkNotNullParameter(onClickNoAction, "onClickNoAction");
        String string = x().getString(i11);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return E0(i10, string, i12, R.string.text_cancel, onClickYesAction, onClickNoAction, z10);
    }

    @NotNull
    public final androidx.appcompat.app.b E0(int i10, @NotNull String message, int i11, int i12, @NotNull Function0 onClickYesAction, @NotNull Function0 onClickNoAction, boolean z10) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onClickYesAction, "onClickYesAction");
        Intrinsics.checkNotNullParameter(onClickNoAction, "onClickNoAction");
        this.f25740v0 = z10;
        b.a aVar = new b.a(g0(), R.style.lib_payment_DialogTheme);
        aVar.b(i10);
        aVar.f2134a.f2115f = message;
        androidx.appcompat.app.b create = aVar.setPositiveButton(i11, new e(onClickYesAction, 0)).setNegativeButton(i12, new a(1, onClickNoAction)).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        create.setOnShowListener(new b(1));
        TextView textView = (TextView) create.findViewById(android.R.id.message);
        if (textView != null) {
            textView.setTextSize(0, x().getDimension(R.dimen.lib_payment_textsize_body_2));
        }
        create.setCanceledOnTouchOutside(z10);
        return create;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            dialog.setCancelable(this.f25740v0);
            return null;
        }
        return null;
    }

    @Override // androidx.fragment.app.n
    public final void z0(@NotNull h0 manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            manager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(manager);
            Intrinsics.checkNotNullExpressionValue(aVar, "beginTransaction(...)");
            aVar.d(0, this, str, 1);
            aVar.h();
        } catch (IllegalStateException e10) {
            e10.printStackTrace();
        }
    }
}
