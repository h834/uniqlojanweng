package p9;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardPassCodeConfirmationDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class k0 extends androidx.fragment.app.n {

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f27273v0 = 0;

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        b.a aVar = new b.a(g0(), 2132017925);
        aVar.b(R.string.text_uqpay_error_da_passcode_not_set_title);
        aVar.a(R.string.text_uqpay_error_da_passcode_not_set_description);
        AlertController.b bVar = aVar.f2134a;
        bVar.f2119k = bVar.f2110a.getText(R.string.text_app_update_dialog_cancel);
        bVar.f2120l = null;
        androidx.appcompat.app.b create = aVar.setPositiveButton(R.string.text_uqpay_passcode_setting, new j0(this, 0)).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
