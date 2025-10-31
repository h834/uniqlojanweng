package k1;

import androidx.datastore.core.CorruptionException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReplaceFileCorruptionHandler.kt */
/* loaded from: classes.dex */
public final class b<T> implements j1.a<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<CorruptionException, T> f20561a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Function1<? super CorruptionException, ? extends T> produceNewData) {
        Intrinsics.checkNotNullParameter(produceNewData, "produceNewData");
        this.f20561a = produceNewData;
    }

    @Override // j1.a
    public final Object a(@NotNull CorruptionException corruptionException) {
        return this.f20561a.invoke(corruptionException);
    }
}
