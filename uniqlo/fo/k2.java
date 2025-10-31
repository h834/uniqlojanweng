package fo;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.b;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductReportDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class k2 extends androidx.fragment.app.n implements ie0 {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f14142x0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f14143v0;

    /* renamed from: w0, reason: collision with root package name */
    public wl.i1 f14144w0;

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f14143v0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
            this.f14144w0 = (wl.i1) a2.p.e(f02, "requireActivity(...)", f02, bVar, wl.i1.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        b.a aVar = new b.a(g0(), R.style.CustomDialog);
        aVar.b(R.string.text_review_report_abuse);
        aVar.a(R.string.text_review_abuse_report_confirmation);
        androidx.appcompat.app.b create = aVar.setPositiveButton(R.string.text_ok, new ui.e(this, 2)).setNegativeButton(R.string.text_cancel, new u9.f(1)).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }

    @Override // androidx.fragment.app.n
    public final void z0(@NotNull androidx.fragment.app.h0 manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.z0(manager, str);
        } catch (IllegalStateException unused) {
            manager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(manager);
            Intrinsics.checkNotNullExpressionValue(aVar, "beginTransaction(...)");
            aVar.d(0, this, str, 1);
            aVar.h();
        }
    }
}
