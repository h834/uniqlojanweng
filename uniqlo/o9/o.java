package o9;

import android.app.Dialog;
import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BffErrorDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class o extends k {

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f25744x0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f25745y0;

    /* compiled from: BffErrorDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            o oVar = o.this;
            oVar.f25744x0.invoke();
            oVar.u0(false, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: BffErrorDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            o oVar = o.this;
            oVar.f25745y0.invoke();
            oVar.u0(false, false);
            return Unit.f21786a;
        }
    }

    public o() {
        this(l.f25741a, m.f25742a);
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        return k.F0(this, R.string.text_503_error_description_1, R.string.text_withdraw_from_app_membership_error02, R.string.text_try_again, new a(), new b(), 64);
    }

    public o(@NotNull Function0<Unit> onClickYesAction, @NotNull Function0<Unit> onClickNoAction) {
        Intrinsics.checkNotNullParameter(onClickYesAction, "onClickYesAction");
        Intrinsics.checkNotNullParameter(onClickNoAction, "onClickNoAction");
        this.f25744x0 = onClickYesAction;
        this.f25745y0 = onClickNoAction;
    }
}
