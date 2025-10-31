package zs;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.kt */
/* loaded from: classes2.dex */
public class c<T> extends at.e<T> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function2<ys.q<? super T>, cs.a<? super Unit>, Object> f39278d;

    public c(@NotNull m5.c cVar, @NotNull CoroutineContext coroutineContext, int i10, @NotNull ys.a aVar) {
        super(coroutineContext, i10, aVar);
        this.f39278d = cVar;
    }

    @Override // at.e
    @NotNull
    public final String toString() {
        return "block[" + this.f39278d + "] -> " + super.toString();
    }
}
