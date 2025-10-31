package an;

import android.app.Activity;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifecycleCallbacks.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function2<Activity, Bundle, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public static final e f1484a = new e();

    public e() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "<anonymous parameter 0>");
        return Unit.f21786a;
    }
}
