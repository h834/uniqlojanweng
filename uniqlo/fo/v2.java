package fo;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import ij.bk;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PromotionalInfoBannerDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class v2 extends androidx.fragment.app.n implements ie0 {

    @NotNull
    public static final a A0;
    public static final /* synthetic */ ts.h<Object>[] B0;

    /* renamed from: v0, reason: collision with root package name */
    public hj.j f14374v0;

    /* renamed from: w0, reason: collision with root package name */
    public fn.a f14375w0;

    /* renamed from: x0, reason: collision with root package name */
    public an.a0 f14376x0;

    /* renamed from: y0, reason: collision with root package name */
    public k7.b f14377y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final an.i f14378z0 = an.j.a(this);

    /* compiled from: PromotionalInfoBannerDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    static {
        ms.l lVar = new ms.l(v2.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogPromotionalInfoBannerBinding;");
        ms.z.f23717a.getClass();
        B0 = new ts.h[]{lVar};
        A0 = new a();
    }

    public final bk A0() {
        return (bk) this.f14378z0.a(this, B0[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = bk.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        String str = null;
        bk bkVar = (bk) h1.v.Y(from, R.layout.dialog_promotional_info_banner, null, false, null);
        Intrinsics.checkNotNullExpressionValue(bkVar, "inflate(...)");
        this.f14378z0.b(this, B0[0], bkVar);
        bk A02 = A0();
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            str = bundle2.getString("imageUrl");
        }
        A02.n0(str);
        return A0().f15082e;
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
        Dialog dialog2 = this.f3505q0;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setLayout(-2, -2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        bk A02 = A0();
        A02.C.setOnClickListener(new f4.g(this, 13));
        bk A03 = A0();
        A03.D.setOnClickListener(new s9.b(this, 3));
    }
}
