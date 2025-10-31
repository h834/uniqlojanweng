package e9;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.b0;
import androidx.fragment.app.n;
import com.uniqlo.sg.catalogue.R;
import f4.e;
import f4.o;
import h1.g;
import h1.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GeneralDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class a extends n {

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f12623v0 = 0;

    public final Integer A0() {
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            return Integer.valueOf(bundle.getInt("message"));
        }
        return null;
    }

    public final Integer B0() {
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            return Integer.valueOf(bundle.getInt("negative_label"));
        }
        return null;
    }

    public final Integer C0() {
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            return Integer.valueOf(bundle.getInt("positive_label"));
        }
        return null;
    }

    public final Integer D0() {
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            return Integer.valueOf(bundle.getInt("title"));
        }
        return null;
    }

    @Override // androidx.fragment.app.n
    public final void s0() {
        u0(false, false);
        b0.a(new Bundle(0), this, "dismiss_listener");
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        String str;
        String str2;
        String str3;
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = c9.a.G;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        Boolean bool = null;
        boolean z10 = false;
        c9.a aVar = (c9.a) v.Y(from, R.layout.dialog_general_fragment, null, false, null);
        Intrinsics.checkNotNullExpressionValue(aVar, "inflate(...)");
        Integer D0 = D0();
        if ((D0 == null || D0.intValue() != 0) && D0() != null) {
            Integer D02 = D0();
            if (D02 != null) {
                aVar.E.setText(g0().getString(D02.intValue()));
            }
        } else {
            aVar.E.setVisibility(8);
        }
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            str = bundle2.getString("message_string");
        } else {
            str = null;
        }
        boolean z11 = true;
        char c10 = 1;
        if (str == null || kotlin.text.n.k(str)) {
            z10 = true;
        }
        if (!z10) {
            TextView textView = aVar.D;
            Bundle bundle3 = this.f3302i;
            if (bundle3 != null) {
                str3 = bundle3.getString("message_string");
            } else {
                str3 = null;
            }
            textView.setText(str3);
        } else {
            Integer A0 = A0();
            if ((A0 == null || A0.intValue() != 0) && A0() != null) {
                Integer A02 = A0();
                if (A02 != null) {
                    aVar.D.setText(g0().getString(A02.intValue()));
                }
            } else {
                aVar.D.setVisibility(8);
            }
        }
        Integer C0 = C0();
        if ((C0 == null || C0.intValue() != 0) && C0() != null) {
            Integer C02 = C0();
            if (C02 != null) {
                aVar.F.setText(g0().getString(C02.intValue()));
            }
            aVar.F.setOnClickListener(new e(this, 3));
        } else {
            aVar.F.setVisibility(8);
        }
        Integer B0 = B0();
        if ((B0 == null || B0.intValue() != 0) && B0() != null) {
            Button button = aVar.C;
            Integer B02 = B0();
            if (B02 != null) {
                str2 = g0().getString(B02.intValue());
            } else {
                str2 = null;
            }
            button.setText(str2);
            aVar.C.setOnClickListener(new o(this, c10 == true ? 1 : 0));
        } else {
            aVar.C.setVisibility(8);
        }
        AlertDialog create = new AlertDialog.Builder(g0()).setView(aVar.f15082e).create();
        Bundle bundle4 = this.f3302i;
        if (bundle4 != null) {
            bool = Boolean.valueOf(bundle4.getBoolean("should_dismiss_on_touched_outside", true));
        }
        if (bool != null) {
            z11 = bool.booleanValue();
        }
        create.setCanceledOnTouchOutside(z11);
        return create;
    }
}
