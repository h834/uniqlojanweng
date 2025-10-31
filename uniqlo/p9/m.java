package p9;

import android.content.Context;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardListAdapter.kt */
/* loaded from: classes.dex */
public final class m extends androidx.fragment.app.m0 {

    @NotNull
    public final Context h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context, @NotNull androidx.fragment.app.h0 fm2) {
        super(fm2);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = context;
    }

    @Override // c5.a
    public final int c() {
        return 2;
    }

    @Override // c5.a
    @NotNull
    public final CharSequence e(int i10) {
        Context context = this.h;
        if (i10 == 0) {
            String string = context.getString(R.string.text_uqpay_payment_method);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.text_uqpay_settings_option);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }
}
