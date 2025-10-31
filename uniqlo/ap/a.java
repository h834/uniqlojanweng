package ap;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.vj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import ms.z;
import org.jetbrains.annotations.NotNull;
import zr.q;

/* compiled from: OfflineErrorBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends com.google.android.material.bottomsheet.c implements ie0 {

    /* renamed from: z0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f6152z0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f6153v0;

    /* renamed from: x0, reason: collision with root package name */
    public b f6155x0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final an.i f6154w0 = an.j.a(this);

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final xq.a f6156y0 = new xq.a();

    /* compiled from: OfflineErrorBottomSheetDialog.kt */
    /* renamed from: ap.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0061a extends BottomSheetBehavior.d {
        public C0061a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NotNull View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (f10 < -0.01f) {
                a.this.s0();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void c(@NotNull View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    static {
        ms.l lVar = new ms.l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogOfflineErrorBottomSheetBinding;");
        z.f23717a.getClass();
        f6152z0 = new ts.h[]{lVar};
    }

    public final vj A0() {
        return (vj) this.f6154w0.a(this, f6152z0[0]);
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f6153v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f6155x0 = (b) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, b.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        this.f6156y0.d();
        super.O();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        com.google.android.material.bottomsheet.b bVar;
        FrameLayout frameLayout;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog instanceof com.google.android.material.bottomsheet.b) {
            bVar = (com.google.android.material.bottomsheet.b) dialog;
        } else {
            bVar = null;
        }
        if (bVar != null && (frameLayout = (FrameLayout) bVar.findViewById(R.id.design_bottom_sheet)) != null) {
            BottomSheetBehavior D = BottomSheetBehavior.D(frameLayout);
            Intrinsics.checkNotNullExpressionValue(D, "from(...)");
            D.K(3);
            D.x(new C0061a());
        }
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        String str;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = vj.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        Integer num = null;
        int i12 = 0;
        vj vjVar = (vj) v.Y(from, R.layout.dialog_offline_error_bottom_sheet, null, false, null);
        Intrinsics.checkNotNullExpressionValue(vjVar, "inflate(...)");
        this.f6154w0.b(this, f6152z0[0], vjVar);
        vj A0 = A0();
        if (this.f6155x0 != null) {
            A0.n0();
            vj A02 = A0();
            Bundle bundle = this.f3302i;
            if (bundle != null) {
                str = bundle.getString("message");
            } else {
                str = null;
            }
            if (str != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                List L = r.L(str, new String[]{"\n"});
                ArrayList arrayList = new ArrayList(q.i(L));
                Iterator it = L.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + "\n");
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i13 = i12 + 1;
                    if (i12 >= 0) {
                        spannableStringBuilder.append((CharSequence) next);
                        if (zr.p.d(arrayList) != i12) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(3, true), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        }
                        i12 = i13;
                    } else {
                        zr.p.h();
                        throw null;
                    }
                }
                A02.D.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                vj A03 = A0();
                Context g0 = g0();
                Bundle bundle2 = this.f3302i;
                if (bundle2 != null) {
                    num = Integer.valueOf(bundle2.getInt("buttonTitle"));
                }
                if (num != null) {
                    A03.C.setText(g0.getString(num.intValue()));
                    dialog.setContentView(A0().f15082e);
                    return;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
