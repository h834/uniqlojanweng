package r9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SMSAuthNetworkErrorDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class u extends o9.k {

    /* renamed from: x0, reason: collision with root package name */
    public w f29577x0;

    /* compiled from: SMSAuthNetworkErrorDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            w wVar = u.this.f29577x0;
            if (wVar != null) {
                wVar.y();
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        Fragment h02 = h0();
        Intrinsics.checkNotNullExpressionValue(h02, "requireParentFragment(...)");
        w wVar = (w) new r0(h02).a(w.class);
        Intrinsics.checkNotNullParameter(wVar, "<set-?>");
        this.f29577x0 = wVar;
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        return o9.k.F0(this, R.string.text_503_error_description_1, R.string.text_withdraw_from_app_membership_error02, R.string.text_try_again, new a(), null, 96);
    }
}
