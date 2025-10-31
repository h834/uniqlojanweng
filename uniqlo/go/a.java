package go;

import a2.p;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.Button;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import ij.pj;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wl.i1;

/* compiled from: BISLoginConfirmationDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends gn.a<pj> implements ie0 {
    public static final /* synthetic */ int A0 = 0;

    /* renamed from: y0, reason: collision with root package name */
    public r0.b f14938y0;

    /* renamed from: z0, reason: collision with root package name */
    public i1 f14939z0;

    @Override // gn.a
    public final pj B0(LayoutInflater inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = pj.E;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        pj pjVar = (pj) v.Y(inflater, R.layout.dialog_login, null, false, null);
        Intrinsics.checkNotNullExpressionValue(pjVar, "inflate(...)");
        return pjVar;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f14938y0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f14939z0 = (i1) p.d(h02, "requireParentFragment(...)", h02, bVar, i1.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // gn.a, i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.y0(dialog, i10);
        pj A02 = A0();
        Button loginButton = A02.D;
        Intrinsics.checkNotNullExpressionValue(loginButton, "loginButton");
        lj.b.a(new s9.b(this, 4), loginButton);
        Button cancelButton = A02.C;
        Intrinsics.checkNotNullExpressionValue(cancelButton, "cancelButton");
        lj.b.a(new f4.d(this, 10), cancelButton);
    }
}
