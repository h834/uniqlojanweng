package androidx.activity;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2062a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2063b;

    public /* synthetic */ v(Object obj, int i10) {
        this.f2062a = i10;
        this.f2063b = obj;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        switch (this.f2062a) {
            case 0:
                Function0 onBackInvoked = (Function0) this.f2063b;
                Intrinsics.checkNotNullParameter(onBackInvoked, "$onBackInvoked");
                onBackInvoked.invoke();
                return;
            default:
                ((Runnable) this.f2063b).run();
                return;
        }
    }
}
