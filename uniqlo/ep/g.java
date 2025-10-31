package ep;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p9.j0;

/* compiled from: GeneralErrorDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class g extends androidx.fragment.app.n {

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f13350v0 = 0;

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        AlertDialog create = new AlertDialog.Builder(g0(), R.style.CustomDialog).setTitle(R.string.text_error).setMessage(R.string.text_app_error_general).setPositiveButton(R.string.text_ok, new j0(this, 5)).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
