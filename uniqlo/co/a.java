package co;

import an.o1;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import ij.xj;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaySettingBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends com.google.android.material.bottomsheet.c implements ie0 {
    public static final /* synthetic */ ts.h<Object>[] A0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public static final C0093a f7568z0;

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final an.i f7569v0 = an.j.a(this);

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f7570w0;

    /* renamed from: x0, reason: collision with root package name */
    public fn.a f7571x0;

    /* renamed from: y0, reason: collision with root package name */
    public tl.j f7572y0;

    /* compiled from: PaySettingBottomSheetDialog.kt */
    /* renamed from: co.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0093a {
    }

    static {
        ms.l lVar = new ms.l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogPaySettingBottomSheetBinding;");
        z.f23717a.getClass();
        A0 = new ts.h[]{lVar};
        f7568z0 = new C0093a();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f7570w0;
        if (bVar != null) {
            v f02 = f0();
            this.f7572y0 = (tl.j) a2.p.e(f02, "requireActivity(...)", f02, bVar, tl.j.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        tl.j jVar = this.f7572y0;
        if (jVar != null) {
            jVar.G.c(o1.f1589a);
            super.onDismiss(dialog);
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        String str;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("destination");
        } else {
            str = null;
        }
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = xj.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        xj xjVar = (xj) h1.v.Y(from, R.layout.dialog_pay_setting_bottom_sheet, null, false, null);
        Intrinsics.checkNotNullExpressionValue(xjVar, "inflate(...)");
        ts.h<?>[] hVarArr = A0;
        ts.h<?> hVar = hVarArr[0];
        an.i iVar = this.f7569v0;
        iVar.b(this, hVar, xjVar);
        ((xj) iVar.a(this, hVarArr[0])).D.setOnClickListener(new aj.e(2, str, this));
        ((xj) iVar.a(this, hVarArr[0])).C.setOnClickListener(new f4.g(this, 12));
        dialog.setContentView(((xj) iVar.a(this, hVarArr[0])).f15082e);
    }
}
