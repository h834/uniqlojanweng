package co;

import an.o1;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.pk;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreCheckinCompleteDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class c extends androidx.fragment.app.n implements ie0 {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f7577x0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f7578v0;

    /* renamed from: w0, reason: collision with root package name */
    public tl.j f7579w0;

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f7578v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f7579w0 = (tl.j) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, tl.j.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        tl.j jVar = this.f7579w0;
        if (jVar != null) {
            jVar.G.c(o1.f1589a);
            super.onDismiss(dialog);
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = pk.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        pk pkVar = (pk) v.Y(from, R.layout.dialog_store_checkin_complete, null, false, null);
        Intrinsics.checkNotNullExpressionValue(pkVar, "inflate(...)");
        pkVar.C.setOnClickListener(new f4.d(this, 8));
        pkVar.D.setOnClickListener(new f4.e(this, 9));
        androidx.appcompat.app.b create = new b.a(g0()).setView(pkVar.f15082e).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
