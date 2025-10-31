package lj;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22523a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f22524b;

    public /* synthetic */ l(int i10, Function0 function0) {
        this.f22523a = i10;
        this.f22524b = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f22523a;
        Function0 onTextClick = this.f22524b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(onTextClick, "$action");
                onTextClick.invoke();
                return;
            default:
                Intrinsics.checkNotNullParameter(onTextClick, "$onTextClick");
                onTextClick.invoke();
                return;
        }
    }
}
