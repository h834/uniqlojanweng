package sj;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.xk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WithdrawPaymentDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class g extends n {

    /* renamed from: w0, reason: collision with root package name */
    public static final /* synthetic */ int f30858w0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public f f30859v0;

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        Fragment h02 = h0();
        Intrinsics.checkNotNullExpressionValue(h02, "requireParentFragment(...)");
        this.f30859v0 = (f) new r0(h02).a(f.class);
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = xk.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        xk xkVar = (xk) v.Y(from, R.layout.dialog_withdraw_payment, null, false, null);
        Intrinsics.checkNotNullExpressionValue(xkVar, "inflate(...)");
        xkVar.D.setOnClickListener(new f4.g(this, 9));
        xkVar.C.setOnClickListener(new s9.b(this, 1));
        androidx.appcompat.app.b create = new b.a(g0()).setView(xkVar.f15082e).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
