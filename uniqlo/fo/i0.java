package fo;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class i0 extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f14097a;

    public i0(j0 j0Var) {
        this.f14097a = j0Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(@NotNull View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        j0 j0Var = this.f14097a;
        fn.a.S(j0Var.f14105f, j0Var.f14106g.n0(), j0Var.f14103d.getString(R.string.text_return_policy), null, null, null, 124);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint ds2) {
        Intrinsics.checkNotNullParameter(ds2, "ds");
        ds2.setUnderlineText(false);
        ds2.setColor(j0.a.getColor(this.f14097a.f14103d, R.color.text_noticeable_blue));
    }
}
