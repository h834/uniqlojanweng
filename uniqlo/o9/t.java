package o9;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoadingDialog.kt */
@Metadata
/* loaded from: classes.dex */
public final class t extends androidx.fragment.app.n {
    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        Dialog dialog = new Dialog(g0());
        dialog.setContentView(R.layout.lib_payment_loading);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
    }
}
