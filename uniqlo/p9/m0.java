package p9;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardRegisterBottomSheetDialog.kt */
@Metadata
/* loaded from: classes.dex */
public final class m0 extends com.google.android.material.bottomsheet.c implements j9.c {

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f27275v0;

    /* renamed from: w0, reason: collision with root package name */
    public t f27276w0;

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r0.b bVar = this.f27275v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f27276w0 = (t) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, t.class);
            LayoutInflater from = LayoutInflater.from(u());
            int i10 = i9.y0.D;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            i9.y0 y0Var = (i9.y0) h1.v.Y(from, R.layout.lib_payment_dialog_card_register, viewGroup, false, null);
            Intrinsics.checkNotNullExpressionValue(y0Var, "inflate(...)");
            RecyclerView optionList = y0Var.C;
            Intrinsics.checkNotNullExpressionValue(optionList, "optionList");
            t tVar = this.f27276w0;
            if (tVar != null) {
                optionList.setAdapter(new h0(null, tVar));
                optionList.getContext();
                optionList.setLayoutManager(new GridLayoutManager(1));
                return y0Var.f15082e;
            }
            Intrinsics.k("parentViewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }
}
