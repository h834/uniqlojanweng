package u9;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DepositTypeDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class c1 extends androidx.fragment.app.n {

    /* renamed from: y0, reason: collision with root package name */
    public static final /* synthetic */ int f32369y0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public d1 f32370v0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final List<a1> f32371w0 = zr.p.e(a1.SAVINGS, a1.CHECKING);

    /* renamed from: x0, reason: collision with root package name */
    public int f32372x0 = -1;

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        androidx.fragment.app.v f02 = f0();
        Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
        this.f32370v0 = (d1) new androidx.lifecycle.r0(f02).a(d1.class);
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        Serializable serializable;
        AlertDialog.Builder title = new AlertDialog.Builder(g0(), 2132017925).setTitle(R.string.lib_payment_bank_input_form_deposit_type_dialog_title);
        List<a1> list = this.f32371w0;
        List<a1> list2 = list;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(g0().getString(((a1) it.next()).getResId()));
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new String[0]);
        Bundle bundle2 = this.f3302i;
        if (bundle2 == null || (serializable = bundle2.getSerializable("depositType")) == null) {
            serializable = a1.NONE;
        }
        Intrinsics.d(serializable, "null cannot be cast to non-null type com.fastretailing.uqpay.screens.registration.bankaccount.DepositType");
        AlertDialog create = title.setSingleChoiceItems(charSequenceArr, list.indexOf((a1) serializable), new o9.e(this, 1)).setPositiveButton(R.string.text_ok, new b1(this, 0)).setNegativeButton(R.string.text_cancel, (DialogInterface.OnClickListener) null).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
