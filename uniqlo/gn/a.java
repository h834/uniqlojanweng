package gn;

import an.i;
import an.j;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.fragment.app.h0;
import b5.a;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.b;
import com.google.android.material.bottomsheet.c;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: BaseBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class a<B extends b5.a> extends c {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f14935x0;

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final i f14936v0 = j.a(this);

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final xq.a f14937w0 = new xq.a();

    static {
        l lVar = new l(a.class, "binding", "getBinding()Landroidx/viewbinding/ViewBinding;");
        z.f23717a.getClass();
        f14935x0 = new h[]{lVar};
    }

    @NotNull
    public final B A0() {
        return (B) this.f14936v0.a(this, f14935x0[0]);
    }

    @NotNull
    public abstract B B0(@NotNull LayoutInflater layoutInflater);

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f14937w0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        b bVar;
        FrameLayout frameLayout;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog instanceof b) {
            bVar = (b) dialog;
        } else {
            bVar = null;
        }
        if (bVar != null && (frameLayout = (FrameLayout) bVar.findViewById(R.id.design_bottom_sheet)) != null) {
            BottomSheetBehavior D = BottomSheetBehavior.D(frameLayout);
            Intrinsics.checkNotNullExpressionValue(D, "from(...)");
            D.K(3);
        }
    }

    @Override // i.o, androidx.fragment.app.n
    public void y0(@NotNull Dialog dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(g0());
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        B B0 = B0(from);
        Intrinsics.checkNotNullParameter(B0, "<set-?>");
        this.f14936v0.b(this, f14935x0[0], B0);
        dialog.setContentView(A0().getRoot());
    }

    @Override // androidx.fragment.app.n
    public final void z0(@NotNull h0 manager, String str) {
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
