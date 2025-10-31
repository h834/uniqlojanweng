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
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardOptionsBottomSheetDialog.kt */
@Metadata
/* loaded from: classes.dex */
public final class i0 extends com.google.android.material.bottomsheet.c implements j9.c {

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f27268v0;

    /* renamed from: w0, reason: collision with root package name */
    public t f27269w0;

    /* compiled from: CardOptionsBottomSheetDialog.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27270a;

        static {
            int[] iArr = new int[n9.c.values().length];
            try {
                iArr[n9.c.CREDIT_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n9.c.BANK_ACCOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f27270a = iArr;
        }
    }

    public final n9.a A0() {
        Serializable serializable;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            serializable = bundle.getSerializable("account");
        } else {
            serializable = null;
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.fastretailing.uqpay.model.Account");
        return (n9.a) serializable;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r0.b bVar = this.f27268v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f27269w0 = (t) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, t.class);
            LayoutInflater from = LayoutInflater.from(u());
            int i10 = i9.w0.F;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            i9.w0 w0Var = (i9.w0) h1.v.Y(from, R.layout.lib_payment_dialog_card_option, viewGroup, false, null);
            Intrinsics.checkNotNullExpressionValue(w0Var, "inflate(...)");
            int i11 = a.f27270a[A0().f24299a.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    w0Var.n0(g0().getString(R.string.text_d_pay));
                } else {
                    w0Var.n0(((n9.e) A0()).f24323s);
                }
            } else {
                n9.f fVar = (n9.f) A0();
                w0Var.n0(fVar.f24304f.getDisplayName() + fVar.a());
            }
            RecyclerView optionList = w0Var.D;
            Intrinsics.checkNotNullExpressionValue(optionList, "optionList");
            n9.a A0 = A0();
            t tVar = this.f27269w0;
            if (tVar != null) {
                optionList.setAdapter(new h0(A0, tVar));
                optionList.getContext();
                optionList.setLayoutManager(new GridLayoutManager(1));
                return w0Var.f15082e;
            }
            Intrinsics.k("parentViewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }
}
