package an;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifecycleCallbacks.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function1<Activity, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public static final c f1369a = new c();

    public c() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Activity activity) {
        Activity it = activity;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f21786a;
    }
}
