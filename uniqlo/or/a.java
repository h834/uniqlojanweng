package or;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: disposable.kt */
/* loaded from: classes2.dex */
public final class a implements yq.b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f26906a = new a();

    @NotNull
    public static final void a(@NotNull xq.b addTo, @NotNull xq.a compositeDisposable) {
        Intrinsics.checkNotNullParameter(addTo, "$this$addTo");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        compositeDisposable.b(addTo);
    }

    @Override // yq.b
    public Object apply(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }
}
