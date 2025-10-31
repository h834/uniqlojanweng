package or;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: subscribers.kt */
/* loaded from: classes2.dex */
public final class e implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f26915a;

    public e(Function1 function1) {
        this.f26915a = function1;
    }

    @Override // yq.e
    public final /* synthetic */ void accept(Object obj) {
        Intrinsics.checkNotNullExpressionValue(this.f26915a.invoke(obj), "invoke(...)");
    }
}
